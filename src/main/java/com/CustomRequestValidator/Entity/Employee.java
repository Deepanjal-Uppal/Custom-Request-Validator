package com.CustomRequestValidator.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name="employee")
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message="The fullName is a mandatory")
	private String fullName;
	
	@NotBlank(message="The mobile Number is a mandatory")
	@Pattern(regexp="\\d{10}", message = "Mobile number must be exactly 10 digits")
	private String mobileNumber;
	
	@NotBlank(message=" The emailId is a mandatory")
	@Email(message="The emailId should be in a valid email format")
	private String emailId;
	
	@NotNull(message="The dateOfBirth is a mandatory")
	@Pattern(regexp="^(19|20)\\d{2}-(0[1-9]|1[0-2])-(0[1-9]|[12]\\d|3[01])$", message= "The dateOfBirth should be in YYYY-MM-DD format")
	private String dateOfBirth;
	
	public Employee() {}

	public Employee(Long id, @NotBlank(message = "The fullName is a mandatory") String fullName,
			@NotNull(message = "The mobile Number is a mandatory") @Pattern(regexp = "\\d{10}", message = "Mobile number must be exactly 10 digits") String mobileNumber,
			@NotNull(message = " The emailId is a mandatory") @Email(message = "The emailId should be in a valid email format") String emailId,
			@NotNull(message = "The dateOfBirth is a mandatory") @Pattern(regexp = "^(19|20)\\d{2}-(0[1-9]|1[0-2])-(0[1-9]|[12]\\d|3[01])$") String dateOfBirth) {
		super();
		this.id = id;
		this.fullName = fullName;
		this.mobileNumber = mobileNumber;
		this.emailId = emailId;
		this.dateOfBirth = dateOfBirth;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(String dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	

}
