package iu;

import gestores.GestorDuenos;
import modelos.*;
import excepciones.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MascotasPanel extends javax.swing.JPanel {

    private GestorDuenos gestorDuenos;
    private java.util.ArrayList<Mascota> listaMascotas = new java.util.ArrayList<>();
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private JTextField txtNombre, txtEdad, txtPeso, txtRazaEspecie, txtIdDueno;
    private JComboBox<String> cbTipo;
    private int idSeleccionado = -1;
    private JLabel lblIdSelec;

    public MascotasPanel(GestorDuenos gestorDuenos) {
        this.gestorDuenos = gestorDuenos;
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        initComponentes();
    }

    private void initComponentes() {
        String[] cols = {"ID", "Nombre", "Tipo", "Edad", "Peso", "Raza/Especie", "Dueño"};
        modeloTabla = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getSelectionModel().addListSelectionListener(e -> cargarSeleccion());

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Datos de la mascota"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 6, 4, 6);
        g.fill = GridBagConstraints.HORIZONTAL;

        txtNombre = new JTextField(14);
        txtEdad = new JTextField(14);
        txtPeso = new JTextField(14);
        txtRazaEspecie = new JTextField(14);
        txtIdDueno = new JTextField(14);
        cbTipo = new JComboBox<>(new String[]{"Común", "Exótica"});
        lblIdSelec = new JLabel("(ninguno)");

        int f = 0;
        agregarCampo(form, g, "Nombre:", txtNombre, f++);
        agregarCampo(form, g, "Edad (años):", txtEdad, f++);
        agregarCampo(form, g, "Peso (kg):", txtPeso, f++);
        agregarCampo(form, g, "Raza/Especie:", txtRazaEspecie, f++);
        agregarCampo(form, g, "ID Dueño:", txtIdDueno, f++);

        g.gridx = 0;
        g.gridy = f;
        form.add(new JLabel("Tipo:"), g);
        g.gridx = 1;
        form.add(cbTipo, g);
        f++;

        g.gridx = 0;
        g.gridy = f;
        form.add(new JLabel("ID selec.:"), g);
        g.gridx = 1;
        form.add(lblIdSelec, g);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        JButton btnAgregar = new JButton("Agregar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");
        botones.add(btnAgregar);
        botones.add(btnEliminar);
        botones.add(btnLimpiar);

        JPanel sur = new JPanel(new BorderLayout());
        sur.add(form, BorderLayout.CENTER);
        sur.add(botones, BorderLayout.SOUTH);

        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(sur, BorderLayout.SOUTH);

        btnAgregar.addActionListener(e -> agregar());
        btnEliminar.addActionListener(e -> eliminar());
        btnLimpiar.addActionListener(e -> limpiar());
    }

    private void agregarCampo(JPanel p, GridBagConstraints g,
            String label, JTextField campo, int fila) {
        g.gridx = 0;
        g.gridy = fila;
        p.add(new JLabel(label), g);
        g.gridx = 1;
        p.add(campo, g);
    }

    private void agregar() {
        try {
            String nombre = txtNombre.getText().trim();
            int edad = Integer.parseInt(txtEdad.getText().trim());
            double peso = Double.parseDouble(txtPeso.getText().trim());
            String razaEsp = txtRazaEspecie.getText().trim();
            int idDueno = Integer.parseInt(txtIdDueno.getText().trim());

            Dueno dueno = gestorDuenos.buscarPorId(idDueno);
            if (dueno == null) {
                JOptionPane.showMessageDialog(this, "No existe dueño con ese ID.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Mascota m;
            if (cbTipo.getSelectedItem().equals("Común")) {
                m = new MascotaComun(listaMascotas.size() + 1, nombre, edad, peso, razaEsp);
            } else {
                m = new MascotaExotica(listaMascotas.size() + 1, nombre, edad, peso, razaEsp);
            }
            listaMascotas.add(m);
            dueno.registrarMascota(m);
            refrescarTabla();
            limpiar();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Edad e ID deben ser números enteros; Peso debe ser decimal.",
                    "Error de formato", JOptionPane.ERROR_MESSAGE);
        } catch (EdadInvalidaException | PesoInvalidoException
                | EspecieNoPermitidaException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Dato inválido", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminar() {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una mascota.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        listaMascotas.removeIf(m -> m.getId() == idSeleccionado);
        refrescarTabla();
        limpiar();
    }

    private void cargarSeleccion() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            return;
        }
        idSeleccionado = (int) modeloTabla.getValueAt(fila, 0);
        lblIdSelec.setText(String.valueOf(idSeleccionado));
    }

    private void refrescarTabla() {
        modeloTabla.setRowCount(0);
        for (Mascota m : listaMascotas) {
            String tipo = (m instanceof MascotaComun) ? "Común" : "Exótica";
            String razaEsp = (m instanceof MascotaComun)
                    ? ((MascotaComun) m).getRaza()
                    : ((MascotaExotica) m).getEspecie();
            String dueno = "—";
            for (Dueno d : gestorDuenos.getLista()) {
                for (Mascota md : d.getMascotas()) {
                    if (md.getId() == m.getId()) {
                        dueno = d.getNombre();
                    }
                }
            }
            modeloTabla.addRow(new Object[]{
                m.getId(), m.getNombre(), tipo,
                m.getEdad(), m.getPeso(), razaEsp, dueno
            });
        }
    }

    private void limpiar() {
        txtNombre.setText("");
        txtEdad.setText("");
        txtPeso.setText("");
        txtRazaEspecie.setText("");
        txtIdDueno.setText("");
        idSeleccionado = -1;
        lblIdSelec.setText("(ninguno)");
        tabla.clearSelection();
    }

    public java.util.ArrayList<Mascota> getListaMascotas() {
        return listaMascotas;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
