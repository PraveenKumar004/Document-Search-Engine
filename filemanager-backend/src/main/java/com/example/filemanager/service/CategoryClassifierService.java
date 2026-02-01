package com.example.filemanager.service;

import com.example.filemanager.data.CategoryKeywordData;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class CategoryClassifierService {

    public String classify(String content) {

        content = content.toLowerCase();
        int bestScore = 0;
        String bestCategory = "Miscellaneous Document";

        for (Map.Entry<String, List<String>> entry : CategoryKeywordData.DATA.entrySet()) {

            String category = entry.getKey();
            List<String> keywords = entry.getValue();

            int score = 0;

            for (String keyword : keywords) {
                keyword = keyword.toLowerCase();

                // 1️⃣ Exact phrase match (highest weight)
                if (content.contains(keyword)) {
                    score += keyword.split(" ").length >= 2 ? 5 : 3;
                }

                // 2️⃣ Word-level match (medium weight)
                else {
                    int wordMatchCount = 0;
                    for (String word : keyword.split(" ")) {
                        if (word.length() > 3 && content.contains(word)) {
                            wordMatchCount++;
                        }
                    }
                    score += wordMatchCount;
                }

                // 3️⃣ Frequency boost (repeated relevance)
                int occurrences = countOccurrences(content, keyword);
                if (occurrences > 1) {
                    score += Math.min(occurrences, 3);
                }
            }

            // 4️⃣ Normalize score by keyword count (fair comparison)
            score = (int) ((double) score / keywords.size() * 10);

            if (score > bestScore) {
                bestScore = score;
                bestCategory = category;
            }
        }

        return bestScore == 0 ? "Miscellaneous Document" : bestCategory;
    }

    private int countOccurrences(String text, String keyword) {
        int count = 0;
        int index = 0;
        while ((index = text.indexOf(keyword, index)) != -1) {
            count++;
            index += keyword.length();
        }
        return count;
    }
}
