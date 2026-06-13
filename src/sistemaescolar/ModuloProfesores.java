package sistemaescolar;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;

public class ModuloProfesores extends javax.swing.JPanel {

    private DefaultTableModel modeloTabla;

    public ModuloProfesores() {
        initComponents();
        modeloTabla = (DefaultTableModel) tablaProfesores.getModel();
        tablaProfesores.getTableHeader().setBackground(new Color(142, 68, 173));
        tablaProfesores.getTableHeader().setForeground(Color.WHITE);
        tablaProfesores.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        cargarDatos();
        tablaProfesores.getSelectionModel().addListSelectionListener(e -> cargarFila());
    }

    private void cargarFila() {
        int f = tablaProfesores.getSelectedRow(); if (f == -1) return;
        txtId.setText((String) modeloTabla.getValueAt(f, 0));
        txtNombre.setText((String) modeloTabla.getValueAt(f, 1));
        txtApellido.setText((String) modeloTabla.getValueAt(f, 2));
        txtEspecialidad.setText((String) modeloTabla.getValueAt(f, 3));
        cmbDepartamento.setSelectedItem(modeloTabla.getValueAt(f, 4));
    }

    private void cargarDatos() {
        modeloTabla.addRow(new Object[]{"P001","Roberto","Hernandez","Matematicas","Matematicas"});
        modeloTabla.addRow(new Object[]{"P002","Laura","Sanchez","Biologia","Ciencias"});
        modeloTabla.addRow(new Object[]{"P003","Miguel","Vargas","Historia","Humanidades"});
        modeloTabla.addRow(new Object[]{"P004","Elena","Morales","Ingles","Idiomas"});
        modeloTabla.addRow(new Object[]{"P005","Jorge","Fuentes","Fisica","Ciencias"});
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">
    private void initComponents() {
        panelTitulo = new javax.swing.JPanel();
        lblTituloModulo = new javax.swing.JLabel();
        panelFormulario = new javax.swing.JPanel();
        lblId = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblApellido = new javax.swing.JLabel();
        txtApellido = new javax.swing.JTextField();
        lblEspecialidad = new javax.swing.JLabel();
        txtEspecialidad = new javax.swing.JTextField();
        lblDepartamento = new javax.swing.JLabel();
        cmbDepartamento = new javax.swing.JComboBox<>();
        btnGuardar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaProfesores = new javax.swing.JTable();

        setLayout(null);

        panelTitulo.setBackground(new java.awt.Color(142, 68, 173));
        panelTitulo.setLayout(null);
        lblTituloModulo.setFont(new java.awt.Font("Arial", 1, 16));
        lblTituloModulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTituloModulo.setText("Gestion de Profesores");
        panelTitulo.add(lblTituloModulo); lblTituloModulo.setBounds(18, 12, 400, 26);
        add(panelTitulo); panelTitulo.setBounds(0, 0, 890, 50);

        panelFormulario.setBackground(new java.awt.Color(255, 255, 255));
        panelFormulario.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(189, 195, 199)));
        panelFormulario.setLayout(null);

        lblId.setFont(new java.awt.Font("Arial", 1, 12)); lblId.setForeground(new java.awt.Color(142, 68, 173)); lblId.setText("ID Profesor:");
        panelFormulario.add(lblId); lblId.setBounds(15, 15, 150, 20);
        panelFormulario.add(txtId); txtId.setBounds(15, 38, 230, 32);

        lblNombre.setFont(new java.awt.Font("Arial", 1, 12)); lblNombre.setForeground(new java.awt.Color(142, 68, 173)); lblNombre.setText("Nombre:");
        panelFormulario.add(lblNombre); lblNombre.setBounds(15, 82, 120, 20);
        panelFormulario.add(txtNombre); txtNombre.setBounds(15, 105, 230, 32);

        lblApellido.setFont(new java.awt.Font("Arial", 1, 12)); lblApellido.setForeground(new java.awt.Color(142, 68, 173)); lblApellido.setText("Apellido:");
        panelFormulario.add(lblApellido); lblApellido.setBounds(15, 149, 120, 20);
        panelFormulario.add(txtApellido); txtApellido.setBounds(15, 172, 230, 32);

        lblEspecialidad.setFont(new java.awt.Font("Arial", 1, 12)); lblEspecialidad.setForeground(new java.awt.Color(142, 68, 173)); lblEspecialidad.setText("Especialidad:");
        panelFormulario.add(lblEspecialidad); lblEspecialidad.setBounds(15, 216, 150, 20);
        panelFormulario.add(txtEspecialidad); txtEspecialidad.setBounds(15, 239, 230, 32);

        lblDepartamento.setFont(new java.awt.Font("Arial", 1, 12)); lblDepartamento.setForeground(new java.awt.Color(142, 68, 173)); lblDepartamento.setText("Departamento:");
        panelFormulario.add(lblDepartamento); lblDepartamento.setBounds(15, 283, 150, 20);
        cmbDepartamento.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Ciencias","Matematicas","Humanidades","Idiomas","Arte y Cultura"}));
        panelFormulario.add(cmbDepartamento); cmbDepartamento.setBounds(15, 306, 230, 30);

        btnGuardar.setBackground(new java.awt.Color(39, 174, 96)); btnGuardar.setFont(new java.awt.Font("Arial", 1, 12)); btnGuardar.setForeground(Color.WHITE); btnGuardar.setText("Guardar"); btnGuardar.setOpaque(true);
        btnGuardar.addActionListener(evt -> btnGuardarActionPerformed(evt));
        panelFormulario.add(btnGuardar); btnGuardar.setBounds(15, 355, 230, 35);

        btnEliminar.setBackground(new java.awt.Color(231, 76, 60)); btnEliminar.setFont(new java.awt.Font("Arial", 1, 12)); btnEliminar.setForeground(Color.WHITE); btnEliminar.setText("Eliminar"); btnEliminar.setOpaque(true);
        btnEliminar.addActionListener(evt -> btnEliminarActionPerformed(evt));
        panelFormulario.add(btnEliminar); btnEliminar.setBounds(15, 400, 230, 35);

        btnLimpiar.setFont(new java.awt.Font("Arial", 1, 12)); btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(evt -> btnLimpiarActionPerformed(evt));
        panelFormulario.add(btnLimpiar); btnLimpiar.setBounds(15, 445, 230, 35);

        add(panelFormulario); panelFormulario.setBounds(0, 50, 260, 570);

        tablaProfesores.setModel(new javax.swing.table.DefaultTableModel(
            new Object[]{"ID","Nombre","Apellido","Especialidad","Departamento"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        });
        tablaProfesores.setRowHeight(26);
        jScrollPane1.setViewportView(tablaProfesores);
        add(jScrollPane1); jScrollPane1.setBounds(265, 60, 620, 550);
    }// </editor-fold>

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {
        if (txtId.getText().trim().isEmpty() || txtNombre.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "ID y Nombre son obligatorios.", "Aviso", JOptionPane.WARNING_MESSAGE); return;
        }
        modeloTabla.addRow(new Object[]{txtId.getText().trim(), txtNombre.getText().trim(), txtApellido.getText().trim(), txtEspecialidad.getText().trim(), cmbDepartamento.getSelectedItem()});
        limpiar(); JOptionPane.showMessageDialog(this, "Profesor guardado.", "Exito", JOptionPane.INFORMATION_MESSAGE);
    }
    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {
        int f = tablaProfesores.getSelectedRow();
        if (f == -1) { JOptionPane.showMessageDialog(this, "Selecciona un profesor.", "Aviso", JOptionPane.WARNING_MESSAGE); return; }
        if (JOptionPane.showConfirmDialog(this, "Eliminar profesor?", "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) { modeloTabla.removeRow(f); limpiar(); }
    }
    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) { limpiar(); }
    private void limpiar() { txtId.setText(""); txtNombre.setText(""); txtApellido.setText(""); txtEspecialidad.setText(""); cmbDepartamento.setSelectedIndex(0); tablaProfesores.clearSelection(); }

    // Variables declaration - do not modify
    private javax.swing.JButton btnEliminar, btnGuardar, btnLimpiar;
    private javax.swing.JComboBox<String> cmbDepartamento;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblApellido, lblDepartamento, lblEspecialidad, lblId, lblNombre, lblTituloModulo;
    private javax.swing.JPanel panelFormulario, panelTitulo;
    private javax.swing.JTable tablaProfesores;
    private javax.swing.JTextField txtApellido, txtEspecialidad, txtId, txtNombre;
    // End of variables declaration
}
