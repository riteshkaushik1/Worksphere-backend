package com.example.demo.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.model.Document;
import com.example.demo.model.Task;
import com.example.demo.repository.DocumentRepository;
import com.example.demo.repository.TaskRepository;

@Service
public class DocumentService {

    private final Path fileStorageLocation = Paths.get("uploads").toAbsolutePath().normalize();
    private final DocumentRepository documentRepository;
    private final TaskRepository taskRepository;

    public DocumentService(DocumentRepository documentRepository, TaskRepository taskRepository) {
        this.documentRepository = documentRepository;
        this.taskRepository = taskRepository;
        try {
            Files.createDirectories(this.fileStorageLocation);
        } catch (Exception ex) {
            throw new RuntimeException("Could not create the upload directory.", ex);
        }
    }

    public List<Document> getAllDocuments() {
        return documentRepository.findAll();
    }

    public Document storeFile(MultipartFile file, Long taskId) throws IOException {
        String originalName = StringUtils.cleanPath(Objects.requireNonNull(file.getOriginalFilename()));
        
        if (originalName.contains("..")) {
            throw new IllegalArgumentException("Filename contains invalid path sequence " + originalName);
        }

        // Append unique millisecond timestamp to prevent overwriting files with the same name
        String finalFileName = System.currentTimeMillis() + "_" + originalName;
        Path targetLocation = this.fileStorageLocation.resolve(finalFileName);
        
        // This line throws an IOException natively, which flows cleanly up to the controller!
        Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found with ID " + taskId));

        String downloadUrl = "/api/documents/download/" + finalFileName;
        Document document = new Document(originalName, file.getContentType(), downloadUrl, task);

        return documentRepository.save(document);
    }
}