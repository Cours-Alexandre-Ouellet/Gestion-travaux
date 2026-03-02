package edu.cegepvicto.gestiontravaux.importation;

import edu.cegepvicto.gestiontravaux.ControleurAbstraitInterfaceCentrale;
import edu.cegepvicto.gestiontravaux.selectionDisque.TypeSelectionDisque;
import javafx.fxml.FXML;
import javafx.scene.control.ToggleGroup;
import javafx.stage.FileChooser;

import java.io.IOException;

public class ImporterCopiesController extends ControleurAbstraitInterfaceCentrale {

    @FXML
    private ToggleGroup typeImportationToggleGroup;

    public ImporterCopiesController() throws IOException {
        super();
    }

    @Override
    protected String getNomFichierVue() {
        return "importer-copies";
    }

    @Override
    public boolean reinitialiserInterface() {
        return false;
    }

    @FXML
    public void parcourirDisque() {
        TypeSelectionDisque type = (TypeSelectionDisque) typeImportationToggleGroup.getSelectedToggle().getUserData();


        if (type == TypeSelectionDisque.DOSSIER_COMPRESSE){

        }


        FileChooser fenetreSelection = new FileChooser();

        fenetreSelection.setTitle("Sélectionner répertoire importation");
        fenetreSelection.

    }

}
