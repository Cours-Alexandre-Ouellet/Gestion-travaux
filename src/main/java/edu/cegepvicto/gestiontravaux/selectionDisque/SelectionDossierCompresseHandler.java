package edu.cegepvicto.gestiontravaux.selectionDisque;

import javafx.stage.FileChooser;

import java.io.File;

/**
 * Gère la sélection d'un dossier compressé dans le format .zip sur le disque.
 */
public class SelectionDossierCompresseHandler extends SelectionHandlerAbstrait {

    /**
     * Retourne le type de sélection
     *
     * @return le type dossier compressé
     */
    @Override
    public TypeSelectionDisque getTypeSelectionDisque() {
        return TypeSelectionDisque.DOSSIER_COMPRESSE;
    }

    /**
     * Sélectionner un dossier compressé.
     *
     * @param titre le titre de la fenêtre de sélection.
     * @param cheminInitial le chemin initial ou le sélectionneur devrait être situé.
     */
    @Override
    public void selectionnerRessource(String titre, String cheminInitial) {
        FileChooser fenetreSelection = new FileChooser();

        fenetreSelection.setTitle(titre);
        fenetreSelection.setInitialDirectory(new File(cheminInitial));

        // Restriction au .zip
        fenetreSelection.getExtensionFilters().add(new FileChooser.ExtensionFilter("zip"));
    }


}
