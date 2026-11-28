module com.nangusesystems.estructuraslinealesfx {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.nangusesystems.estructuraslinealesfx to javafx.fxml;
    exports com.nangusesystems.estructuraslinealesfx;

    opens com.nangusesystems.estructuraslinealesfx.controller to javafx.fxml;
    exports com.nangusesystems.estructuraslinealesfx.controller;

    opens com.nangusesystems.estructuraslinealesfx.funciones to javafx.fxml;
    exports com.nangusesystems.estructuraslinealesfx.funciones;
}