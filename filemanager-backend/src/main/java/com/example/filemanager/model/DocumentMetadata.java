package com.example.filemanager.model;

public class DocumentMetadata {

    private String fileName;
    private String fileType;
    private long fileSize;

    public DocumentMetadata(String fileName, String fileType, long fileSize) {
        this.fileName = fileName;
        this.fileType = fileType;
        this.fileSize = fileSize;
    }

    public String getFileName() {
        return fileName;
    }

    public String getFileType() {
        return fileType;
    }

    public long getFileSize() {
        return fileSize;
    }
}
