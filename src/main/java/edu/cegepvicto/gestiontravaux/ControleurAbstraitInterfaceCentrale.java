package edu.cegepvicto.gestiontravaux;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public abstract class ControleurAbstraitInterfaceCentrale {

    public static ControleurAbstraitInterfaceCentrale instancier(Class<? extends ControleurAbstraitInterfaceCentrale> classe) {
        try {
            Constructor<? extends ControleurAbstraitInterfaceCentrale> constructeur = classe.getConstructor();
            return constructeur.newInstance();

        } catch (InvocationTargetException exceptionControleur) {
            if (exceptionControleur.getCause() instanceof IOException exceptionFichier) {
                System.err.println("Impossible de charger le fichier de vue. \n" +
                        exceptionFichier.getMessage());
            } else {
                System.err.println("Exception lors de l'exécution du contrôleur. Cause possible : " +
                        "mauvais nom de la vue.\n" + exceptionControleur.getMessage());
            }
        } catch (NoSuchMethodException | SecurityException exceptionControleur) {
            System.err.println("Le controleur ne contient pas de constructeur qui accepte les paramètres" +
                    " de type 'Stage' et 'DonneesSysteme'.\n" + exceptionControleur.getMessage());
        } catch (InstantiationException | IllegalArgumentException | IllegalAccessException
                exceptionCreation) {
            System.err.println("Impossible d'instancier le contrôleur demandé.\n" +
                    exceptionCreation.getMessage());
        }

        return null;
    }

    protected abstract String getNomFichierVue();

    private final Node racine;

    public Node getRacine() {
        return racine;
    }

    public ControleurAbstraitInterfaceCentrale() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(getNomFichierVue() + ".fxml"));
        fxmlLoader.setController(this);
        racine = fxmlLoader.load();

        if (racine == null) {
            throw new IllegalStateException("Le fichier de vue existe, mais son contenu est vide. " +
                    "La racine du contrôleur ne peut pas être vide.");
        }
    }
    public abstract boolean reinitialiserInterface();

}
