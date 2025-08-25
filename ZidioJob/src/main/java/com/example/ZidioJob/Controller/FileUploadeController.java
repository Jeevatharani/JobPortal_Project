package com.example.ZidioJob.Controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
//import org.springframework.stereotype.Controller;

import java.io.IOException;
import java.nio.file.*;

@RestController
@RequestMapping("/api/file")
public class FileUploadeController {

    @Value("${file.upload-dir}")
    private String uploadDir;

    @PostMapping("/upload")
    public ResponseEntity<String> upload(@RequestParam("file") MultipartFile file) throws IOException {
        Path path = Paths.get(uploadDir, file.getOriginalFilename());
        Files.createDirectories(path.getParent()); // ensures the directory exists
        Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
        return ResponseEntity.ok("File uploaded successfully");
    }

    @GetMapping("/download/{filename}")
    public ResponseEntity<Resource> download(@PathVariable String filename) throws IOException {
        Path filePath = Paths.get(uploadDir).resolve(filename).normalize();
        Resource resource = new UrlResource(filePath.toUri());

        if (!resource.exists()) {
            throw new RuntimeException("File not found");
        }

        return ResponseEntity.ok()
            .contentType(MediaType.APPLICATION_OCTET_STREAM)
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"")
            .body(resource);
    }
}





   
     



//    @PostMapping("/upload")
//    public ResponseEntity<Map<String, String>> upload(@RequestParam("file") MultipartFile file) throws IOException {
//        Path path = fileUploadservice.upload(file);
//        String url = path.toString(); // You can also generate a download URL if needed
//        return ResponseEntity.ok(Map.of("message", "File uploaded successfully", "path", url));
//    }



//    @GetMapping("/{fileName}")
//    public ResponseEntity<Resource> download(@PathVariable String fileName) throws IOException {
//        Path path = Paths.get("upload/resumes").resolve(fileName);
//        Resource resource = new UrlResource(path.toUri());
//
//        return ResponseEntity.ok()
//                .contentType(MediaType.APPLICATION_OCTET_STREAM)
//                .body(resource);
//    }
//}
