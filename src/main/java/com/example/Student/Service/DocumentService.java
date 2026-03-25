package com.example.Student.Service;

import java.util.List;

import com.example.Student.Model.DocumentUpload;

public interface DocumentService {

    DocumentUpload saveDocument(DocumentUpload documentUpload);

    List<DocumentUpload> getAllDocuments();
    
    DocumentUpload getByDocumentName(String documentName);
    
    List<DocumentUpload> getDocumentsByStudentId(Long studentId);

}