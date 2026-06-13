package sistemaescolar;

import javax.swing.*;
import java.awt.*;

public class MenuPrincipal extends javax.swing.JFrame {

    private String usuarioActual;

    public MenuPrincipal(String usuario) {
        this.usuarioActual = usuario;
        initComponents();
        setLocationRelativeTo(null);
        lblUsuarioInfo.setText("Usuario: " + usuario.toUpperCase());
        cargarModulo(new ModuloAlumnos());
        btnAlumnos.setBackground(new Color(52, 152, 219));
    }

    private void cargarModulo(JPanel modulo) {
        panelContenido.removeAll();
        panelContenido.add(modulo, BorderLayout.CENTER);
        panelContenido.revalidate();
        panelContenido.repaint();
    }

    private void resetBotones() {
        Color c = new Color(30, 50, 80);
        btnAlumnos.setBackground(c);
        btnProfesores.setBackground(c);
        btnMaterias.setBackground(c);
        btnCalificaciones.setBackground(c);
        btnHorarios.setBackground(c);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">
    private void initComponents() {

        panelHeader = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblUsuarioInfo = new javax.swing.JLabel();
        btnLogout = new javax.swing.JButton();
        panelSidebar = new javax.swing.JPanel();
        lblMenuTitulo = new javax.swing.JLabel();
        btnAlumnos = new javax.swing.JButton();
        btnProfesores = new javax.swing.JButton();
        btnMaterias = new javax.swing.JButton();
        btnCalificaciones = new javax.swing.JButton();
        btnHorarios = new javax.swing.JButton();
        panelContenido = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sistema Escolar - Menu Principal");
        getContentPane().setLayout(null);

        panelHeader.setBackground(new java.awt.Color(25, 84, 123));
        panelHeader.setLayout(null);

        lblTitulo.setFont(new java.awt.Font("Arial", 1, 18));
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("SISTEMA DE GESTION ESCOLAR");
        panelHeader.add(lblTitulo);
        lblTitulo.setBounds(20, 15, 500, 30);

        lblUsuarioInfo.setFont(new java.awt.Font("Arial", 1, 12));
        lblUsuarioInfo.setForeground(new java.awt.Color(180, 210, 230));
        lblUsuarioInfo.setText("Usuario: ADMIN");
        panelHeader.add(lblUsuarioInfo);
        lblUsuarioInfo.setBounds(800, 10, 180, 20);

        btnLogout.setBackground(new java.awt.Color(231, 76, 60));
        btnLogout.setFont(new java.awt.Font("Arial", 1, 11));
        btnLogout.setForeground(new java.awt.Color(255, 255, 255));
        btnLogout.setText("Cerrar Sesion");
        btnLogout.setOpaque(true);
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });
        panelHeader.add(btnLogout);
        btnLogout.setBounds(990, 15, 100, 30);

        getContentPane().add(panelHeader);
        panelHeader.setBounds(0, 0, 1100, 60);

        panelSidebar.setBackground(new java.awt.Color(30, 50, 80));
        panelSidebar.setLayout(null);

        lblMenuTitulo.setFont(new java.awt.Font("Arial", 1, 11));
        lblMenuTitulo.setForeground(new java.awt.Color(100, 140, 180));
        lblMenuTitulo.setText("  MODULOS DEL SISTEMA");
        panelSidebar.add(lblMenuTitulo);
        lblMenuTitulo.setBounds(0, 15, 210, 25);

        btnAlumnos.setBackground(new java.awt.Color(30, 50, 80));
        btnAlumnos.setFont(new java.awt.Font("Arial", 0, 13));
        btnAlumnos.setForeground(new java.awt.Color(200, 220, 240));
        btnAlumnos.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnAlumnos.setText("  Alumnos");
        btnAlumnos.setOpaque(true);
        btnAlumnos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlumnosActionPerformed(evt);
            }
        });
        panelSidebar.add(btnAlumnos);
        btnAlumnos.setBounds(0, 50, 210, 46);

        btnProfesores.setBackground(new java.awt.Color(30, 50, 80));
        btnProfesores.setFont(new java.awt.Font("Arial", 0, 13));
        btnProfesores.setForeground(new java.awt.Color(200, 220, 240));
        btnProfesores.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnProfesores.setText("  Profesores");
        btnProfesores.setOpaque(true);
        btnProfesores.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProfesoresActionPerformed(evt);
            }
        });
        panelSidebar.add(btnProfesores);
        btnProfesores.setBounds(0, 100, 210, 46);

        btnMaterias.setBackground(new java.awt.Color(30, 50, 80));
        btnMaterias.setFont(new java.awt.Font("Arial", 0, 13));
        btnMaterias.setForeground(new java.awt.Color(200, 220, 240));
        btnMaterias.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnMaterias.setText("  Materias");
        btnMaterias.setOpaque(true);
        btnMaterias.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMateriasActionPerformed(evt);
            }
        });
        panelSidebar.add(btnMaterias);
        btnMaterias.setBounds(0, 150, 210, 46);

        btnCalificaciones.setBackground(new java.awt.Color(30, 50, 80));
        btnCalificaciones.setFont(new java.awt.Font("Arial", 0, 13));
        btnCalificaciones.setForeground(new java.awt.Color(200, 220, 240));
        btnCalificaciones.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnCalificaciones.setText("  Calificaciones");
        btnCalificaciones.setOpaque(true);
        btnCalificaciones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCalificacionesActionPerformed(evt);
            }
        });
        panelSidebar.add(btnCalificaciones);
        btnCalificaciones.setBounds(0, 200, 210, 46);

        btnHorarios.setBackground(new java.awt.Color(30, 50, 80));
        btnHorarios.setFont(new java.awt.Font("Arial", 0, 13));
        btnHorarios.setForeground(new java.awt.Color(200, 220, 240));
        btnHorarios.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnHorarios.setText("  Horarios");
        btnHorarios.setOpaque(true);
        btnHorarios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHorariosActionPerformed(evt);
            }
        });
        panelSidebar.add(btnHorarios);
        btnHorarios.setBounds(0, 250, 210, 46);

        getContentPane().add(panelSidebar);
        panelSidebar.setBounds(0, 60, 210, 620);

        panelContenido.setBackground(new java.awt.Color(236, 240, 241));
        panelContenido.setLayout(new java.awt.BorderLayout());
        getContentPane().add(panelContenido);
        panelContenido.setBounds(210, 60, 890, 620);

        pack();
        setSize(1100, 720);
    }// </editor-fold>

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {
        dispose(); new Login().setVisible(true);
    }
    private void btnAlumnosActionPerformed(java.awt.event.ActionEvent evt) {
        resetBotones(); btnAlumnos.setBackground(new Color(52,152,219)); cargarModulo(new ModuloAlumnos());
    }
    private void btnProfesoresActionPerformed(java.awt.event.ActionEvent evt) {
        resetBotones(); btnProfesores.setBackground(new Color(52,152,219)); cargarModulo(new ModuloProfesores());
    }
    private void btnMateriasActionPerformed(java.awt.event.ActionEvent evt) {
        resetBotones(); btnMaterias.setBackground(new Color(52,152,219)); cargarModulo(new ModuloMaterias());
    }
    private void btnCalificacionesActionPerformed(java.awt.event.ActionEvent evt) {
        resetBotones(); btnCalificaciones.setBackground(new Color(52,152,219)); cargarModulo(new ModuloCalificaciones());
    }
    private void btnHorariosActionPerformed(java.awt.event.ActionEvent evt) {
        resetBotones(); btnHorarios.setBackground(new Color(52,152,219)); cargarModulo(new ModuloHorarios());
    }

    // Variables declaration - do not modify
    private javax.swing.JButton btnAlumnos;
    private javax.swing.JButton btnCalificaciones;
    private javax.swing.JButton btnHorarios;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnMaterias;
    private javax.swing.JButton btnProfesores;
    private javax.swing.JLabel lblMenuTitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblUsuarioInfo;
    private javax.swing.JPanel panelContenido;
    private javax.swing.JPanel panelHeader;
    private javax.swing.JPanel panelSidebar;
    // End of variables declaration
}
