package com.example.filemanager.controller;

import com.example.filemanager.model.*;
import com.example.filemanager.service.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/files")
public class FileUploadController {

    private final FileParserService parserService;
    private final TextPreprocessorService preprocessor;
    private final CategoryClassifierService classifier;
    private final KeywordExtractorService keywordExtractor;

    public FileUploadController(FileParserService parserService,
                                TextPreprocessorService preprocessor,
                                CategoryClassifierService classifier,
                                KeywordExtractorService keywordExtractor) {
        this.parserService = parserService;
        this.preprocessor = preprocessor;
        this.classifier = classifier;
        this.keywordExtractor = keywordExtractor;
    }

    @PostMapping("/upload")
    public DocumentAnalysis upload(@RequestParam MultipartFile file) throws Exception {

        String rawText = parserService.extractText(file);
        String cleanText = preprocessor.clean(rawText);

        String category = classifier.classify(cleanText);
        var keywords = keywordExtractor.extract(cleanText);

        DocumentMetadata metadata = new DocumentMetadata(
                file.getOriginalFilename(),
                file.getContentType(),
                file.getSize()
        );

        return new DocumentAnalysis(metadata, category, keywords);
    }
}
