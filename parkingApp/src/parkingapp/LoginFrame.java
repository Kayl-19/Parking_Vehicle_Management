package parkingapp;

public class LoginFrame extends javax.swing.JFrame {

    private static final int MAX_ATTEMPTS = 3;
    private static final int LOCK_SECONDS = 30;

    private char defaultEcho;
    private int failedAttempts = 0;
    private final UserAccounts users = new UserAccounts(new java.io.File("users.csv"));

    public LoginFrame() {
        initComponents();
        defaultEcho = txtPass.getEchoChar();
        setLocationRelativeTo(null);
        try {
            users.ensureDefaultAdmin();
        } catch (java.io.IOException ex) {
            lblMessage.setText("Could not read users.csv: " + ex.getMessage());
        }
    }

    // Opens the main window and closes the login window.
    private void loginSucceeded(String username) {
        String name = username;
        try {
            name = users.savedName(username);
        } catch (java.io.IOException ex) {
            // keep the name as typed
        }
        ParkingApp app = new ParkingApp();
        app.setLoggedInUser(name);
        app.setVisible(true);
        dispose();
    }

    private void showError(String text) {
        lblMessage.setForeground(java.awt.Color.RED);
        lblMessage.setText(text);
    }

    // Disables the form for a short time after too many wrong passwords.
    private void lockForm() {
        setFormEnabled(false);
        final int[] left = {LOCK_SECONDS};
        showError("Too many attempts. Try again in " + left[0] + " seconds.");
        final javax.swing.Timer timer = new javax.swing.Timer(1000, null);
        timer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                left[0]--;
                if (left[0] <= 0) {
                    timer.stop();
                    failedAttempts = 0;
                    setFormEnabled(true);
                    lblMessage.setForeground(java.awt.Color.BLACK);
                    lblMessage.setText("Enter your username and password.");
                } else {
                    showError("Too many attempts. Try again in " + left[0] + " seconds.");
                }
            }
        });
        timer.start();
    }

    private void setFormEnabled(boolean enabled) {
        txtUser.setEnabled(enabled);
        txtPass.setEnabled(enabled);
        chkShow.setEnabled(enabled);
        btnLogin.setEnabled(enabled);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        loginPanel = new javax.swing.JPanel();
        rowUser = new javax.swing.JPanel();
        lblUser = new javax.swing.JLabel();
        txtUser = new javax.swing.JTextField();
        rowPass = new javax.swing.JPanel();
        lblPass = new javax.swing.JLabel();
        txtPass = new javax.swing.JPasswordField();
        rowShow = new javax.swing.JPanel();
        chkShow = new javax.swing.JCheckBox();
        rowButtons = new javax.swing.JPanel();
        btnLogin = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();
        lblMessage = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Parking System - Login");
        setResizable(false);

        lblTitle.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("Parking Vehicle Management");
        lblTitle.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 10, 10, 10));
        getContentPane().add(lblTitle, java.awt.BorderLayout.NORTH);

        loginPanel.setPreferredSize(new java.awt.Dimension(400, 150));
        loginPanel.setLayout(new java.awt.GridLayout(4, 1, 0, 5));

        rowUser.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 5));

        lblUser.setText("Username:");
        lblUser.setPreferredSize(new java.awt.Dimension(70, 16));
        rowUser.add(lblUser);

        txtUser.setColumns(15);
        txtUser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtUserActionPerformed(evt);
            }
        });
        rowUser.add(txtUser);

        loginPanel.add(rowUser);

        rowPass.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 5));

        lblPass.setText("Password:");
        lblPass.setPreferredSize(new java.awt.Dimension(70, 16));
        rowPass.add(lblPass);

        txtPass.setColumns(15);
        txtPass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPassActionPerformed(evt);
            }
        });
        rowPass.add(txtPass);

        loginPanel.add(rowPass);

        rowShow.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 0));

        chkShow.setText("Show password");
        chkShow.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkShowActionPerformed(evt);
            }
        });
        rowShow.add(chkShow);

        loginPanel.add(rowShow);

        rowButtons.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 5));

        btnLogin.setText("Log In");
        btnLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoginActionPerformed(evt);
            }
        });
        rowButtons.add(btnLogin);

        btnCancel.setText("Cancel");
        btnCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelActionPerformed(evt);
            }
        });
        rowButtons.add(btnCancel);

        loginPanel.add(rowButtons);

        getContentPane().add(loginPanel, java.awt.BorderLayout.CENTER);

        lblMessage.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblMessage.setText("Enter your username and password.");
        lblMessage.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 10, 12, 10));
        getContentPane().add(lblMessage, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUserActionPerformed
        txtPass.requestFocusInWindow();
    }//GEN-LAST:event_txtUserActionPerformed

    private void txtPassActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPassActionPerformed
        btnLogin.doClick();
    }//GEN-LAST:event_txtPassActionPerformed

    private void chkShowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkShowActionPerformed
        txtPass.setEchoChar(chkShow.isSelected() ? (char) 0 : defaultEcho);
    }//GEN-LAST:event_chkShowActionPerformed

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoginActionPerformed
        String username = txtUser.getText().trim();
        char[] password = txtPass.getPassword();

        if (username.isEmpty() || password.length == 0) {
            showError("Enter both a username and a password.");
            return;
        }

        boolean ok;
        try {
            ok = users.authenticate(username, password);
        } catch (java.io.IOException ex) {
            showError("Could not read users.csv: " + ex.getMessage());
            return;
        } finally {
            java.util.Arrays.fill(password, '\0');
        }

        if (ok) {
            loginSucceeded(username);
            return;
        }

        failedAttempts++;
        txtPass.setText("");
        if (failedAttempts >= MAX_ATTEMPTS) {
            lockForm();
        } else {
            showError("Wrong username or password. Attempts left: " + (MAX_ATTEMPTS - failedAttempts));
            txtPass.requestFocusInWindow();
        }
    }//GEN-LAST:event_btnLoginActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btnCancelActionPerformed

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LoginFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnLogin;
    private javax.swing.JCheckBox chkShow;
    private javax.swing.JLabel lblMessage;
    private javax.swing.JLabel lblPass;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblUser;
    private javax.swing.JPanel loginPanel;
    private javax.swing.JPanel rowButtons;
    private javax.swing.JPanel rowPass;
    private javax.swing.JPanel rowShow;
    private javax.swing.JPanel rowUser;
    private javax.swing.JPasswordField txtPass;
    private javax.swing.JTextField txtUser;
    // End of variables declaration//GEN-END:variables
}
