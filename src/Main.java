import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import stockage.Stockage;
import stockage.StockageFichier;
import ui.FenetrePrincipale;

public class Main {
    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if (info.getName().equals("Nimbus")) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            // Thème indisponible : on garde l'apparence par défaut
        }
        SwingUtilities.invokeLater(() -> {
            Stockage stockage = new StockageFichier("tournoi.dat");
            try {
                new FenetrePrincipale(stockage.charger(), stockage).setVisible(true);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Fichier de données illisible : " + e.getMessage());
            }
        });
    }
}
