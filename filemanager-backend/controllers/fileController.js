const fs = require("fs");
const axios = require("axios");
const pdfParse = require("pdf-parse"); // normal import works now
const File = require("../models/File");
const categoryData = require("../utils/categoryKeywords");

// Match keywords
// const extractMatchingKeywords = (text, category) => {
//   const keywords = categoryData[category] || [];
//   const lowerText = text.toLowerCase();

//   return keywords.filter(k =>
//     lowerText.includes(k.toLowerCase())
//   );
// };

// Match ALL keywords present in file content
const extractMatchingKeywords = (text) => {
  const lowerText = text.toLowerCase();
  let matchedKeywords = [];
  for (const category in categoryData) {
    const keywords = categoryData[category];
    keywords.forEach(keyword => {
      if (lowerText.includes(keyword.toLowerCase())) {
        matchedKeywords.push(keyword);
      }
    });
  }
  return [...new Set(matchedKeywords)];
};

const uploadFile = async (req, res) => {
  try {
    const file = req.file;

    if (!file) {
      return res.status(400).json({ message: "No file uploaded" });
    }

    let text = "";

    // TXT
    if (file.mimetype === "text/plain") {
      text = fs.readFileSync(file.path, "utf8");
    }

    // PDF
    else if (file.mimetype === "application/pdf") {
      const buffer = fs.readFileSync(file.path);
      const data = await pdfParse(buffer);
      text = data.text;
    }

    else {
      return res.status(400).json({
        message: "Only TXT and PDF supported"
      });
    }

    console.log("Extracted length:", text);

    // Send to Python model
    const pythonResponse = await axios.post(
      process.env.PYTHON_API,
      { text }
    );

    const category =
      pythonResponse.data.predicted_label ||
      "Miscellaneous Document";

    const matchedKeywords = extractMatchingKeywords(text, category);

    const savedFile = await File.create({
      filename: file.originalname,
      path: file.path,
      category,
      keywords: matchedKeywords,
    });

    res.status(201).json(savedFile);

  } catch (error) {
    console.error("Upload Error:", error);
    res.status(500).json({
      message: "Upload failed",
      error: error.message
    });
  }
};

module.exports = { uploadFile };