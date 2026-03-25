package com.example.Student.Model;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "student_registration")
public class StudentIO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
  
    @NotBlank(message = "First name should not be blank")
    @Pattern(regexp = "^[A-Za-z]{2,30}$", message = "First name must contain only alphabets")
    private String first_Name;

    @NotBlank(message = "Last name should not be blank")
    @Pattern(regexp = "^[A-Za-z]{2,30}$", message = "Last name must contain only alphabets")
    private String last_Name;

    @NotBlank(message = "Email should not be blank")
    @Pattern(regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$", message = "Invalid email format")
    private String email;

    @NotBlank(message = "Mobile number should not be blank")
    @Pattern(regexp = "^[6-9][0-9]{9}$", message = "Invalid mobile number")
    private String mobile_Number;

    @NotBlank(message = "Address Line1 should not be blank")
    @Pattern(regexp = "^[A-Za-z0-9 ,.#/]{3,100}$", message = "Invalid address format")
    private String address_Line1;

    @Pattern(regexp = "^[A-Za-z0-9 ,.#/]{0,100}$", message = "Invalid address format")
    private String address_Line2;

    @Pattern(regexp = "^[0-9]{6}$", message = "Pincode must be exactly 6 digits")
    private String pincode;
    
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;
    
    @jakarta.persistence.Transient
    private boolean hasDocument;

	public boolean isHasDocument() {
		return hasDocument;
	}

	public void setHasDocument(boolean hasDocument) {
		this.hasDocument = hasDocument;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFirst_Name() {
		return first_Name;
	}

	public void setFirst_Name(String first_Name) {
		this.first_Name = first_Name;
	}

	public String getLast_Name() {
		return last_Name;
	}

	public void setLast_Name(String last_Name) {
		this.last_Name = last_Name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobile_Number() {
		return mobile_Number;
	}

	public void setMobile_Number(String mobile_Number) {
		this.mobile_Number = mobile_Number;
	}

	public String getAddress_Line1() {
		return address_Line1;
	}

	public void setAddress_Line1(String address_Line1) {
		this.address_Line1 = address_Line1;
	}

	public String getAddress_Line2() {
		return address_Line2;
	}

	public void setAddress_Line2(String address_Line2) {
		this.address_Line2 = address_Line2;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}
}
