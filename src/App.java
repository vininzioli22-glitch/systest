import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.HashMap;
import java.util.Map;

public class App {
    private final Map<String, String> users = new HashMap<>();
    private JFrame loginFrame;
    private JTextField usernameField;
    private JPasswordField passwordField;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new App().showLogin());
    }

    private void showLogin() {
        loginFrame = new JFrame("Login");
        loginFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        loginFrame.setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel usernameLabel = new JLabel("Usuário:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(usernameLabel, gbc);

        usernameField = new JTextField();
        usernameField.setPreferredSize(new Dimension(200, 28));
        gbc.gridx = 1;
        formPanel.add(usernameField, gbc);

        JLabel passwordLabel = new JLabel("Senha:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(passwordLabel, gbc);

        passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(200, 28));
        gbc.gridx = 1;
        formPanel.add(passwordField, gbc);

        JPanel buttonsPanel = new JPanel();
        JButton loginButton = new JButton("Entrar");
        JButton registerButton = new JButton("Criar conta");
        buttonsPanel.add(loginButton);
        buttonsPanel.add(registerButton);

        loginButton.addActionListener(event -> handleLogin());
        registerButton.addActionListener(event -> showRegisterDialog());

        loginFrame.add(formPanel, BorderLayout.CENTER);
        loginFrame.add(buttonsPanel, BorderLayout.SOUTH);
        loginFrame.pack();
        loginFrame.setLocationRelativeTo(null);
        loginFrame.setVisible(true);
    }

    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(loginFrame, "Preencha usuário e senha.");
            return;
        }

        String storedPassword = users.get(username);
        if (storedPassword == null || !storedPassword.equals(password)) {
            JOptionPane.showMessageDialog(loginFrame, "Usuário ou senha inválidos.");
            return;
        }

        loginFrame.dispose();
        showBlankScreen(username);
    }

    private void showRegisterDialog() {
        JTextField newUsernameField = new JTextField();
        JPasswordField newPasswordField = new JPasswordField();
        JPasswordField confirmPasswordField = new JPasswordField();

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Novo usuário:"), gbc);

        gbc.gridx = 1;
        newUsernameField.setPreferredSize(new Dimension(180, 26));
        panel.add(newUsernameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Senha:"), gbc);

        gbc.gridx = 1;
        newPasswordField.setPreferredSize(new Dimension(180, 26));
        panel.add(newPasswordField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Confirmar senha:"), gbc);

        gbc.gridx = 1;
        confirmPasswordField.setPreferredSize(new Dimension(180, 26));
        panel.add(confirmPasswordField, gbc);

        int result = JOptionPane.showConfirmDialog(
                loginFrame,
                panel,
                "Criar conta",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String newUsername = newUsernameField.getText().trim();
        String newPassword = new String(newPasswordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());

        if (newUsername.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
            JOptionPane.showMessageDialog(loginFrame, "Preencha todos os campos.");
            return;
        }

        if (!newPassword.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(loginFrame, "As senhas não conferem.");
            return;
        }

        if (users.containsKey(newUsername)) {
            JOptionPane.showMessageDialog(loginFrame, "Usuário já existe.");
            return;
        }

        users.put(newUsername, newPassword);
        JOptionPane.showMessageDialog(loginFrame, "Conta criada com sucesso.");
    }

    private void showBlankScreen(String username) {
        JFrame blankFrame = new JFrame("Sistema");
        blankFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        blankFrame.setSize(480, 320);
        blankFrame.setLocationRelativeTo(null);
        blankFrame.setVisible(true);
    }
}
