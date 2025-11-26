module com.example.newshub {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;

    opens com.example.newshub to javafx.fxml;
    exports com.example.newshub;
}