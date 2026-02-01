package com.example.filemanager.service;

import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class KeywordExtractorService {

    private static final Set<String> STOP_WORDS = Set.of(
            "the","is","and","of","to","for","in","on","with","a","an"
    );

    public List<String> extract(String content) {
        Map<String, Integer> freq = new HashMap<>();

        for (String w : content.split(" ")) {
            if (w.length() > 2 && !STOP_WORDS.contains(w)) {
                freq.put(w, freq.getOrDefault(w, 0) + 1);
            }
        }

        return freq.entrySet()
                .stream()
                .sorted((a,b) -> b.getValue() - a.getValue())
                .limit(15)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }
}
