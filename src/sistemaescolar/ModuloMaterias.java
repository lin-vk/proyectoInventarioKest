package sistemaescolar;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;

/**
 * Módulo 3: Gestión de Materias
 */
public class ModuloMaterias extends JPanel {

    private final Color COLOR_PRIMARIO = new Color(22, 160, 133);
    private final Color COLOR_FONDO    = new Color(236, 240, 241);
    private final Color COLOR_BLANCO   = Color.WHITE;

    private JTable tabla;
    private DefaultTableModel modelo;
    private JTextField txtId, txtNombre, txtCreditos, txtDescripcion;
    private JComboBox<String> cmbArea, cmbSemestre;
    private JButton btnGuardar, btnEliminar, btnLimpiar;

    public ModuloMaterias() { initComponents(); cargarDatos(); }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBackground(COLOR_FONDO);
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Título
        JPanel pTitulo = new JPanel(new BorderLayout());
        pTitulo.setBackground(COLOR_PRIMARIO);
        pTitulo.setBorder(BorderFactory.createEmptyBorder(12, 18, 12, 18));
        JLabel lbl = new JLabel("📚  Gestión de Materias");
        lbl.setFont(new Font("Arial", Font.BOLD, 16)); lbl.setForeground(Color.WHITE);
        pTitulo.add(lbl, BorderLayout.WEST);
        JLabel sub = new JLabel("Plan de estudios y asignaturas");
        sub.setFont(new Font("Arial", Font.PLAIN, 11)); sub.setForeground(new Color(180, 230, 220));
        pTitulo.add(sub, BorderLayout.EAST);

        // Formulario
        JPanel pForm = new JPanel(null);
        pForm.setBackground(COLOR_BLANCO);
        pForm.setPreferredSize(new Dimension(260, 0));
        pForm.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199)),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        addLbl(pForm, "Clave:", 30);       txtId          = addTF(pForm, 55);
        addLbl(pForm, "Nombre:", 105);     txtNombre      = addTF(pForm, 130);
        addLbl(pForm, "Créditos:", 180);   txtCreditos    = addTF(pForm, 205);
        addLbl(pForm, "Descripción:", 255);txtDescripcion = addTF(pForm, 280);

        addLbl(pForm, "Área:", 330);
        cmbArea = new JComboBox<>(new String[]{"Ciencias Exactas","Humanidades","Idiomas","Tecnología","Arte"});
        cmbArea.setBounds(0, 353, 220, 30); pForm.add(cmbArea);

        addLbl(pForm, "Semestre:", 400);
        cmbSemestre = new JComboBox<>(new String[]{"1°","2°","3°","4°","5°","6°"});
        cmbSemestre.setBounds(0, 423, 220, 30); pForm.add(cmbSemestre);

        btnGuardar  = addBtn(pForm, "💾 Guardar",  new Color(39,174,96),  470);
        btnEliminar = addBtn(pForm, "🗑 Eliminar", new Color(231,76,60),  515);
        btnLimpiar  = addBtn(pForm, "🔄 Limpiar",  new Color(149,165,166),560);

        // Tabla
        String[] cols = {"Clave","Nombre","Créditos","Área","Semestre","Descripción"};
        modelo = new DefaultTableModel(cols, 0) { @Override public boolean isCellEditable(int r, int c){ return false; } };
        tabla = new JTable(modelo);
        tabla.setFont(new Font("Arial", Font.PLAIN, 12)); tabla.setRowHeight(26);
        tabla.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tabla.getTableHeader().setBackground(COLOR_PRIMARIO); tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.setSelectionBackground(new Color(200, 240, 235));

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199)));
        JPanel pTabla = new JPanel(new BorderLayout(5,5)); pTabla.setBackground(COLOR_FONDO);
        pTabla.add(scroll, BorderLayout.CENTER);

        // Eventos
        btnGuardar.addActionListener(e -> guardar());
        btnEliminar.addActionListener(e -> eliminar());
        btnLimpiar.addActionListener(e -> limpiar());
        tabla.getSelectionModel().addListSelectionListener(e -> cargarFila());

        add(pTitulo, BorderLayout.NORTH);
        add(pForm, BorderLayout.WEST);
        add(pTabla, BorderLayout.CENTER);
    }

    private void addLbl(JPanel p, String t, int y) {
        JLabel l = new JLabel(t); l.setBounds(0, y, 150, 20);
        l.setFont(new Font("Arial", Font.BOLD, 12)); l.setForeground(COLOR_PRIMARIO); p.add(l);
    }
    private JTextField addTF(JPanel p, int y) {
        JTextField tf = new JTextField(); tf.setBounds(0, y, 220, 32);
        tf.setFont(new Font("Arial", Font.PLAIN, 12));
        tf.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(189,195,199)), BorderFactory.createEmptyBorder(4,8,4,8)));
        p.add(tf); return tf;
    }
    private JButton addBtn(JPanel p, String t, Color c, int y) {
        JButton b = new JButton(t); b.setBounds(0, y, 220, 35);
        b.setBackground(c); b.setForeground(Color.WHITE); b.setFont(new Font("Arial", Font.BOLD, 12));
        b.setBorder(BorderFactory.createEmptyBorder()); b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR)); p.add(b); return b;
    }

    private void guardar() {
        if (txtId.getText().trim().isEmpty() || txtNombre.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Clave y Nombre son obligatorios.","Aviso", JOptionPane.WARNING_MESSAGE); return;
        }
        modelo.addRow(new Object[]{txtId.getText().trim(), txtNombre.getText().trim(), txtCreditos.getText().trim(),
            cmbArea.getSelectedItem(), cmbSemestre.getSelectedItem(), txtDescripcion.getText().trim()});
        limpiar();
        JOptionPane.showMessageDialog(this,"✔ Materia guardada.","Éxito", JOptionPane.INFORMATION_MESSAGE);
    }
    private void eliminar() {
        int f = tabla.getSelectedRow(); if (f==-1){JOptionPane.showMessageDialog(this,"Selecciona una materia.","Aviso", JOptionPane.WARNING_MESSAGE);return;}
        if (JOptionPane.showConfirmDialog(this,"¿Eliminar materia?","Confirmar", JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){ modelo.removeRow(f); limpiar(); }
    }
    private void cargarFila() {
        int f = tabla.getSelectedRow(); if(f==-1) return;
        txtId.setText((String)modelo.getValueAt(f,0)); txtNombre.setText((String)modelo.getValueAt(f,1));
        txtCreditos.setText((String)modelo.getValueAt(f,2)); cmbArea.setSelectedItem(modelo.getValueAt(f,3));
        cmbSemestre.setSelectedItem(modelo.getValueAt(f,4)); txtDescripcion.setText((String)modelo.getValueAt(f,5));
    }
    private void limpiar() {
        txtId.setText(""); txtNombre.setText(""); txtCreditos.setText(""); txtDescripcion.setText("");
        cmbArea.setSelectedIndex(0); cmbSemestre.setSelectedIndex(0); tabla.clearSelection();
    }
    private void cargarDatos() {
        modelo.addRow(new Object[]{"MAT101","Matemáticas I","8","Ciencias Exactas","1°","Álgebra y aritmética básica"});
        modelo.addRow(new Object[]{"ESP101","Español I","6","Humanidades","1°","Gramática y redacción"});
        modelo.addRow(new Object[]{"ING101","Inglés I","6","Idiomas","1°","Nivel básico A1"});
        modelo.addRow(new Object[]{"BIO101","Biología","8","Ciencias Exactas","2°","Biología celular"});
        modelo.addRow(new Object[]{"HIS101","Historia","6","Humanidades","2°","Historia universal"});
        modelo.addRow(new Object[]{"INF101","Informática","6","Tecnología","3°","Fundamentos de cómputo"});
    }
}
