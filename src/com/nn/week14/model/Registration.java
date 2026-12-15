package com.nn.week14.model;

import java.time.LocalDate;

public class Registration {
	private int registrationId;
	private final String studentId;
	private final String studentName;
	private final String courseCode;
	private final String courseName;
	private final String semester;
	private final LocalDate registrationDate;
	
	public Registration(int registrationId, String studentId, String studentName, String courseCode, String courseName, String semester,
			LocalDate registrationDate) {
		this.registrationId = registrationId;
		this.studentId = studentId;
		this.studentName = studentName;
		this.courseCode = courseCode;
		this.courseName = courseName;
		this.semester = semester;
		this.registrationDate = registrationDate;
	}
	
	
	//overload constructor
	public Registration(String studentId, String studentName, String courseCode, String courseName, String semester,
			LocalDate registrationDate) {
		this.studentId = studentId;
		this.studentName = studentName;
		this.courseCode = courseCode;
		this.courseName = courseName;
		this.semester = semester;
		this.registrationDate = registrationDate;
	}



	public int getRegistrationId() {
		return registrationId;
	}

	public String getStudentId() {
		return studentId;
	}

	public String getStudentName() {
		return studentName;
	}

	public String getCourseCode() {
		return courseCode;
	}

	public String getCourseName() {
		return courseName;
	}

	public String getSemester() {
		return semester;
	}

	public LocalDate getRegistrationDate() {
		return registrationDate;
	}
	
	
}
