package edu.cegepvicto.gestiontravaux.selectionDisque;

/**
 * Créer les objets de sélection de ressource basé sur le type de ressource à sélectionner
 */
public class FabriqueSelectionHandler {

    /**
     * Crée le sélectionneur de ressources sur le disque selon le type de sélection.
     *
     * @param typeSelection le type de sélection à effectuer
     * @return le sélectionneur de ressources prêt à être utilisé
     */
    public SelectionHandlerAbstrait creerSelectionneur(TypeSelectionDisque typeSelection) {
        return switch (typeSelection) {
            case REPERTOIRE -> null;
            case DOSSIER_COMPRESSE -> new SelectionDossierCompresseHandler();
        };
    }

}
