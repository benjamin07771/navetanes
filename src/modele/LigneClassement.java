package modele;

public class LigneClassement {
    private final Equipe equipe;
    private int joues, gagnes, nuls, perdus, butsPour, butsContre;

    public LigneClassement(Equipe equipe) { this.equipe = equipe; }

    public void ajouterResultat(int pour, int contre) {
        joues++;
        butsPour += pour;
        butsContre += contre;
        if (pour > contre) gagnes++;
        else if (pour == contre) nuls++;
        else perdus++;
    }

    public Equipe getEquipe() { return equipe; }
    public int getJoues() { return joues; }
    public int getGagnes() { return gagnes; }
    public int getNuls() { return nuls; }
    public int getPerdus() { return perdus; }
    public int getButsPour() { return butsPour; }
    public int getButsContre() { return butsContre; }
    public int getDifference() { return butsPour - butsContre; }
    public int getPoints() { return 3 * gagnes + nuls; }
}
