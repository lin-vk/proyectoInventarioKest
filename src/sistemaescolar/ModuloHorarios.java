package sistemaescolar;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;

/**
 * Módulo 5: Gestión de Horarios
 */
public class ModuloHorarios extends JPanel {

    private final Color COLOR_PRIMARIO = new Color(44, 62, 80);
    private final Color COLOR_ACENTO   = new Color(52, 73, 94);
    private final Color COLOR_FONDO    = new Color(236, 240, 241);
    private final Color COLOR_BLANCO   = Color.WHITE;

    private JTable tablaHorario;
    private DefaultTableModel modeloHorario;
    private JTable tablaAsig;
    private DefaultTableModel modeloAsig;
    private JComboBox<String> cmbGrupo, cmbDia, cmbHora, cmbMateria, cmbProfesor, cmbAula;
    private JButton btnAgregar, btnEliminar, btnLimpiar;

    public ModuloHorarios() { initComponents(); cargarDatos(); }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBackground(COLOR_FONDO);
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Título
        JPanel pTitulo = new JPanel(new BorderLayout());
        pTitulo.setBackground(COLOR_PRIMARIO);
        pTitulo.setBorder(BorderFactory.createEmptyBorder(12, 18, 12, 18));
        JLabel lbl = new JLabel("📅  Gestión de Horarios");
        lbl.setFont(new Font("Arial", Font.BOLD, 16)); lbl.setForeground(Color.WHITE);
        pTitulo.add(lbl, BorderLayout.WEST);
        JLabel sub = new JLabel("Programación de clases por grupo y turno");
        sub.setFont(new Font("Arial", Font.PLAIN, 11)); sub.setForeground(new Color(180, 200, 220));
        pTitulo.add(sub, BorderLayout.EAST);

        // Formulario izquierdo
        JPanel pForm = new JPanel(null);
        pForm.setBackground(COLOR_BLANCO);
        pForm.setPreferredSize(new Dimension(260, 0));
        pForm.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189,195,199)),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        addL(pForm, "Grupo:", 30);
        cmbGrupo = new JComboBox<>(new String[]{"1°A Matutino","1°B Matutino","2°A Matutino","2°B Vespertino","3°A Matutino","3°B Nocturno"});
        cmbGrupo.setBounds(0, 53, 220, 30); pForm.add(cmbGrupo);

        addL(pForm, "Día:", 100);
        cmbDia = new JComboBox<>(new String[]{"Lunes","Martes","Miércoles","Jueves","Viernes"});
        cmbDia.setBounds(0, 123, 220, 30); pForm.add(cmbDia);

        addL(pForm, "Hora:", 170);
        cmbHora = new JComboBox<>(new String[]{"07:00 - 08:00","08:00 - 09:00","09:00 - 10:00","10:00 - 11:00",
            "11:00 - 12:00","12:00 - 13:00","13:00 - 14:00","14:00 - 15:00","15:00 - 16:00"});
        cmbHora.setBounds(0, 193, 220, 30); pForm.add(cmbHora);

        addL(pForm, "Materia:", 240);
        cmbMateria = new JComboBox<>(new String[]{"MAT101 - Matemáticas","ESP101 - Español","ING101 - Inglés","BIO101 - Biología","HIS101 - Historia","INF101 - Informática"});
        cmbMateria.setBounds(0, 263, 220, 30); pForm.add(cmbMateria);

        addL(pForm, "Profesor:", 310);
        cmbProfesor = new JComboBox<>(new String[]{"P001 - Roberto Hernández","P002 - Laura Sánchez","P003 - Miguel Vargas","P004 - Elena Morales","P005 - Jorge Fuentes"});
        cmbProfesor.setBounds(0, 333, 220, 30); pForm.add(cmbProfesor);

        addL(pForm, "Aula:", 380);
        cmbAula = new JComboBox<>(new String[]{"Aula 101","Aula 102","Aula 103","Aula 201","Aula 202","Lab. Cómputo","Lab. Ciencias"});
        cmbAula.setBounds(0, 403, 220, 30); pForm.add(cmbAula);

        btnAgregar  = addBtn(pForm, "➕ Agregar",  new Color(39,174,96),   450);
        btnEliminar = addBtn(pForm, "🗑 Eliminar", new Color(231,76,60),   495);
        btnLimpiar  = addBtn(pForm, "🔄 Limpiar",  new Color(149,165,166), 540);

        // Panel derecho: tabla de horario semanal
        JPanel pDerecho = new JPanel(new BorderLayout(5, 10));
        pDerecho.setBackground(COLOR_FONDO);

        // Tabla de asignaciones
        String[] cols = {"Grupo","Día","Hora","Materia","Profesor","Aula"};
        modeloAsig = new DefaultTableModel(cols, 0) { @Override public boolean isCellEditable(int r, int c){return false;} };
        tablaAsig = new JTable(modeloAsig);
        tablaAsig.setFont(new Font("Arial", Font.PLAIN, 12)); tablaAsig.setRowHeight(26);
        tablaAsig.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tablaAsig.getTableHeader().setBackground(COLOR_PRIMARIO); tablaAsig.getTableHeader().setForeground(Color.WHITE);
        tablaAsig.setSelectionBackground(new Color(210, 220, 235));

        JScrollPane scrollAsig = new JScrollPane(tablaAsig);
        scrollAsig.setBorder(BorderFactory.createLineBorder(new Color(189,195,199)));
        scrollAsig.setPreferredSize(new Dimension(700, 300));

        // Panel grid visual semanal
        JPanel pGrid = new JPanel(new BorderLayout());
        pGrid.setBackground(COLOR_BLANCO);
        pGrid.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189,195,199)),
            BorderFactory.createEmptyBorder(10,10,10,10)
        ));
        JLabel lblGrid = new JLabel("  Vista Semanal - Horario");
        lblGrid.setFont(new Font("Arial", Font.BOLD, 13));
        lblGrid.setForeground(COLOR_PRIMARIO);

        String[] dias = {"Hora","Lunes","Martes","Miércoles","Jueves","Viernes"};
        String[] horas = {"07:00","08:00","09:00","10:00","11:00","12:00","13:00","14:00"};
        modeloHorario = new DefaultTableModel(dias, 0);
        for (String h : horas) modeloHorario.addRow(new Object[]{h,"","","","",""});
        tablaHorario = new JTable(modeloHorario);
        tablaHorario.setFont(new Font("Arial", Font.PLAIN, 11)); tablaHorario.setRowHeight(28);
        tablaHorario.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tablaHorario.getTableHeader().setBackground(COLOR_ACENTO); tablaHorario.getTableHeader().setForeground(Color.WHITE);
        tablaHorario.getColumn("Hora").setPreferredWidth(60);
        JScrollPane scrollGrid = new JScrollPane(tablaHorario);

        pGrid.add(lblGrid, BorderLayout.NORTH);
        pGrid.add(scrollGrid, BorderLayout.CENTER);

        pDerecho.add(scrollAsig, BorderLayout.NORTH);
        pDerecho.add(pGrid, BorderLayout.CENTER);

        // Eventos
        btnAgregar.addActionListener(e -> agregar());
        btnEliminar.addActionListener(e -> eliminar());
        btnLimpiar.addActionListener(e -> { cmbGrupo.setSelectedIndex(0); cmbDia.setSelectedIndex(0); cmbHora.setSelectedIndex(0); cmbMateria.setSelectedIndex(0); cmbProfesor.setSelectedIndex(0); cmbAula.setSelectedIndex(0); });
        tablaAsig.getSelectionModel().addListSelectionListener(e -> cargarFila());

        add(pTitulo, BorderLayout.NORTH);
        add(pForm, BorderLayout.WEST);
        add(pDerecho, BorderLayout.CENTER);
    }

    private void addL(JPanel p, String t, int y) {
        JLabel l = new JLabel(t); l.setBounds(0,y,150,20);
        l.setFont(new Font("Arial",Font.BOLD,12)); l.setForeground(COLOR_PRIMARIO); p.add(l);
    }
    private JButton addBtn(JPanel p, String t, Color c, int y) {
        JButton b = new JButton(t); b.setBounds(0,y,220,35);
        b.setBackground(c); b.setForeground(Color.WHITE); b.setFont(new Font("Arial",Font.BOLD,12));
        b.setBorder(BorderFactory.createEmptyBorder()); b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR)); p.add(b); return b;
    }

    private void agregar() {
        modeloAsig.addRow(new Object[]{cmbGrupo.getSelectedItem(),cmbDia.getSelectedItem(),cmbHora.getSelectedItem(),
            cmbMateria.getSelectedItem(),cmbProfesor.getSelectedItem(),cmbAula.getSelectedItem()});
        JOptionPane.showMessageDialog(this,"✔ Horario agregado.","Éxito",JOptionPane.INFORMATION_MESSAGE);
    }
    private void eliminar() {
        int f=tablaAsig.getSelectedRow();
        if(f==-1){JOptionPane.showMessageDialog(this,"Selecciona una fila.","Aviso",JOptionPane.WARNING_MESSAGE);return;}
        if(JOptionPane.showConfirmDialog(this,"¿Eliminar este horario?","Confirmar",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION) modeloAsig.removeRow(f);
    }
    private void cargarFila() {
        int f=tablaAsig.getSelectedRow(); if(f==-1) return;
        cmbGrupo.setSelectedItem(modeloAsig.getValueAt(f,0)); cmbDia.setSelectedItem(modeloAsig.getValueAt(f,1));
        cmbHora.setSelectedItem(modeloAsig.getValueAt(f,2)); cmbMateria.setSelectedItem(modeloAsig.getValueAt(f,3));
        cmbProfesor.setSelectedItem(modeloAsig.getValueAt(f,4)); cmbAula.setSelectedItem(modeloAsig.getValueAt(f,5));
    }
    private void cargarDatos() {
        modeloAsig.addRow(new Object[]{"1°A Matutino","Lunes","07:00 - 08:00","MAT101 - Matemáticas","P001 - Roberto Hernández","Aula 101"});
        modeloAsig.addRow(new Object[]{"1°A Matutino","Lunes","08:00 - 09:00","ESP101 - Español","P003 - Miguel Vargas","Aula 102"});
        modeloAsig.addRow(new Object[]{"2°B Vespertino","Martes","14:00 - 15:00","ING101 - Inglés","P004 - Elena Morales","Aula 201"});
        modeloAsig.addRow(new Object[]{"3°A Matutino","Miércoles","09:00 - 10:00","BIO101 - Biología","P002 - Laura Sánchez","Lab. Ciencias"});
        modeloAsig.addRow(new Object[]{"2°A Matutino","Jueves","10:00 - 11:00","INF101 - Informática","P005 - Jorge Fuentes","Lab. Cómputo"});
    }
}
