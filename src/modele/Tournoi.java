package modele;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Tournoi implements Serializable {
    private static final long serialVersionUID = 1L;
    private final List<Equipe> equipes = new ArrayList<>();
    private final List<Match> matchs = new ArrayList<>();

    public void ajouterEquipe(Equipe nouvelle) {
        for (Equipe e : equipes) {
            if (e.getNom().equalsIgnoreCase(nouvelle.getNom())) {
                throw new IllegalArgumentException("Cette équipe existe déjà.");
            }
        }
        equipes.add(nouvelle);
    }

    public void enregistrerMatch(Equipe a, Equipe b, int butsA, int butsB) {
        if (a == b) throw new IllegalArgumentException("Choisissez deux équipes différentes.");
        if (butsA < 0 || butsB < 0) throw new IllegalArgumentException("Score négatif impossible.");
        matchs.add(new Match(a, b, butsA, butsB));
    }

    // Le classement est recalculé à partir des matchs
    public List<LigneClassement> classement() {
        List<LigneClassement> lignes = new ArrayList<>();
        for (Equipe e : equipes) {
            LigneClassement ligne = new LigneClassement(e);
            for (Match m : matchs) {
                if (m.getEquipeA() == e) ligne.ajouterResultat(m.getButsA(), m.getButsB());
                if (m.getEquipeB() == e) ligne.ajouterResultat(m.getButsB(), m.getButsA());
            }
            lignes.add(ligne);
        }
        // Tri : points, puis différence de buts, puis buts marqués
        lignes.sort((x, y) -> {
            if (x.getPoints() != y.getPoints()) return y.getPoints() - x.getPoints();
            if (x.getDifference() != y.getDifference()) return y.getDifference() - x.getDifference();
            return y.getButsPour() - x.getButsPour();
        });
        return lignes;
    }

    public List<Equipe> getEquipes() { return equipes; }
    public List<Match> getMatchs() { return matchs; }
}
