package edu.cegepvicto.gestiontravaux.selectionDisque;

/**
 * Gère la gestion de la sélection d'une ressource sur le disque. Contient le type de sélection ainsi que
 * le chemin de la ressource séletionnée.
 */
public abstract class SelectionHandlerAbstrait {

    /**
     * Chemin absolu de la ressource sélectionnée
     */
    protected String ressourceSelectionnee;

    /**
     * Retourne le type d'élément sélectionné sur le disque.
     *
     * @return le type d'élément sélectionné.
     */
    public abstract TypeSelectionDisque getTypeSelectionDisque();

    /**
     * Retourne le chemin absolu de la ressource sélectionnée. Si aucune ressource n'a été
     * sélectionné, null est retourné.
     *
     * @return le chemin absolu de la ressource sélectionneé.
     */
    public String getRessourceSelectionnee() {
        return  ressourceSelectionnee;
    }

    /**
     * Affiche la fenêtre de sélection d'une ressource.
     * @param titre le titre de la fenêtre de sélection.
     * @param cheminInitial le chemin initial ou le sélectionneur devrait être situé.
     */
    public abstract void selectionnerRessource(String titre, String cheminInitial);


}
