module com.tupian.demo {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.tupian.demo to javafx.fxml;
    exports com.tupian.demo;
}