package edu.cegepvicto.gestiontravaux.service;

import edu.cegepvicto.gestiontravaux.ControleurAbstraitInterfaceCentrale;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

public class LocalisateurService {

    private HashMap<Class<? extends Service>, Service> services;

    public  Service getService(Class<? extends Service> classeService) {
        if(!services.containsKey(classeService)) {
            Service nouvelleInstance = creerService(classeService);

            if(nouvelleInstance == null) {
                return null;
            }

            services.put(classeService, nouvelleInstance);
        }



        return services.get(classeService);

    }

    private Service creerService(Class<? extends Service> classeService) {
        try {
            Constructor<? extends Service> constructeur = classeService.getConstructor();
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


}
