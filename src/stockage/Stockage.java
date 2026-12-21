package stockage;

import java.io.IOException;
import modele.Tournoi;

public interface Stockage {
    void sauvegarder(Tournoi tournoi) throws IOException;
    Tournoi charger() throws IOException, ClassNotFoundException;
}
