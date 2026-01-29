package com.openclassrooms.p3.services;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ImageService {

    private static final String IMAGE_DIR = ".uploads/images";

    public String storeImage(MultipartFile image) {
        if (image == null || image.isEmpty()) {
            throw new IllegalArgumentException("Image is empty");
        }

        try {
            Files.createDirectories(Paths.get(IMAGE_DIR));

            String originalFilename = image.getOriginalFilename();
            String extension = originalFilename.substring(
                originalFilename.lastIndexOf(".")
            );

            String imageId = UUID.randomUUID().toString();
            String filename = imageId + extension;

            Path targetPath = Paths.get(IMAGE_DIR).resolve(filename);
            Files.copy(
                image.getInputStream(),
                targetPath,
                StandardCopyOption.REPLACE_EXISTING
            );

            return filename;
        } catch (Exception e) {
            throw new RuntimeException("Failed to store image", e);
        }
    }
}
