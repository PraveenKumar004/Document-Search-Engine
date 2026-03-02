const mongoose = require("mongoose");

const fileSchema = new mongoose.Schema(
  {
    filename: String,
    path: String,
    category: String,
    keywords: [String],
  },
  { timestamps: true }
);

module.exports = mongoose.model("File", fileSchema);