package com.nn.week14.service;

import java.sql.SQLException;
import java.util.List;

import com.nn.week14.dao.RegistrationDao;
import com.nn.week14.model.Registration;

import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.TableView;

public class RegistrationLoaderService implements Runnable {
	
	private RegistrationDao regDao;
	private TableView<Registration> regTable;
	private Label status;
	private ProgressIndicator progress;
	
	public RegistrationLoaderService(RegistrationDao regDao, TableView<Registration> regTable, Label status, ProgressIndicator progress) {
		this.regDao = regDao;
		this.regTable = regTable;
		this.status = status;
		this.progress = progress;
	}
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
		try {
			progress.setVisible(true);
			List<Registration> registrations = regDao.getAllRegistrations();
			
			Platform.runLater(() -> {
				regTable.getItems().setAll(registrations);
				status.setStyle("-fx-text-fill: green;");
				status.setText("Successfully loaded " + registrations.size() + " registration(s).");
				progress.setVisible(false);
			});
		} catch(SQLException e) {
			Platform.runLater(() -> {
				status.setStyle("-fx-text-fill: red;");
				status.setText("Database error: " + e.getMessage());
				progress.setVisible(false);
			});
		} catch(Exception e) {
			Platform.runLater(() -> {
				status.setStyle("-fx-text-fill: red;");
				status.setText("Unexpected error: " + e.getMessage());
				progress.setVisible(false);
			});
		}
	}

}
