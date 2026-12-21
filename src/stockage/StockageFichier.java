package stockage;

import java.io.*;
import modele.Tournoi;

public class StockageFichier implements Stockage {
    private final File fichier;

    public StockageFichier(String chemin) { fichier = new File(chemin); }

    @Override
    public void sauvegarder(Tournoi tournoi) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fichier))) {
            out.writeObject(tournoi);
        }
    }

    @Override
    public Tournoi charger() throws IOException, ClassNotFoundException {
        if (!fichier.exists()) return new Tournoi();
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fichier))) {
            return (Tournoi) in.readObject();
        }
    }
}
