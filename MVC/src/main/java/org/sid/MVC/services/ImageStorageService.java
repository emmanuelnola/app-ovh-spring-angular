package org.sid.MVC.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;

@Service
public class ImageStorageService {

    @Value("${upload.path}")
    private String uploadPath;

    public String saveImage(MultipartFile file) throws IOException {

        if (file.isEmpty()) {
            throw new IOException("Fichier vide");
        }

        // Nettoyage du nom de fichier
        String originalName = StringUtils.cleanPath(file.getOriginalFilename());

        // Extension
        String extension = "";
        int dotIndex = originalName.lastIndexOf(".");
        if (dotIndex > 0) {
            extension = originalName.substring(dotIndex);
        }

        // Nom unique sécurisé
        String fileName = UUID.randomUUID() + extension;

        Path uploadDir = Paths.get(uploadPath).toAbsolutePath().normalize();
        Files.createDirectories(uploadDir);

        Path targetPath = uploadDir.resolve(fileName);

        // Copie sécurisée
        Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);

        // URL publique
        return "/uploads/articles/" + fileName;
    }
}
