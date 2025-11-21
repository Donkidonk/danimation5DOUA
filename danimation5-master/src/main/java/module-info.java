module com.example.danimation5 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.danimation5 to javafx.fxml;
    exports com.example.danimation5;
}