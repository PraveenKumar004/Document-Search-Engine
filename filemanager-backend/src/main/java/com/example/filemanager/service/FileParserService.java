package com.example.filemanager.service;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.xslf.usermodel.XMLSlideShow;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FileParserService {

    public String extractText(MultipartFile file) throws Exception {
        String type = file.getContentType();
        if (type == null) return "";

        if (type.contains("pdf")) return readPdf(file);
        if (type.contains("word")) return readWord(file);
        if (type.contains("presentation")) return readPpt(file);
        if (type.contains("spreadsheet")) return readExcel(file);
        if (type.contains("text")) return new String(file.getBytes());

        return "";
    }

    private String readPdf(MultipartFile file) throws Exception {
        PDDocument doc = PDDocument.load(file.getInputStream());
        String text = new PDFTextStripper().getText(doc);
        doc.close();
        return text;
    }

    private String readWord(MultipartFile file) throws Exception {
        XWPFDocument doc = new XWPFDocument(file.getInputStream());
        StringBuilder sb = new StringBuilder();
        doc.getParagraphs().forEach(p -> sb.append(p.getText()).append(" "));
        return sb.toString();
    }

    private String readPpt(MultipartFile file) throws Exception {
        XMLSlideShow ppt = new XMLSlideShow(file.getInputStream());
        StringBuilder sb = new StringBuilder();
        ppt.getSlides().forEach(s -> sb.append(s.getTitle()).append(" "));
        return sb.toString();
    }

    private String readExcel(MultipartFile file) throws Exception {
        XSSFWorkbook wb = new XSSFWorkbook(file.getInputStream());
        StringBuilder sb = new StringBuilder();
        wb.forEach(sheet ->
                sheet.forEach(row ->
                        row.forEach(cell ->
                                sb.append(cell.toString()).append(" ")
                        )
                )
        );
        return sb.toString();
    }
}
