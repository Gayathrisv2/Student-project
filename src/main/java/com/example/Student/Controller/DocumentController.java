package com.example.Student.Controller;

import java.time.LocalDateTime;
import java.util.Base64;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Student.Model.DocumentUpload;
import com.example.Student.Model.DocumentUploadDTO;
import com.example.Student.Model.StudentIO;
import com.example.Student.Service.DocumentService;

@RestController
@RequestMapping("/document")
public class DocumentController {

    @Autowired
    private DocumentService service;

    @PostMapping("/upload")
    public ResponseEntity<String> uploadDocument(
            @RequestBody DocumentUploadDTO request) {

        try {

            String base64Data = request.getDocumentData();

            if (base64Data.contains(",")) {
                base64Data = base64Data.split(",")[1];
            }

            byte[] decodedBytes = Base64.getDecoder().decode(base64Data);

            DocumentUpload document = new DocumentUpload();
            document.setDocumentName(request.getDocumentName());
            document.setDocumentData(decodedBytes);
            document.setUploadTime(LocalDateTime.now());

            StudentIO student = new StudentIO();
            student.setId(request.getStudentId());

            document.setStudent(student);

            service.saveDocument(document);

            return ResponseEntity.ok("Document uploaded successfully");

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Upload failed");
        }
    }

    @GetMapping("/getall")
    public List<DocumentUpload> getAllDocuments() {
        return service.getAllDocuments();
    }

    @GetMapping("/view/{documentName}")
    public ResponseEntity<String> viewDocument(@PathVariable String documentName) {

        DocumentUpload doc = service.getByDocumentName(documentName);

        if (doc == null) {
            return ResponseEntity.notFound().build();
        }

        String base64 = Base64.getEncoder().encodeToString(doc.getDocumentData());

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_TYPE, "text/plain")
                .body(base64);
    }
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<DocumentUpload>> getDocumentsByStudent(
            @PathVariable Long studentId) {

        List<DocumentUpload> documents = service.getDocumentsByStudentId(studentId);

        if (documents.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(documents);
    }
    @GetMapping("/viewall")
    public ResponseEntity<List<DocumentUpload>> viewAllDocuments() {
        List<DocumentUpload> documents = service.getAllDocuments();
        return ResponseEntity.ok(documents);
    }
}