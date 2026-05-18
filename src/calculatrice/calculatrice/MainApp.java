package calculatrice;
import javax.swing.*;
import java.awt.*;

public class MainApp{
	
	JFrame fen = new JFrame();
	JPanel panelClavier = new JPanel(new GridLayout(5,4,5,5));
	JTextField ecran = new JTextField("0");
	
	
	public void Fenetre() {
		fen.setSize(480,360);
		fen.setTitle("Calculatrice");
		fen.setResizable(false);
		fen.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		
		ecran.setFont(new Font("Arial", Font.BOLD,30));
		ecran.setHorizontalAlignment(JTextField.RIGHT);
		ecran.setEditable(false);
		ecran.setBackground(Color.WHITE);
		
		App logique = new App(this);
		
		String[] btn = {
			    "C", "+/-", "%", "/",
			    "7", "8", "9", "*",
			    "4", "5", "6", "-",
			    "1", "2", "3", "+",
			    "0", ".", "",  "="  // Une case vide pour l'instant avant le '='
			};
		
		for (String text : btn) {
			JButton bouton = new JButton(text);
			bouton.setFont(new Font("Arial", Font.PLAIN, 20));
			bouton.addActionListener(logique);
			panelClavier.add(bouton);
		}
		
		fen.setLayout(new BorderLayout(10, 10)); 
        
        fen.add(ecran, BorderLayout.NORTH);      
        fen.add(panelClavier, BorderLayout.CENTER); 
        
        fen.setLocationRelativeTo(null);
        fen.setVisible(true);
		
	}
	public static void main(String[] args) {
		MainApp app = new MainApp();
		app.Fenetre();
	}

}
