package modele;

public class Joueur extends Personne {
    private static final long serialVersionUID = 1L;
    private final int numero;
    private final String poste;

    public Joueur(String nom, int numero, String poste) {
        super(nom);
        this.numero = numero;
        this.poste = poste;
    }

    public int getNumero() { return numero; }

    @Override
    public String getRole() { return "n°" + numero + ", " + poste; }
}
