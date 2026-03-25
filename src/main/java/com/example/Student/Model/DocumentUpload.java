package com.example.Student.Model;

import java.time.LocalDateTime;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "documentupload")
public class DocumentUpload {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long sequence;

	@Column(name = "document_name")
	private String documentName;

	@Lob
	@Column(name = "document_data", columnDefinition = "LONGBLOB")
	private byte[] documentData;

	@Column(name = "upload_time")
	private LocalDateTime uploadTime;
	
	@ManyToOne
	@JoinColumn(name = "student_id")
	private StudentIO student;

	public StudentIO getStudent() {
		return student;
	}

	public void setStudent(StudentIO student) {
		this.student = student;
	}

	public Long getSequence() {
		return sequence;
	}

	public void setSequence(Long sequence) {
		this.sequence = sequence;
	}

	public String getDocumentName() {
		return documentName;
	}

	public void setDocumentName(String documentName) {
		this.documentName = documentName;
	}

	public byte[] getDocumentData() {
		return documentData;
	}

	public void setDocumentData(byte[] documentData) {
		this.documentData = documentData;
	}

	public LocalDateTime getUploadTime() {
		return uploadTime;
	}

	public void setUploadTime(LocalDateTime uploadTime) {
		this.uploadTime = uploadTime;
	}
}
