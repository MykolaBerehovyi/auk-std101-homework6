module com.example.homework6 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.homework6 to javafx.fxml;
    exports com.example.homework6;
}