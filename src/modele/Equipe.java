package modele;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Equipe implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String nom;
    private final String quartier;
    private final Entraineur entraineur;
    private final List<Joueur> joueurs = new ArrayList<>();

    public Equipe(String nom, String quartier, Entraineur entraineur) {
        this.nom = nom;
        this.quartier = quartier;
        this.entraineur = entraineur;
    }

    public void ajouterJoueur(Joueur nouveau) {
        for (Joueur j : joueurs) {
            if (j.getNumero() == nouveau.getNumero()) {
                throw new IllegalArgumentException("Ce numéro est déjà pris.");
            }
        }
        joueurs.add(nouveau);
    }

    public String getNom() { return nom; }
    public String getQuartier() { return quartier; }
    public Entraineur getEntraineur() { return entraineur; }
    public List<Joueur> getJoueurs() { return joueurs; }

    @Override
    public String toString() { return nom; }
}
