package edu.cegepvicto.gestiontravaux;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;

/**
 * Contrôleur l'interface principale de l'application. Elle est responsable du menu de sélection, de
 * modifier le contenu de l'interface centrale et d'assurer la passation des informations entre les diverses
 * parties du projet.
 */
public class FenetrePrincipaleController {

    /**
     * Zone pour l'affichage de l'interface centrale
     */
    @FXML
    private Pane interfaceCentrale;

    /**
     * Contrôleur de l'interface affichée au centre
     */
    private ControleurAbstraitInterfaceCentrale interfaceAffichee;

    /**
     * Initialise la vue dans l'interface de la fenêtre principale. Par défaut, l'interface affichée est l'interface
     * pour importer des copies.
     */
    @FXML
    public void initialize() {
        if (interfaceAffichee == null) {
            afficherInterfaceCentrale(ImporterCopiesController.class);
        }
    }

    /**
     * Change l'interface affichée selon la sélection dans le menu de gauche. Ce callback doit
     * être appelé par un bouton qui possède en userData la clé de l'interface à charger selon l'énumération
     * {@link InterfacesApplication}.
     *
     * @param event l'événement qui a mené à ce changement
     */
    @FXML
    private void changerInterface(ActionEvent event) {
        Button boutonClique = (Button) event.getSource();
        InterfacesApplication interfaceSelectionne = (InterfacesApplication) boutonClique.getUserData();

        afficherInterfaceCentrale(interfaceSelectionne.getInterfaceLiee());
    }

    /**
     * Change la fenêtre affichée dans l'interface centrale. Le contrôleur passé en paramètre est instancier par
     * réflexivité puis le contenu central est modifié.
     *
     * @param controleurInterface le contrôleur de l'interface à utiliser au centre
     */
    private void afficherInterfaceCentrale(Class<? extends ControleurAbstraitInterfaceCentrale> controleurInterface){

        // Même interface requise
        if(interfaceAffichee != null && controleurInterface == interfaceAffichee.getClass()) {
            interfaceAffichee.reinitialiserInterface();
        }

        ControleurAbstraitInterfaceCentrale controleur = ControleurAbstraitInterfaceCentrale.instancier(
                controleurInterface);

        // Erreur
        if(controleur == null){
            return;
        }

        // Modifie le contenu de la fenêtre
        interfaceAffichee = controleur;
        interfaceCentrale.getChildren().add(controleur.getRacine());
    }
}
