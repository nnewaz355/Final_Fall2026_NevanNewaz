package com.nn.week14.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

import com.nn.week14.dao.DatabaseConnection;
import com.nn.week14.model.Registration;

public class RegistrationDao {
	
	public int saveRegistration(Registration reg) throws SQLException {
		
		String sql = "INSERT INTO course_registration"
				+"(student_id, student_name, course_code, course_name, semester, registration_date)"
				+"VALUES (?, ?, ?, ?, ?, ?)";
		
		//Code fragment borrowed from week 11 lab
		ResultSet resultSet = null;
		try (Connection connection = DatabaseConnection.getDBConnection();
				PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){

			connection.setAutoCommit(false);
			int counter = 1;
			statement.setString(counter++, reg.getStudentId());
			statement.setString(counter++, reg.getStudentName());
			statement.setString(counter++, reg.getCourseCode());
			statement.setString(counter++, reg.getCourseName());
			statement.setString(counter++, reg.getSemester());
			statement.setObject(counter++, reg.getRegistrationDate());

			statement.executeUpdate();
			connection.commit();
			
			resultSet = statement.getGeneratedKeys();
			if (resultSet.next()) {
				return resultSet.getInt(1);
			}
		} catch (SQLException ex) {
		//	logger.log(Level.SEVERE, exception.getMessage());
			// prevent exception swallowing blunder
			ex.printStackTrace(System.err); //identified a blunder in the DAO
			try (Connection connection = DatabaseConnection.getDBConnection()){
				if (null != connection) {
					connection.rollback();
				}
			} throw ex;
		}

		return 0;
	}
	
	public List<Registration> getAllRegistrations() throws SQLException {
		List<Registration> registrations = new ArrayList<>();
		
		String sql = "SELECT registration_id, student_id, student_name, course_code, course_name, semester, registration_date "
				+ "FROM course_registration ORDER BY registration_id";
		
		try(Connection conn = DatabaseConnection.getDBConnection();
				PreparedStatement stmt = conn.prepareStatement(sql);
				ResultSet rs = stmt.executeQuery()){
			
			while (rs.next()) {
				int regId = rs.getInt("registration_id");
				String studentId = rs.getString("student_id");
				String studentName = rs.getString("student_name");
				String courseCode = rs.getString("course_code");
				String courseName = rs.getString("course_name");
				String semester = rs.getString("semester");
				LocalDate regDate = rs.getDate("registration_date").toLocalDate();
				
				Registration reg = new Registration(regId, studentId, studentName, courseCode, courseName, semester, regDate);
				registrations.add(reg);
			}
		}
		return registrations;
	}
}
