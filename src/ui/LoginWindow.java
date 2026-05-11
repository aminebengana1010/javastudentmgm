package ui;

import model.Professeur;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import java.awt.GridLayout;

public class LoginWindow extends JFrame {

    private final JTextField emailField;
    private final JPasswordField passwordField;

    public LoginWindow() {
        setTitle("Connexion");
        setSize(360, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));

        panel.add(new JLabel("Email"));
        emailField = new JTextField();
        panel.add(emailField);

        panel.add(new JLabel("Mot de passe"));
        passwordField = new JPasswordField();
        panel.add(passwordField);

        panel.add(new JLabel(""));
        JButton loginButton = new JButton("Se connecter");
        panel.add(loginButton);

        loginButton.addActionListener(event -> login());
        add(panel);
    }

    private void login() {
        String email = emailField.getText().trim();
        String motDePasse = new String(passwordField.getPassword()).trim();

        // Backend connection disabled - create dummy professeur
        Professeur professeur = new Professeur(
            1,
            "TestProf",
            email,
            email,
            motDePasse,
            false
        );

        dispose();
        new MainWindow(professeur).setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginWindow().setVisible(true));
    }
}
