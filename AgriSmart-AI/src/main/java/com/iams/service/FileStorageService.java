package com.iams.service;

import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FileStorageService {

    @Value("${app.upload-dir:uploads}")
    private String uploadDir;

    public SavedImageBatch saveRequiredImages(String moduleName, List<MultipartFile> images) {
        if (images == null || images.size() < 4 || images.size() > 5) {
            throw new IllegalArgumentException("Please upload exactly 4 or 5 images.");
        }

        try {
            Path baseDir = Paths.get(uploadDir, moduleName);
            Files.createDirectories(baseDir);

            List<String> storedPaths = new ArrayList<>();
            List<String> dataUrls = new ArrayList<>();

            for (MultipartFile image : images) {
                if (image == null || image.isEmpty()) {
                    throw new IllegalArgumentException("One of the uploaded images is empty.");
                }

                String contentType = image.getContentType();
                if (contentType == null || !contentType.startsWith("image/")) {
                    throw new IllegalArgumentException("Only image files are allowed.");
                }

                String extension = getExtension(image.getOriginalFilename());
                String fileName = UUID.randomUUID() + extension;
                Path filePath = baseDir.resolve(fileName);

                Files.write(filePath, image.getBytes(), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
                storedPaths.add(filePath.toString());

                String base64 = Base64.getEncoder().encodeToString(image.getBytes());
                dataUrls.add("data:" + contentType + ";base64," + base64);
            }

            return new SavedImageBatch(storedPaths, dataUrls);
        } catch (IOException ex) {
            throw new RuntimeException("Failed to store uploaded images.", ex);
        }
    }

    private String getExtension(String originalFilename) {
        if (originalFilename == null || !originalFilename.contains(".")) {
            return ".jpg";
        }
        return originalFilename.substring(originalFilename.lastIndexOf('.'));
    }

    public static class SavedImageBatch {
        private final List<String> storedPaths;
        private final List<String> dataUrls;

        public SavedImageBatch(List<String> storedPaths, List<String> dataUrls) {
            this.storedPaths = storedPaths;
            this.dataUrls = dataUrls;
        }

        public List<String> getStoredPaths() {
            return storedPaths;
        }

        public List<String> getDataUrls() {
            return dataUrls;
        }
    }
}