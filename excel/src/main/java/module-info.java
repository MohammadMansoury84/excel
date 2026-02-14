module org.example.excel {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;

    opens org.example.excel to javafx.fxml;
    exports org.example.excel;
    exports org.example.excel.View;
    opens org.example.excel.View to javafx.fxml;
}