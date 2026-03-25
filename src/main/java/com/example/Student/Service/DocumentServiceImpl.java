package com.example.Student.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Student.Model.DocumentUpload;
import com.example.Student.Model.StudentIO;
import com.example.Student.Repository.DocumentRepository;
import com.example.Student.Repository.StudentRepository;

@Service
public class DocumentServiceImpl implements DocumentService {

	@Autowired
	private DocumentRepository repository;

	@Autowired
	private StudentRepository studentRepository;

	@Override
	public DocumentUpload saveDocument(DocumentUpload documentUpload) {

		Long studentId = documentUpload.getStudent().getId();

		StudentIO student = studentRepository.findById(studentId)
				.orElseThrow(() -> new RuntimeException("Student not found"));

		documentUpload.setStudent(student);

		return repository.save(documentUpload);
	}

	@Override
	public List<DocumentUpload> getAllDocuments() {
		return repository.findAll();
	}

	@Override
	public DocumentUpload getByDocumentName(String documentName) {
		return repository.findByDocumentName(documentName)
				.orElseThrow(() -> new RuntimeException("Document not found"));
	}

	@Override
	public List<DocumentUpload> getDocumentsByStudentId(Long studentId) {
		return repository.findByStudent_Id(studentId);
	}
}