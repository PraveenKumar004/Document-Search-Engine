package com.example.filemanager.model;

import java.util.List;

public class DocumentAnalysis {

    private DocumentMetadata metadata;
    private String category;
    private List<String> keywords;

    public DocumentAnalysis(DocumentMetadata metadata,
                            String category,
                            List<String> keywords) {
        this.metadata = metadata;
        this.category = category;
        this.keywords = keywords;
    }

    public DocumentMetadata getMetadata() {
        return metadata;
    }

    public String getCategory() {
        return category;
    }

    public List<String> getKeywords() {
        return keywords;
    }
}
