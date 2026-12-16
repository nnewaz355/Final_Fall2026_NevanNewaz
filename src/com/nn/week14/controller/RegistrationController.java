package com.nn.week14.controller;

import java.sql.SQLException;
import java.time.LocalDate;

import com.nn.week14.dao.RegistrationDao;
import com.nn.week14.model.Registration;
import com.nn.week14.service.RegistrationLoaderService;

import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class RegistrationController {
	 private TextField studentIdField;
	 private TextField studentNameField;
	 private TextField courseCodeField;
	 private ComboBox<String> courseNameBox;
	 private ComboBox<String> semesterBox;
	 private DatePicker dateField;
	 private TableView<Registration> registrationTable;
	 private Label status;
	 private RegistrationDao regDao = new RegistrationDao();
	 private ProgressIndicator progress;
	 
	 
	 public RegistrationController(TextField studentIdField, TextField studentNameField, TextField courseCodeField,
			 ComboBox<String> courseNameBox, ComboBox<String> semesterBox, DatePicker dateField,
			TableView<Registration> registrationTable, Label status, RegistrationDao regDao, ProgressIndicator progress) {
		this.studentIdField = studentIdField;
		this.studentNameField = studentNameField;
		this.courseCodeField = courseCodeField;
		this.courseNameBox = courseNameBox;
		this.semesterBox = semesterBox;
		this.dateField = dateField;
		this.registrationTable = registrationTable;
		this.status = status;
		this.regDao = regDao;
		this.progress = progress;
	 }
	 
	 public void handleRegisterStudent() {
		 try {
			 String studentId = studentIdField.getText().trim();
	         String studentName = studentNameField.getText().trim();
	         String courseCode = courseCodeField.getText().trim();
	         String courseName = courseNameBox.getValue();
	         String semester = semesterBox.getValue();
	         LocalDate regDate = dateField.getValue();
	         
	         if (studentId.isEmpty()) {
	                throw new IllegalArgumentException("Student ID is required.");
	         }if (studentName.isEmpty()) {
	                throw new IllegalArgumentException("Student Name is required.");
	         }if (courseCode.isEmpty()) {
	                throw new IllegalArgumentException("Course Code is required.");
	         }if (courseName.isEmpty()) {
	                throw new IllegalArgumentException("Course Name is required.");
	         }if (semester == null || semester.isBlank()) {
	                throw new IllegalArgumentException("Please select a semester.");
	         }if (regDate == null) {
	                throw new IllegalArgumentException("Please select a valid registration date.");
	         }
	         
	         Registration reg = new Registration(studentId, studentName, courseCode, courseName, semester, regDate);
	         regDao.saveRegistration(reg);
	         
	         status.setStyle("-fx-text-fill: green;");
	         status.setText("Registration successful! Student "+ studentId + " has been registered for " + courseCode + ".");
	         clearForm();
			 
		 	 }catch(IllegalArgumentException e) {
		 		status.setStyle("-fx-text-fill: red;");
		        status.setText("Validation error: " + e.getMessage());
			 }catch(SQLException e) {
				 status.setStyle("-fx-text-fill: red;");
			     status.setText("Database error: " + e.getMessage());
			 }catch(Exception e) {
				 status.setStyle("-fx-text-fill: red;");
			     status.setText("Unexpected error: " + e.getMessage());
			 }
	 }
	 
	 public void handleViewRegistrations() {
		 
		 status.setStyle("-fx-text-fill: black;");
		 status.setText("Loading registration...");
		 
		 RegistrationLoaderService task = new RegistrationLoaderService(regDao, registrationTable, status, progress);
		 Thread thread = new Thread(task);
		 thread.setDaemon(true);
		 thread.start();
	 }
	 
	 
	 public void clearForm() {
		 studentIdField.clear();
	     studentNameField.clear();
	     courseCodeField.clear();
	     courseNameBox.setValue(null);
	     semesterBox.setValue(null);
	     dateField.setValue(null);
	 }
	 
	 

}
