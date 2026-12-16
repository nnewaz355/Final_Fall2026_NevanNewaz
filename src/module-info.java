module Final_Fall2026_NevanNewaz {
	requires javafx.controls;
	requires java.sql;
	requires javafx.graphics;
	
	opens application to javafx.graphics, javafx.fxml;
	opens com.nn.week14.model to javafx.base;
}
