package ui;

import java.awt.*;
import java.io.IOException;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import modele.*;
import stockage.Stockage;

public class FenetrePrincipale extends JFrame {
    private final Tournoi tournoi;
    private final Stockage stockage;
    private final DefaultTableModel equipes = modele("Équipe", "Quartier", "Entraîneur", "Joueurs");
    private final DefaultTableModel matchs = modele("Équipe A", "Score", "Équipe B");
    private final DefaultTableModel classement =
            modele("Rang", "Équipe", "J", "G", "N", "P", "BP", "BC", "Diff", "Pts");
    private final JTable tableEquipes = styliser(new JTable(equipes));

    public FenetrePrincipale(Tournoi tournoi, Stockage stockage) {
        super("Tournoi de navétanes");
        this.tournoi = tournoi;
        this.stockage = stockage;

        JPanel boutons = new JPanel();
        boutons.add(bouton("Ajouter une équipe", this::ajouterEquipe));
        boutons.add(bouton("Ajouter un joueur", this::ajouterJoueur));
        boutons.add(bouton("Voir l'effectif", this::voirEffectif));

        JPanel ongletEquipes = new JPanel(new BorderLayout());
        ongletEquipes.add(new JScrollPane(tableEquipes));
        ongletEquipes.add(boutons, BorderLayout.SOUTH);

        JPanel ongletMatchs = new JPanel(new BorderLayout());
        ongletMatchs.add(new JScrollPane(styliser(new JTable(matchs))));
        ongletMatchs.add(bouton("Enregistrer un match", this::ajouterMatch), BorderLayout.SOUTH);

        JTabbedPane onglets = new JTabbedPane();
        onglets.addTab("Équipes", ongletEquipes);
        onglets.addTab("Matchs", ongletMatchs);
        onglets.addTab("Classement", new JScrollPane(styliser(new JTable(classement))));
        onglets.setFont(new Font("SansSerif", Font.BOLD, 14));

        JLabel titre = new JLabel("Tournoi de navétanes", SwingConstants.CENTER);
        titre.setFont(new Font("SansSerif", Font.BOLD, 24));
        titre.setForeground(Color.WHITE);
        titre.setBorder(new EmptyBorder(14, 0, 14, 0));
        JPanel banniere = new JPanel(new BorderLayout());
        banniere.setBackground(new Color(27, 94, 32));
        banniere.add(titre);

        add(banniere, BorderLayout.NORTH);
        add(onglets);

        setSize(750, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        actualiser();
    }

    private static DefaultTableModel modele(String... colonnes) {
        return new DefaultTableModel(colonnes, 0) {
            @Override
            public boolean isCellEditable(int ligne, int colonne) { return false; }
        };
    }

    // Apparence des tableaux : lignes plus hautes, texte centré, lignes alternées
    private JTable styliser(JTable t) {
        t.setRowHeight(28);
        t.setFont(new Font("SansSerif", Font.PLAIN, 14));
        t.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
        t.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object valeur,
                    boolean selection, boolean focus, int ligne, int colonne) {
                super.getTableCellRendererComponent(table, valeur, selection, focus, ligne, colonne);
                setHorizontalAlignment(CENTER);
                if (!selection) {
                    if (ligne == 0 && table.getModel() == classement) {
                        setBackground(new Color(200, 230, 201)); // leader en vert clair
                    } else if (ligne % 2 == 0) {
                        setBackground(Color.WHITE);
                    } else {
                        setBackground(new Color(245, 245, 245));
                    }
                }
                return this;
            }
        });
        return t;
    }

    private JButton bouton(String texte, Runnable action) {
        JButton b = new JButton(texte);
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        b.addActionListener(e -> action.run());
        return b;
    }

    private boolean formulaire(String titre, Object... champs) {
        return JOptionPane.showConfirmDialog(this, champs, titre,
                JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION;
    }

    private String lire(JTextField champ) {
        String texte = champ.getText().trim();
        if (texte.isEmpty()) throw new IllegalArgumentException("Tous les champs sont obligatoires.");
        return texte;
    }

    private void ajouterEquipe() {
        JTextField nom = new JTextField(), quartier = new JTextField(), coach = new JTextField();
        if (!formulaire("Nouvelle équipe", "Nom", nom, "Quartier", quartier, "Entraîneur", coach)) return;
        try {
            tournoi.ajouterEquipe(new Equipe(lire(nom), lire(quartier), new Entraineur(lire(coach))));
            enregistrer();
        } catch (IllegalArgumentException ex) {
            erreur(ex.getMessage());
        }
    }

    private Equipe equipeChoisie() {
        int i = tableEquipes.getSelectedRow();
        if (i < 0) {
            erreur("Sélectionnez d'abord une équipe.");
            return null;
        }
        return tournoi.getEquipes().get(i);
    }

    private void ajouterJoueur() {
        Equipe equipe = equipeChoisie();
        if (equipe == null) return;
        JTextField nom = new JTextField(), numero = new JTextField();
        JComboBox<String> poste = new JComboBox<>(
                new String[] {"Gardien", "Défenseur", "Milieu", "Attaquant"});
        if (!formulaire("Nouveau joueur", "Nom", nom, "Numéro", numero, "Poste", poste)) return;
        try {
            equipe.ajouterJoueur(new Joueur(lire(nom), Integer.parseInt(lire(numero)),
                    (String) poste.getSelectedItem()));
            enregistrer();
        } catch (NumberFormatException ex) {
            erreur("Le numéro doit être un entier.");
        } catch (IllegalArgumentException ex) {
            erreur(ex.getMessage());
        }
    }

    private void voirEffectif() {
        Equipe equipe = equipeChoisie();
        if (equipe == null) return;
        StringBuilder texte = new StringBuilder(equipe.getEntraineur().toString());
        for (Joueur j : equipe.getJoueurs()) texte.append("\n").append(j);
        JOptionPane.showMessageDialog(this, texte.toString(), equipe.getNom(),
                JOptionPane.PLAIN_MESSAGE);
    }

    private void ajouterMatch() {
        if (tournoi.getEquipes().size() < 2) {
            erreur("Il faut au moins deux équipes.");
            return;
        }
        Equipe[] liste = tournoi.getEquipes().toArray(new Equipe[0]);
        JComboBox<Equipe> a = new JComboBox<>(liste), b = new JComboBox<>(liste);
        JTextField butsA = new JTextField("0"), butsB = new JTextField("0");
        if (!formulaire("Résultat", "Équipe A", a, "Buts A", butsA, "Équipe B", b, "Buts B", butsB)) return;
        try {
            tournoi.enregistrerMatch((Equipe) a.getSelectedItem(), (Equipe) b.getSelectedItem(),
                    Integer.parseInt(lire(butsA)), Integer.parseInt(lire(butsB)));
            enregistrer();
        } catch (NumberFormatException ex) {
            erreur("Les buts doivent être des entiers.");
        } catch (IllegalArgumentException ex) {
            erreur(ex.getMessage());
        }
    }

    private void enregistrer() {
        actualiser();
        try {
            stockage.sauvegarder(tournoi);
        } catch (IOException ex) {
            erreur("Sauvegarde impossible : " + ex.getMessage());
        }
    }

    private void actualiser() {
        equipes.setRowCount(0);
        for (Equipe e : tournoi.getEquipes()) {
            equipes.addRow(new Object[] {e.getNom(), e.getQuartier(),
                    e.getEntraineur().getNom(), e.getJoueurs().size()});
        }
        matchs.setRowCount(0);
        for (Match m : tournoi.getMatchs()) {
            matchs.addRow(new Object[] {m.getEquipeA(), m.getButsA() + " - " + m.getButsB(), m.getEquipeB()});
        }
        classement.setRowCount(0);
        int rang = 1;
        for (LigneClassement l : tournoi.classement()) {
            classement.addRow(new Object[] {rang++, l.getEquipe(), l.getJoues(), l.getGagnes(), l.getNuls(),
                    l.getPerdus(), l.getButsPour(), l.getButsContre(), l.getDifference(), l.getPoints()});
        }
    }

    private void erreur(String message) {
        JOptionPane.showMessageDialog(this, message, "Erreur", JOptionPane.ERROR_MESSAGE);
    }
}
