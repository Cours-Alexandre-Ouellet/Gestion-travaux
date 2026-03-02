package edu.cegepvicto.gestiontravaux;

import java.io.IOException;

public class ImporterCopiesController extends ControleurAbstraitInterfaceCentrale {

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

}
