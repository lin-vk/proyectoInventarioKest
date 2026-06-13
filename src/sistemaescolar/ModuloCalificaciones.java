package sistemaescolar;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;

/**
 * Módulo 4: Calificaciones
 */
public class ModuloCalificaciones extends JPanel {

    private final Color COLOR_PRIMARIO = new Color(211, 84, 0);
    private final Color COLOR_FONDO    = new Color(236, 240, 241);
    private final Color COLOR_BLANCO   = Color.WHITE;

    private JTable tabla;
    private DefaultTableModel modelo;
    private JComboBox<String> cmbAlumno, cmbMateria, cmbPeriodo;
    private JTextField txtParcial1, txtParcial2, txtParcial3, txtFinal;
    private JButton btnGuardar, btnCalcular, btnLimpiar;
    private JLabel lblPromedio;

    public ModuloCalificaciones() { initComponents(); cargarDatos(); }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBackground(COLOR_FONDO);
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Título
        JPanel pTitulo = new JPanel(new BorderLayout());
        pTitulo.setBackground(COLOR_PRIMARIO);
        pTitulo.setBorder(BorderFactory.createEmptyBorder(12, 18, 12, 18));
        JLabel lbl = new JLabel("📊  Registro de Calificaciones");
        lbl.setFont(new Font("Arial", Font.BOLD, 16)); lbl.setForeground(Color.WHITE);
        pTitulo.add(lbl, BorderLayout.WEST);
        JLabel sub = new JLabel("Control de evaluaciones y promedios");
        sub.setFont(new Font("Arial", Font.PLAIN, 11)); sub.setForeground(new Color(240, 200, 180));
        pTitulo.add(sub, BorderLayout.EAST);

        // Formulario
        JPanel pForm = new JPanel(null);
        pForm.setBackground(COLOR_BLANCO);
        pForm.setPreferredSize(new Dimension(260, 0));
        pForm.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189,195,199)),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        addL(pForm, "Alumno:", 30);
        cmbAlumno = new JComboBox<>(new String[]{"A001 - María González","A002 - Carlos Ramírez","A003 - Sofía López","A004 - Luis Martínez","A005 - Ana Torres"});
        cmbAlumno.setBounds(0, 53, 220, 30); pForm.add(cmbAlumno);

        addL(pForm, "Materia:", 100);
        cmbMateria = new JComboBox<>(new String[]{"MAT101 - Matemáticas","ESP101 - Español","ING101 - Inglés","BIO101 - Biología","HIS101 - Historia"});
        cmbMateria.setBounds(0, 123, 220, 30); pForm.add(cmbMateria);

        addL(pForm, "Período:", 170);
        cmbPeriodo = new JComboBox<>(new String[]{"2025-A","2025-B","2026-A"});
        cmbPeriodo.setBounds(0, 193, 220, 30); pForm.add(cmbPeriodo);

        addL(pForm, "Parcial 1 (0-10):", 240); txtParcial1 = addTF(pForm, 263);
        addL(pForm, "Parcial 2 (0-10):", 310); txtParcial2 = addTF(pForm, 333);
        addL(pForm, "Parcial 3 (0-10):", 380); txtParcial3 = addTF(pForm, 403);

        // Promedio
        lblPromedio = new JLabel("Promedio Final: ---");
        lblPromedio.setBounds(0, 450, 220, 30);
        lblPromedio.setFont(new Font("Arial", Font.BOLD, 14));
        lblPromedio.setForeground(COLOR_PRIMARIO);
        lblPromedio.setHorizontalAlignment(SwingConstants.CENTER);
        lblPromedio.setBorder(BorderFactory.createLineBorder(COLOR_PRIMARIO));
        pForm.add(lblPromedio);

        btnCalcular = addBtn(pForm, "🔢 Calcular Promedio", new Color(52,152,219), 495);
        btnGuardar  = addBtn(pForm, "💾 Guardar",           new Color(39,174,96),  540);
        btnLimpiar  = addBtn(pForm, "🔄 Limpiar",           new Color(149,165,166),585);

        // Tabla
        String[] cols = {"Alumno","Materia","Período","Parcial 1","Parcial 2","Parcial 3","Promedio","Estado"};
        modelo = new DefaultTableModel(cols, 0) { @Override public boolean isCellEditable(int r,int c){return false;} };
        tabla = new JTable(modelo);
        tabla.setFont(new Font("Arial", Font.PLAIN, 12)); tabla.setRowHeight(26);
        tabla.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tabla.getTableHeader().setBackground(COLOR_PRIMARIO); tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.setSelectionBackground(new Color(250, 220, 200));
        tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int r, int c) {
                Component comp = super.getTableCellRendererComponent(t, v, sel, foc, r, c);
                if (!sel && c == 7) {
                    String val = v != null ? v.toString() : "";
                    comp.setBackground(val.equals("✔ Aprobado") ? new Color(220,255,220) : val.equals("✖ Reprobado") ? new Color(255,220,220) : Color.WHITE);
                } else if (!sel) comp.setBackground(Color.WHITE);
                return comp;
            }
        });

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(189,195,199)));
        JPanel pTabla = new JPanel(new BorderLayout(5,5)); pTabla.setBackground(COLOR_FONDO);
        pTabla.add(scroll, BorderLayout.CENTER);

        // Eventos
        btnCalcular.addActionListener(e -> calcularPromedio());
        btnGuardar.addActionListener(e -> guardar());
        btnLimpiar.addActionListener(e -> limpiar());
        tabla.getSelectionModel().addListSelectionListener(e -> cargarFila());

        add(pTitulo, BorderLayout.NORTH);
        add(pForm, BorderLayout.WEST);
        add(pTabla, BorderLayout.CENTER);
    }

    private void addL(JPanel p, String t, int y) {
        JLabel l = new JLabel(t); l.setBounds(0,y,200,20);
        l.setFont(new Font("Arial",Font.BOLD,12)); l.setForeground(COLOR_PRIMARIO); p.add(l);
    }
    private JTextField addTF(JPanel p, int y) {
        JTextField tf = new JTextField(); tf.setBounds(0,y,220,32);
        tf.setFont(new Font("Arial",Font.PLAIN,12));
        tf.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(189,195,199)),BorderFactory.createEmptyBorder(4,8,4,8)));
        p.add(tf); return tf;
    }
    private JButton addBtn(JPanel p, String t, Color c, int y) {
        JButton b = new JButton(t); b.setBounds(0,y,220,35);
        b.setBackground(c); b.setForeground(Color.WHITE); b.setFont(new Font("Arial",Font.BOLD,12));
        b.setBorder(BorderFactory.createEmptyBorder()); b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR)); p.add(b); return b;
    }

    private double getVal(JTextField tf) {
        try { return Double.parseDouble(tf.getText().trim()); } catch (Exception e) { return -1; }
    }

    private void calcularPromedio() {
        double p1 = getVal(txtParcial1), p2 = getVal(txtParcial2), p3 = getVal(txtParcial3);
        if (p1<0||p1>10||p2<0||p2>10||p3<0||p3>10) {
            JOptionPane.showMessageDialog(this,"Ingresa calificaciones válidas (0-10).","Aviso", JOptionPane.WARNING_MESSAGE); return;
        }
        double prom = (p1+p2+p3)/3.0;
        lblPromedio.setText(String.format("Promedio Final: %.1f", prom));
        lblPromedio.setForeground(prom>=6 ? new Color(39,174,96) : new Color(231,76,60));
    }

    private void guardar() {
        double p1=getVal(txtParcial1),p2=getVal(txtParcial2),p3=getVal(txtParcial3);
        if(p1<0||p2<0||p3<0){JOptionPane.showMessageDialog(this,"Calcula el promedio primero.","Aviso",JOptionPane.WARNING_MESSAGE);return;}
        double prom=(p1+p2+p3)/3.0;
        String estado = prom>=6 ? "✔ Aprobado" : "✖ Reprobado";
        modelo.addRow(new Object[]{cmbAlumno.getSelectedItem(),cmbMateria.getSelectedItem(),cmbPeriodo.getSelectedItem(),
            String.format("%.1f",p1),String.format("%.1f",p2),String.format("%.1f",p3),String.format("%.1f",prom),estado});
        limpiar();
        JOptionPane.showMessageDialog(this,"✔ Calificaciones guardadas.","Éxito",JOptionPane.INFORMATION_MESSAGE);
    }
    private void cargarFila() {
        int f=tabla.getSelectedRow(); if(f==-1) return;
        cmbAlumno.setSelectedItem(modelo.getValueAt(f,0)); cmbMateria.setSelectedItem(modelo.getValueAt(f,1));
        cmbPeriodo.setSelectedItem(modelo.getValueAt(f,2)); txtParcial1.setText((String)modelo.getValueAt(f,3));
        txtParcial2.setText((String)modelo.getValueAt(f,4)); txtParcial3.setText((String)modelo.getValueAt(f,5));
        lblPromedio.setText("Promedio Final: "+modelo.getValueAt(f,6));
    }
    private void limpiar() {
        cmbAlumno.setSelectedIndex(0); cmbMateria.setSelectedIndex(0); cmbPeriodo.setSelectedIndex(0);
        txtParcial1.setText(""); txtParcial2.setText(""); txtParcial3.setText("");
        lblPromedio.setText("Promedio Final: ---"); lblPromedio.setForeground(COLOR_PRIMARIO); tabla.clearSelection();
    }
    private void cargarDatos() {
        modelo.addRow(new Object[]{"A001 - María González","MAT101 - Matemáticas","2025-A","9.0","8.5","9.5","9.0","✔ Aprobado"});
        modelo.addRow(new Object[]{"A002 - Carlos Ramírez","ESP101 - Español","2025-A","7.0","6.5","8.0","7.2","✔ Aprobado"});
        modelo.addRow(new Object[]{"A003 - Sofía López","ING101 - Inglés","2025-A","5.0","4.5","5.5","5.0","✖ Reprobado"});
        modelo.addRow(new Object[]{"A004 - Luis Martínez","BIO101 - Biología","2025-A","8.0","9.0","8.5","8.5","✔ Aprobado"});
    }
}
