package modele;

public class Entraineur extends Personne {
    private static final long serialVersionUID = 1L;

    public Entraineur(String nom) { super(nom); }

    @Override
    public String getRole() { return "entraîneur"; }
}
