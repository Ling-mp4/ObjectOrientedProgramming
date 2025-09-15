module com.example.assignment1 {
    requires javafx.controls;

    exports com.example.assignment1;
    exports com.example.assignment1.model;

    opens com.example.assignment1 to javafx.graphics;
    opens com.example.assignment1.model to javafx.graphics;
}