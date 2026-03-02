package edu.cegepvicto.gestiontravaux;

/**
 * Liste toutes les interfaces qu'il est possible d'afficher dans la partie centrale
 * de l'application
 */
public enum InterfacesApplication {

    /**
     * Importation d'un nouvel ensemble de copies.
     */
    IMPORTATION_TRAVAUX (ImporterCopiesController.class);

    // Interface représentée par cette valeur d'énunémration
    private final Class<? extends ControleurAbstraitInterfaceCentrale> interfaceLiee;

    /**
     * Nouvelle référence vers une interface liée.
     *
     * @param interfaceLiee l'interface à utiliser pour afficher cette option.
     */
    private InterfacesApplication(Class<? extends ControleurAbstraitInterfaceCentrale> interfaceLiee) {
        this.interfaceLiee = interfaceLiee;
    }

    /**
     * Retourne le contrôleur de l'interface à utiliser pour faire l'affichage de cette option.
     *
     * @return le contrôleur de l'interface centrale à afficher.
     */
    public Class<? extends ControleurAbstraitInterfaceCentrale> getInterfaceLiee() {
        return interfaceLiee;
    }
}
