module com.example.dsy1102_eft_caso_de_negocio {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.dsy1102_eft_caso_de_negocio to javafx.fxml;
    exports com.example.dsy1102_eft_caso_de_negocio;
}