package sistemaescolar;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;

public class ModuloAlumnos extends javax.swing.JPanel {

    private DefaultTableModel modeloTabla;

    public ModuloAlumnos() {
        initComponents();
        modeloTabla = (DefaultTableModel) tablaAlumnos.getModel();
        tablaAlumnos.getTableHeader().setBackground(new Color(25, 84, 123));
        tablaAlumnos.getTableHeader().setForeground(Color.WHITE);
        tablaAlumnos.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        cargarDatos();
        tablaAlumnos.getSelectionModel().addListSelectionListener(e -> cargarFila());
    }

    private void cargarFila() {
        int f = tablaAlumnos.getSelectedRow(); if (f == -1) return;
        txtMatricula.setText((String) modeloTabla.getValueAt(f, 0));
        txtNombre.setText((String) modeloTabla.getValueAt(f, 1));
        txtApellido.setText((String) modeloTabla.getValueAt(f, 2));
        txtEmail.setText((String) modeloTabla.getValueAt(f, 3));
        txtGrado.setText((String) modeloTabla.getValueAt(f, 4));
        cmbTurno.setSelectedItem(modeloTabla.getValueAt(f, 5));
    }

    private void cargarDatos() {
        modeloTabla.addRow(new Object[]{"A001","Maria","Gonzalez","maria@escuela.edu","3A","Matutino"});
        modeloTabla.addRow(new Object[]{"A002","Carlos","Ramirez","carlos@escuela.edu","2B","Vespertino"});
        modeloTabla.addRow(new Object[]{"A003","Sofia","Lopez","sofia@escuela.edu","1A","Matutino"});
        modeloTabla.addRow(new Object[]{"A004","Luis","Martinez","luis@escuela.edu","3C","Nocturno"});
        modeloTabla.addRow(new Object[]{"A005","Ana","Torres","ana@escuela.edu","2A","Matutino"});
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">
    private void initComponents() {

        panelTitulo = new javax.swing.JPanel();
        lblTituloModulo = new javax.swing.JLabel();
        panelFormulario = new javax.swing.JPanel();
        lblMatricula = new javax.swing.JLabel();
        txtMatricula = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblApellido = new javax.swing.JLabel();
        txtApellido = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        lblGrado = new javax.swing.JLabel();
        txtGrado = new javax.swing.JTextField();
        lblTurno = new javax.swing.JLabel();
        cmbTurno = new javax.swing.JComboBox<>();
        btnGuardar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaAlumnos = new javax.swing.JTable();

        setLayout(null);

        panelTitulo.setBackground(new java.awt.Color(25, 84, 123));
        panelTitulo.setLayout(null);
        lblTituloModulo.setFont(new java.awt.Font("Arial", 1, 16));
        lblTituloModulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTituloModulo.setText("Gestion de Alumnos");
        panelTitulo.add(lblTituloModulo);
        lblTituloModulo.setBounds(18, 12, 400, 26);
        add(panelTitulo);
        panelTitulo.setBounds(0, 0, 890, 50);

        panelFormulario.setBackground(new java.awt.Color(255, 255, 255));
        panelFormulario.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(189, 195, 199)));
        panelFormulario.setLayout(null);

        lblMatricula.setFont(new java.awt.Font("Arial", 1, 12));
        lblMatricula.setForeground(new java.awt.Color(25, 84, 123));
        lblMatricula.setText("Matricula:");
        panelFormulario.add(lblMatricula); lblMatricula.setBounds(15, 15, 120, 20);
        txtMatricula.setFont(new java.awt.Font("Arial", 0, 12));
        panelFormulario.add(txtMatricula); txtMatricula.setBounds(15, 38, 230, 32);

        lblNombre.setFont(new java.awt.Font("Arial", 1, 12));
        lblNombre.setForeground(new java.awt.Color(25, 84, 123));
        lblNombre.setText("Nombre:");
        panelFormulario.add(lblNombre); lblNombre.setBounds(15, 82, 120, 20);
        txtNombre.setFont(new java.awt.Font("Arial", 0, 12));
        panelFormulario.add(txtNombre); txtNombre.setBounds(15, 105, 230, 32);

        lblApellido.setFont(new java.awt.Font("Arial", 1, 12));
        lblApellido.setForeground(new java.awt.Color(25, 84, 123));
        lblApellido.setText("Apellido:");
        panelFormulario.add(lblApellido); lblApellido.setBounds(15, 149, 120, 20);
        txtApellido.setFont(new java.awt.Font("Arial", 0, 12));
        panelFormulario.add(txtApellido); txtApellido.setBounds(15, 172, 230, 32);

        lblEmail.setFont(new java.awt.Font("Arial", 1, 12));
        lblEmail.setForeground(new java.awt.Color(25, 84, 123));
        lblEmail.setText("Email:");
        panelFormulario.add(lblEmail); lblEmail.setBounds(15, 216, 120, 20);
        txtEmail.setFont(new java.awt.Font("Arial", 0, 12));
        panelFormulario.add(txtEmail); txtEmail.setBounds(15, 239, 230, 32);

        lblGrado.setFont(new java.awt.Font("Arial", 1, 12));
        lblGrado.setForeground(new java.awt.Color(25, 84, 123));
        lblGrado.setText("Grado:");
        panelFormulario.add(lblGrado); lblGrado.setBounds(15, 283, 120, 20);
        txtGrado.setFont(new java.awt.Font("Arial", 0, 12));
        panelFormulario.add(txtGrado); txtGrado.setBounds(15, 306, 230, 32);

        lblTurno.setFont(new java.awt.Font("Arial", 1, 12));
        lblTurno.setForeground(new java.awt.Color(25, 84, 123));
        lblTurno.setText("Turno:");
        panelFormulario.add(lblTurno); lblTurno.setBounds(15, 350, 120, 20);
        cmbTurno.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Matutino","Vespertino","Nocturno"}));
        cmbTurno.setFont(new java.awt.Font("Arial", 0, 12));
        panelFormulario.add(cmbTurno); cmbTurno.setBounds(15, 373, 230, 30);

        btnGuardar.setBackground(new java.awt.Color(39, 174, 96));
        btnGuardar.setFont(new java.awt.Font("Arial", 1, 12));
        btnGuardar.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardar.setText("Guardar");
        btnGuardar.setOpaque(true);
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) { btnGuardarActionPerformed(evt); }
        });
        panelFormulario.add(btnGuardar); btnGuardar.setBounds(15, 420, 230, 35);

        btnEliminar.setBackground(new java.awt.Color(231, 76, 60));
        btnEliminar.setFont(new java.awt.Font("Arial", 1, 12));
        btnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        btnEliminar.setText("Eliminar");
        btnEliminar.setOpaque(true);
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) { btnEliminarActionPerformed(evt); }
        });
        panelFormulario.add(btnEliminar); btnEliminar.setBounds(15, 465, 230, 35);

        btnLimpiar.setFont(new java.awt.Font("Arial", 1, 12));
        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) { btnLimpiarActionPerformed(evt); }
        });
        panelFormulario.add(btnLimpiar); btnLimpiar.setBounds(15, 510, 230, 35);

        add(panelFormulario); panelFormulario.setBounds(0, 50, 260, 570);

        tablaAlumnos.setFont(new java.awt.Font("Arial", 0, 12));
        tablaAlumnos.setModel(new javax.swing.table.DefaultTableModel(
            new Object[]{"Matricula","Nombre","Apellido","Email","Grado","Turno"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        });
        tablaAlumnos.setRowHeight(26);
        tablaAlumnos.setSelectionBackground(new java.awt.Color(210, 230, 250));
        jScrollPane1.setViewportView(tablaAlumnos);
        add(jScrollPane1); jScrollPane1.setBounds(265, 60, 620, 550);
    }// </editor-fold>

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {
        if (txtMatricula.getText().trim().isEmpty() || txtNombre.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Matricula y Nombre son obligatorios.", "Aviso", JOptionPane.WARNING_MESSAGE); return;
        }
        modeloTabla.addRow(new Object[]{txtMatricula.getText().trim(), txtNombre.getText().trim(),
            txtApellido.getText().trim(), txtEmail.getText().trim(), txtGrado.getText().trim(), cmbTurno.getSelectedItem()});
        limpiar();
        JOptionPane.showMessageDialog(this, "Alumno guardado correctamente.", "Exito", JOptionPane.INFORMATION_MESSAGE);
    }
    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {
        int f = tablaAlumnos.getSelectedRow();
        if (f == -1) { JOptionPane.showMessageDialog(this, "Selecciona un alumno.", "Aviso", JOptionPane.WARNING_MESSAGE); return; }
        if (JOptionPane.showConfirmDialog(this, "Eliminar alumno?", "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) { modeloTabla.removeRow(f); limpiar(); }
    }
    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) { limpiar(); }
    private void limpiar() {
        txtMatricula.setText(""); txtNombre.setText(""); txtApellido.setText("");
        txtEmail.setText(""); txtGrado.setText(""); cmbTurno.setSelectedIndex(0); tablaAlumnos.clearSelection();
    }

    // Variables declaration - do not modify
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JComboBox<String> cmbTurno;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblApellido;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblGrado;
    private javax.swing.JLabel lblMatricula;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblTituloModulo;
    private javax.swing.JLabel lblTurno;
    private javax.swing.JPanel panelFormulario;
    private javax.swing.JPanel panelTitulo;
    private javax.swing.JTable tablaAlumnos;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtGrado;
    private javax.swing.JTextField txtMatricula;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration
}
