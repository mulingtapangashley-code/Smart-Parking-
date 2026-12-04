package smartpark;

public class SmartParkFrame extends javax.swing.JFrame {
    public SmartParkFrame() {
        SmartParkSession session = new SmartParkSession();
        initComponents();
        loginButton.addActionListener(event -> {
            char[] entered = passwordField.getPassword();
            try {
                if (session.accounts.matches(usernameField.getText(), entered)) {
                    session.open(this, new ParkingDeskForm(session));
                } else {
                    messageLabel.setText("Username or password is incorrect.");
                    passwordField.selectAll();
                    passwordField.requestFocusInWindow();
                }
            } catch (java.io.IOException ex) {
                messageLabel.setText("Could not read the local accounts. Try again.");
            } finally {
                java.util.Arrays.fill(entered, '\0');
            }
        });
        session.applyLoginTheme(this, loginCard, exitButton);
        exitButton.addActionListener(event -> dispose());
        session.prepare(this, loginButton, usernameField);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new SmartParkFrame().setVisible(true));
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        loginCard = new javax.swing.JPanel();
        brandLabel = new javax.swing.JLabel();
        usernameLabel = new javax.swing.JLabel();
        usernameField = new javax.swing.JTextField();
        passwordLabel = new javax.swing.JLabel();
        passwordField = new javax.swing.JPasswordField();
        messageLabel = new javax.swing.JLabel();
        loginButton = new javax.swing.JButton();
        exitButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("SmartPark | Attendant login");

        loginCard.setBackground(new java.awt.Color(255, 253, 248));

        brandLabel.setFont(new java.awt.Font("Georgia", 1, 24)); // NOI18N
        brandLabel.setForeground(new java.awt.Color(56, 82, 49));
        brandLabel.setText("SmartPark Management");

        usernameLabel.setLabelFor(usernameField);
        usernameLabel.setText("Username");

        passwordLabel.setLabelFor(passwordField);
        passwordLabel.setText("Password");

        messageLabel.setForeground(new java.awt.Color(155, 38, 44));
        messageLabel.setText(" ");

        loginButton.setText("Log in");

        exitButton.setText("Exit");

        javax.swing.GroupLayout loginCardLayout = new javax.swing.GroupLayout(loginCard);
        loginCard.setLayout(loginCardLayout);
        loginCardLayout.setHorizontalGroup(
            loginCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(loginCardLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(loginCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(usernameLabel)
                    .addComponent(usernameField, 0, 388, Short.MAX_VALUE)
                    .addComponent(passwordLabel)
                    .addComponent(passwordField, 0, 388, Short.MAX_VALUE)
                    .addGroup(loginCardLayout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(messageLabel, 0, 378, Short.MAX_VALUE))
                    .addComponent(loginButton, 0, 388, Short.MAX_VALUE)
                    .addComponent(exitButton))
                .addGap(22, 22, 22))
            .addGroup(loginCardLayout.createSequentialGroup()
                .addGap(59, 59, 59)
                .addComponent(brandLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 312, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        loginCardLayout.setVerticalGroup(
            loginCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(loginCardLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(brandLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(usernameLabel)
                .addGap(4, 4, 4)
                .addComponent(usernameField, 38, 40, 40)
                .addGap(9, 9, 9)
                .addComponent(passwordLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(passwordField, 38, 40, 40)
                .addGap(7, 7, 7)
                .addComponent(messageLabel)
                .addGap(106, 106, 106)
                .addComponent(loginButton, 38, 40, 40)
                .addGap(26, 26, 26)
                .addComponent(exitButton, 38, 40, 40)
                .addGap(33, 33, 33))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 30, Short.MAX_VALUE)
                .addComponent(loginCard, 0, javax.swing.GroupLayout.DEFAULT_SIZE, 440)
                .addGap(20, 30, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 74, Short.MAX_VALUE)
                .addComponent(loginCard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 75, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel brandLabel;
    private javax.swing.JButton exitButton;
    private javax.swing.JButton loginButton;
    private javax.swing.JPanel loginCard;
    private javax.swing.JLabel messageLabel;
    private javax.swing.JPasswordField passwordField;
    private javax.swing.JLabel passwordLabel;
    private javax.swing.JTextField usernameField;
    private javax.swing.JLabel usernameLabel;
    // End of variables declaration//GEN-END:variables
}
