package org.example.ats.controller;

import org.example.ats.service.FileService;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/files")
public class FileController {

    private final FileService fileService;

    public FileController(FileService fileService) {
        this.fileService = fileService;
    }

    @PostMapping("/upload")
    public String uploadResume(@RequestParam("file") MultipartFile file) throws Exception {
        return fileService.uploadFile(file);
    }

    @GetMapping("/files/download/{filename}")
    public ResponseEntity<byte[]> downloadResume(@PathVariable String filename) throws IOException {

        Path filePath = Paths.get("uploads/resumes").resolve(filename);
        byte[] fileBytes = Files.readAllBytes(filePath);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);


        headers.setContentDisposition(
                ContentDisposition.inline().filename(filename).build()
        );

        return new ResponseEntity<>(fileBytes, headers, HttpStatus.OK);
    }

}
