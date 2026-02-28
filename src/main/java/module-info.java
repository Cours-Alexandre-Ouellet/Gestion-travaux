module edu.cegepvicto.gestiontravaux {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;

    opens edu.cegepvicto.gestiontravaux to javafx.fxml;
    exports edu.cegepvicto.gestiontravaux;
}