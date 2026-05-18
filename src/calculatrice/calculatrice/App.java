package calculatrice;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;

public class App implements ActionListener {

    // On garde une référence vers l'interface pour pouvoir modifier l'écran
    private MainApp vue;
    
    // Variables pour la logique du calcul
    private String premierNombre = "";
    private String operateur = "";
    private boolean nouveauCalcul = true;

    // Le constructeur reçoit l'interface graphique
    public App(MainApp vue) {
        this.vue = vue;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // 1. Récupérer le texte du bouton qui a été cliqué
        JButton boutonClique = (JButton) e.getSource();
        String commande = boutonClique.getText();

        // 2. Logique selon le bouton cliqué
        if (commande.equals("%")) {
        	double valeurActuelle = Double.parseDouble(vue.ecran.getText());
        	double resultatPourcentage = valeurActuelle / 100.0;
        	if (resultatPourcentage % 1 == 0) {
                vue.ecran.setText(String.valueOf((int) resultatPourcentage));
            } else {
                vue.ecran.setText(String.valueOf(resultatPourcentage));
            }
            nouveauCalcul = true;
        }
        if (commande.equals("C")) {
            // Réinitialisation
            premierNombre = "";
            operateur = "";
            vue.ecran.setText("0");
            nouveauCalcul = true;
        } 
        else if ("0123456789".contains(commande)) {
            // Si c'est un chiffre
            if (nouveauCalcul || vue.ecran.getText().equals("0")) {
                vue.ecran.setText(commande);
                nouveauCalcul = false;
            } else {
                vue.ecran.setText(vue.ecran.getText() + commande);
            }
        } 
        else if ("+-*/".contains(commande)) {
            // Si c'est un opérateur
            premierNombre = vue.ecran.getText();
            operateur = commande;
            nouveauCalcul = true; // Le prochain chiffre écrasera l'écran
        } 
        else if (commande.equals("=")) {
            // Si c'est le bouton égal
            if (!operateur.isEmpty()) {
                double num1 = Double.parseDouble(premierNombre);
                double num2 = Double.parseDouble(vue.ecran.getText());
                double resultat = 0;

                switch (operateur) {
                    case "+": resultat = num1 + num2; break;
                    case "-": resultat = num1 - num2; break;
                    case "*": resultat = num1 * num2; break;
                    case "/": 
                        if (num2 != 0) resultat = num1 / num2;
                        else { vue.ecran.setText("Erreur"); return; }
                        break;
                }
                
                // Affichage du résultat (on enlève le .0 si c'est un entier)
                if (resultat % 1 == 0) {
                    vue.ecran.setText(String.valueOf((int)resultat));
                } else {
                    vue.ecran.setText(String.valueOf(resultat));
                }
                operateur = "";
                nouveauCalcul = true;
            }
        }
    }
}