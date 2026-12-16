package application;
	
import java.time.LocalDate;

import com.nn.week14.controller.RegistrationController;
import com.nn.week14.dao.RegistrationDao;
import com.nn.week14.model.Registration;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;


public class Main extends Application {
	
	// UI Specifications
	/*
	 * Top: VBox with Title and Subtitle
	 * Center: VBox with FormPane (VBox with GridPane and HBox with Buttons) and TablePane (HBox)
	 * Bottom: HBox StatusLabel and ProgressIndicator
	 */
	
	
	
	
	@Override
	public void start(Stage primaryStage) {
		BorderPane root = new BorderPane();
		root.setPadding(new Insets(20));
		
		//Add contents for the header
		Label title = new Label("Student Course Registration System");
		title.setStyle("-fx-font-weight: bold; -fx-font-size: 21px;");
		title.setTextFill(Color.WHITE);
		Label subtitle = new Label("Register students for courses and view existing registrations");
		subtitle.setStyle("-fx-font-size: 15px;");
		subtitle.setTextFill(Color.WHITE);
		
		VBox header = new VBox(title, new Region(), subtitle);
		header.setStyle("-fx-background-color: #1D4268;");
		header.setAlignment(Pos.CENTER_LEFT);
		header.setPadding(new Insets(20));
		root.setTop(header);
		
		//Add contents for the navigation
		Button courseRegButton = new Button("Course Registration");
		Button viewRegsButton = new Button("View Registrations");
		 
		VBox navigation = new VBox(12, courseRegButton, viewRegsButton);
		navigation.setPadding(new Insets(15));
		navigation.setPrefWidth(160);
		root.setLeft(navigation);
		
		//Add contents for the center content
		TextField studentIdField = new TextField();
		studentIdField.setPromptText("e.g. S1001");
		TextField studentNameField = new TextField();
		studentNameField.setPromptText("e.g. Enter full name");
		TextField courseCodeField = new TextField();
		courseCodeField.setPromptText("e.g. CSE101");
		ComboBox<String> courseNameBox = new ComboBox<>();
		courseNameBox.getItems().addAll(
				"Introduction to Programming",
				"Database Systems",
				"Data Structures",
				"Discrete Mathematics"
				);
		ComboBox<String> semesterBox = new ComboBox<>();
		semesterBox.getItems().addAll(
				"Fall",
				"Winter",
				"Summer"
				);
	    DatePicker registrationDateField = new DatePicker(LocalDate.now());
		Label formTitle = new Label("Register Student in a Course");
		formTitle.setStyle("-fx-font-size: 15; -fx-font-weight: bold;");
		GridPane form = new GridPane();
		form.setHgap(12);
		form.setVgap(14);
		form.add(new Label("Student ID:"), 0, 0);
        form.add(studentIdField, 1, 0);

        form.add(new Label("Student Name:"), 0, 1);
        form.add(studentNameField, 1, 1);

        form.add(new Label("Course Code:"), 0, 2);
        form.add(courseCodeField, 1, 2);

        form.add(new Label("Course Name:"), 2, 0);
        form.add(courseNameBox, 3, 0);
		
        form.add(new Label("Semester:"), 2, 1);
        form.add(semesterBox, 3, 1);
        
        form.add(new Label("Registration Date:"), 2, 2);
        form.add(registrationDateField, 3, 2);
        
        Button registerButton = new Button("Register Student");
        Button viewButton = new Button("View Registrations");
		Button clearButton = new Button("Clear");
		

		HBox actions = new HBox(10, registerButton, viewButton, clearButton);
		actions.setAlignment(Pos.CENTER);
        
        VBox formPane = new VBox(formTitle, form, actions);
        formPane.setSpacing(10);
        
        //Prepare TablePane
        Label tableTitle = new Label("Registered Courses");
		tableTitle.setStyle("-fx-font-size: 15; -fx-font-weight: bold;");
        TableView<Registration> registrationsTable = new TableView<>();
        ObservableList<Registration> registrationList = FXCollections.observableArrayList();
        
        TableColumn<Registration, Integer> regIdCol = new TableColumn<>("Registration ID");
		regIdCol.setCellValueFactory(new PropertyValueFactory<>("registrationId"));
		TableColumn<Registration, String> studentIdCol = new TableColumn<>("Student ID");
		studentIdCol.setCellValueFactory(new PropertyValueFactory<>("studentId"));
		TableColumn<Registration, String> studentNameCol = new TableColumn<>("Student Name");
		studentNameCol.setCellValueFactory(new PropertyValueFactory<>("studentName"));
		TableColumn<Registration, String> courseCodeCol = new TableColumn<>("Course Code");
		courseCodeCol.setCellValueFactory(new PropertyValueFactory<>("courseCode"));
		TableColumn<Registration, String> courseNameCol = new TableColumn<>("Course Name");
		courseNameCol.setCellValueFactory(new PropertyValueFactory<>("courseName"));
		TableColumn<Registration, String> semesterCol = new TableColumn<>("Semester");
		semesterCol.setCellValueFactory(new PropertyValueFactory<>("semester"));
		TableColumn<Registration, LocalDate> regDateCol = new TableColumn<>("Registration Date");
		regDateCol.setCellValueFactory(new PropertyValueFactory<>("registrationDate"));
        registrationsTable.getColumns().addAll(regIdCol, studentIdCol, studentNameCol, courseCodeCol, courseNameCol, semesterCol, regDateCol);
        registrationsTable.setItems(registrationList);
        registrationsTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        
        VBox tablePane = new VBox(15,tableTitle, registrationsTable);
        
		VBox content = new VBox(18, formPane, tablePane);
		content.setPadding(new Insets(20));
		root.setCenter(content);
		
		//Add content for the footer
		Label statusLabel = new Label("Complete the form and select Register Student");
		ProgressIndicator progress = new ProgressIndicator();
		progress.setMaxSize(22, 22);
		progress.setVisible(false);
		Label ready = new Label("Ready");
		HBox workingIndicator = new HBox(progress, ready);
		Region spacer = new Region();
		HBox.setHgrow(spacer, Priority.ALWAYS);
		HBox footer = new HBox(10, statusLabel, spacer, workingIndicator);
		root.setBottom(footer);
		
		RegistrationDao regDao = new RegistrationDao();
		RegistrationController regController = new RegistrationController(studentIdField, studentNameField, courseCodeField, courseNameBox, semesterBox, registrationDateField, registrationsTable, statusLabel, regDao, progress);
		
		registerButton.setOnAction(e -> regController.handleRegisterStudent());
		viewButton.setOnAction(e -> regController.handleViewRegistrations());
		clearButton.setOnAction(e -> regController.clearForm());
		
		// Code Fragment borrowed from Week 8 Lab; Establishing book move by preparing GUI for drawing
		Scene scene = new Scene(root);
		primaryStage.setTitle("Student Course Registration System"); // Set the stage title
		primaryStage.setScene(scene); // Place the scene in the stage
		primaryStage.show(); // Display the stage
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
