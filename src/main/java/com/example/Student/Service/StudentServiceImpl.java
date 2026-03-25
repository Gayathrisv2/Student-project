package com.example.Student.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

//import com.example.Student.Model.StudentDashboardIO;
import com.example.Student.Model.StudentIO;
import com.example.Student.Repository.DocumentRepository;
import com.example.Student.Repository.StudentRepository;
import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	private StudentRepository studentRepository;
	
	@Autowired
	private EmailService emailService;
	
	@Autowired
	private DocumentRepository documentRepository;
	
	@Override
	public StudentIO saveStudent(StudentIO student) {
	    return studentRepository.save(student);
	}

	@Override
	public String updateStudent(StudentIO student) {
		studentRepository.save(student);
		return "Updated successfully";
	}

	@Override
	public List<StudentIO> viewAllStudents() {

	    List<StudentIO> students = studentRepository.findAll();

	    for (StudentIO student : students) {

	        boolean hasDoc =
	            documentRepository.existsByStudent_Id(student.getId());

	        student.setHasDocument(hasDoc);
	    }

	    return students;
	}
//	@Override
//	public String deleteStudent(StudentIO student) {
//		studentRepository.delete(student);
//		return "Deleted successfully";
//	}
//
//	@Override
//	public String deleteStudentById(Long id) {
//		studentRepository.deleteById(id);
//		return "Record deleted successfully!!";
//	}
//
	@Override
	public ByteArrayInputStream exportStudentsToExcel() {

		List<StudentIO> students = studentRepository.findAll();

		try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {

			Sheet sheet = workbook.createSheet("Students");

			Row headerRow = sheet.createRow(0);
			String[] headers = { "ID", "First Name", "Last Name", "Email", "Mobile", "Address1", "Address2",
					"Pincode" };

			for (int i = 0; i < headers.length; i++) {
				headerRow.createCell(i).setCellValue(headers[i]);
			}

			int rowIdx = 1;
			for (StudentIO s : students) {
				Row row = sheet.createRow(rowIdx++);
				row.createCell(0).setCellValue(s.getId());
				row.createCell(1).setCellValue(s.getFirst_Name());
				row.createCell(2).setCellValue(s.getLast_Name());
				row.createCell(3).setCellValue(s.getEmail());
				row.createCell(4).setCellValue(s.getMobile_Number());
				row.createCell(5).setCellValue(s.getAddress_Line1());
				row.createCell(6).setCellValue(s.getAddress_Line2());
				row.createCell(7).setCellValue(s.getPincode());
			}

			workbook.write(out);
			return new ByteArrayInputStream(out.toByteArray());

		} catch (Exception e) {
			throw new RuntimeException("Failed to export Excel file", e);
		}
	}

	@Override
	public ByteArrayInputStream exportStudentsToPdf() {

	    List<StudentIO> students = studentRepository.findAll();
	    ByteArrayOutputStream out = new ByteArrayOutputStream();

	    try {
	        Document document = new Document();
	        PdfWriter.getInstance(document, out);
	        document.open();

	        document.add(new Paragraph("Student Details\n\n"));

	        PdfPTable table = new PdfPTable(8);
	        table.setWidthPercentage(100);

	        String[] headers = {
	            "ID", "First Name", "Last Name", "Email",
	            "Mobile", "Address1", "Address2", "Pincode"
	        };

	        for (String header : headers) {
	            table.addCell(header);
	        }

	        for (StudentIO s : students) {
	            table.addCell(String.valueOf(s.getId()));
	            table.addCell(s.getFirst_Name());
	            table.addCell(s.getLast_Name());
	            table.addCell(s.getEmail());
	            table.addCell(String.valueOf(s.getMobile_Number()));
	            table.addCell(s.getAddress_Line1());
	            table.addCell(s.getAddress_Line2());
	            table.addCell(String.valueOf(s.getPincode()));
	        }

	        document.add(table);
	        document.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return new ByteArrayInputStream(out.toByteArray());
	}

	
	@Override
	public String registerStudent(StudentIO student) {

	    studentRepository.save(student);

	    emailService.sendRegistrationMail(
	        student.getEmail(),
	        student.getFirst_Name()
	    );

	    return "Student registered successfully";
	}

//
//	@Override
//	public List<StudentIO> dashboardData(StudentDashboardIO studentDashboardIO) {
//
//		String source = studentDashboardIO.getDropDown();
//		LocalDate today = LocalDate.now();
//
//		if ("currentDate".equals(source)) {
//			return studentRepository.findByDate(today);
//		}
//		else if ("last10days".equals(source)){
//			LocalDate tenDays = today.minusDays(10);
//			return studentRepository.findByDate(tenDays);
//		} 
//		else if ("currentMonth".equals(source)) {
//			LocalDate oneMonth = today.withDayOfMonth(1);
//			return studentRepository.findByDateBetween(oneMonth);
//		}
//		else if ("fromandtodate".equals(source)) {
//			LocalDate FromandToDate = LocalDate.now();
//			return studentRepository.findByDateBetween(FromandToDate);
//		}
//		else if ("id".equals(source)) {
//			return studentRepository.findByID(studentDashboardIO.getId());
//		}
//		else if ("name".equals(source)) {
//			return studentRepository.findByName(studentDashboardIO.getName());
//		}
//		else if ("class".equals(source)) {
//			return studentRepository.findByStandard(studentDashboardIO.getStandard());
//		} 
//		else {
//			return null;
//		}
//	}

}
