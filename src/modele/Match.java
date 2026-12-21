package modele;

import java.io.Serializable;

public class Match implements Serializable {
    private static final long serialVersionUID = 1L;
    private final Equipe equipeA, equipeB;
    private final int butsA, butsB;

    public Match(Equipe equipeA, Equipe equipeB, int butsA, int butsB) {
        this.equipeA = equipeA;
        this.equipeB = equipeB;
        this.butsA = butsA;
        this.butsB = butsB;
    }

    public Equipe getEquipeA() { return equipeA; }
    public Equipe getEquipeB() { return equipeB; }
    public int getButsA() { return butsA; }
    public int getButsB() { return butsB; }
}
