module com.example.learningpush {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.learningpush to javafx.fxml;
    exports com.example.learningpush;
}