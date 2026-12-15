package com.nn.week14.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.nn.week14.dao.DatabaseConnection;
import com.nn.week14.model.Registration;

public class RegistrationDao {
	public int saveRegistration(Registration reg) throws SQLException {
		
		String sql = "INSERT INTO course_registration"
				+"(student_id, student_name, course_code, course_name, semester, registration date)"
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
			try (Connection connection = DatabaseConnection.getDBConnection()){
				if (null != connection) {
					connection.rollback();
				}
			} throw ex;
		}

		return 0;
	}
}
