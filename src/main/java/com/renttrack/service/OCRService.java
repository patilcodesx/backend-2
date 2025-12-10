package com.renttrack.service;

import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;

@Service
public class OCRService {

    @Value("${file.tessdata-path:src/main/resources/tessdata}")
    private String tessDataPath;

    private Tesseract tesseract;

    public OCRService() {
        this.tesseract = new Tesseract();
    }

    public String extractTextFromImage(File imageFile) throws TesseractException {
        tesseract.setDatapath(tessDataPath);
        return tesseract.doOCR(imageFile);
    }

    public String extractFormData(File document) throws TesseractException {
        String rawText = extractTextFromImage(document);
        return parseFormFields(rawText);
    }

    private String parseFormFields(String text) {
        // Parse tenant name, email, phone, etc. from OCR text
        return text;
    }
}