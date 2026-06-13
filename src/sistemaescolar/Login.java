package sistemaescolar;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Login extends javax.swing.JFrame {

    public Login() {
        initComponents();
        setLocationRelativeTo(null);
        panelHeader.setBackground(new Color(25, 84, 123));
        lblSubtitulo.setForeground(new Color(180, 210, 230));
        btnIngresar.setBackground(new Color(25, 84, 123));
        btnIngresar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">
    private void initComponents() {

        panelHeader = new javax.swing.JPanel();
        lblIcono = new javax.swing.JLabel();
        lblTitulo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        panelForm = new javax.swing.JPanel();
        lblUsuario = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        lblMensaje = new javax.swing.JLabel();
        btnIngresar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        lblHint = new javax.swing.JLabel();
        lblVersion = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sistema Escolar - Login");
        setResizable(false);
        getContentPane().setLayout(null);

        panelHeader.setBackground(new java.awt.Color(25, 84, 123));
        panelHeader.setLayout(null);

        lblIcono.setFont(new java.awt.Font("Arial", 1, 48));
        lblIcono.setForeground(new java.awt.Color(255, 255, 255));
        lblIcono.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblIcono.setText("[ ESCUELA ]");
        panelHeader.add(lblIcono);
        lblIcono.setBounds(50, 20, 350, 50);

        lblTitulo.setFont(new java.awt.Font("Arial", 1, 22));
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("SISTEMA ESCOLAR");
        panelHeader.add(lblTitulo);
        lblTitulo.setBounds(50, 80, 350, 35);

        lblSubtitulo.setFont(new java.awt.Font("Arial", 0, 12));
        lblSubtitulo.setForeground(new java.awt.Color(180, 210, 230));
        lblSubtitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSubtitulo.setText("Gestion Academica Integral");
        panelHeader.add(lblSubtitulo);
        lblSubtitulo.setBounds(50, 118, 350, 25);

        getContentPane().add(panelHeader);
        panelHeader.setBounds(0, 0, 450, 160);

        panelForm.setBackground(new java.awt.Color(255, 255, 255));
        panelForm.setLayout(null);

        lblUsuario.setFont(new java.awt.Font("Arial", 1, 12));
        lblUsuario.setForeground(new java.awt.Color(25, 84, 123));
        lblUsuario.setText("Usuario:");
        panelForm.add(lblUsuario);
        lblUsuario.setBounds(40, 20, 150, 20);

        txtUsuario.setFont(new java.awt.Font("Arial", 0, 14));
        txtUsuario.setText("admin");
        panelForm.add(txtUsuario);
        txtUsuario.setBounds(40, 44, 370, 38);

        lblPassword.setFont(new java.awt.Font("Arial", 1, 12));
        lblPassword.setForeground(new java.awt.Color(25, 84, 123));
        lblPassword.setText("Contrasena:");
        panelForm.add(lblPassword);
        lblPassword.setBounds(40, 100, 150, 20);

        txtPassword.setFont(new java.awt.Font("Arial", 0, 14));
        txtPassword.setText("1234");
        panelForm.add(txtPassword);
        txtPassword.setBounds(40, 124, 370, 38);

        lblMensaje.setFont(new java.awt.Font("Arial", 1, 11));
        lblMensaje.setForeground(new java.awt.Color(231, 76, 60));
        lblMensaje.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblMensaje.setText("");
        panelForm.add(lblMensaje);
        lblMensaje.setBounds(40, 175, 370, 22);

        btnIngresar.setBackground(new java.awt.Color(25, 84, 123));
        btnIngresar.setFont(new java.awt.Font("Arial", 1, 14));
        btnIngresar.setForeground(new java.awt.Color(255, 255, 255));
        btnIngresar.setText("INGRESAR");
        btnIngresar.setOpaque(true);
        btnIngresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIngresarActionPerformed(evt);
            }
        });
        panelForm.add(btnIngresar);
        btnIngresar.setBounds(40, 205, 370, 42);

        btnCancelar.setFont(new java.awt.Font("Arial", 1, 12));
        btnCancelar.setText("SALIR");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });
        panelForm.add(btnCancelar);
        btnCancelar.setBounds(40, 258, 370, 38);

        lblHint.setFont(new java.awt.Font("Arial", 2, 10));
        lblHint.setForeground(new java.awt.Color(149, 165, 166));
        lblHint.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblHint.setText("usuario: admin  |  contrasena: 1234");
        panelForm.add(lblHint);
        lblHint.setBounds(40, 308, 370, 18);

        lblVersion.setFont(new java.awt.Font("Arial", 0, 10));
        lblVersion.setForeground(new java.awt.Color(149, 165, 166));
        lblVersion.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblVersion.setText("v1.0  2025 Sistema Escolar");
        panelForm.add(lblVersion);
        lblVersion.setBounds(40, 335, 370, 16);

        getContentPane().add(panelForm);
        panelForm.setBounds(0, 160, 450, 360);

        pack();
        setSize(450, 530);
    }// </editor-fold>

    private void btnIngresarActionPerformed(java.awt.event.ActionEvent evt) {
        String usuario = txtUsuario.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();
        if (usuario.isEmpty() || password.isEmpty()) {
            lblMensaje.setText("Por favor ingresa usuario y contrasena.");
            lblMensaje.setForeground(new Color(231, 76, 60)); return;
        }
        if (usuario.equals("admin") && password.equals("1234")) {
            lblMensaje.setText("Acceso correcto. Cargando...");
            lblMensaje.setForeground(new Color(39, 174, 96));
            Timer t = new Timer(800, e -> {
                new MenuPrincipal(usuario).setVisible(true); dispose();
            }); t.setRepeats(false); t.start();
        } else {
            lblMensaje.setText("Usuario o contrasena incorrectos.");
            lblMensaje.setForeground(new Color(231, 76, 60));
            txtPassword.setText("");
        }
    }

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {
        System.exit(0);
    }

    public static void main(String args[]) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception e) {}
        java.awt.EventQueue.invokeLater(() -> new Login().setVisible(true));
    }

    // Variables declaration - do not modify
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnIngresar;
    private javax.swing.JLabel lblHint;
    private javax.swing.JLabel lblIcono;
    private javax.swing.JLabel lblMensaje;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblVersion;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JPanel panelForm;
    private javax.swing.JPanel panelHeader;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration
}
