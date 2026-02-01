package com.example.filemanager.service;

import org.springframework.stereotype.Service;

@Service
public class TextPreprocessorService {

    public String clean(String text) {
        return text.toLowerCase()
                   .replaceAll("[^a-z\\s]", " ")
                   .replaceAll("\\s+", " ")
                   .trim();
    }
}
