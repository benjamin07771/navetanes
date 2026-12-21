package modele;

import java.io.Serializable;

public abstract class Personne implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String nom;

    public Personne(String nom) {
        this.nom = nom;
    }

    public String getNom() { return nom; }

    public abstract String getRole();

    @Override
    public String toString() { return nom + " (" + getRole() + ")"; }
}
