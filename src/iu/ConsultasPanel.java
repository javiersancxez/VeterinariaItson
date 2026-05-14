package iu;

import gestores.GestorConsultas;
import gestores.GestorDuenos;
import modelos.*;
import excepciones.CostoInvalidoException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ConsultasPanel extends javax.swing.JPanel {

    private GestorConsultas gestorConsultas;
    private GestorDuenos gestorDuenos;
    private Veterinario veterinario;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private JTextField txtFecha, txtMotivo, txtDiagnostico, txtCosto, txtIdMascota, txtBuscar;
    private JLabel lblIdSelec;
    private int idSeleccionado = -1;
    private java.util.ArrayList<Mascota> todasMascotas = new java.util.ArrayList<>();

    public ConsultasPanel(GestorConsultas gestorConsultas,
            GestorDuenos gestorDuenos,
            Veterinario veterinario) {
        this.gestorConsultas = gestorConsultas;
        this.gestorDuenos = gestorDuenos;
        this.veterinario = veterinario;
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        initComponentes();
    }

    private void initComponentes() {
        String[] cols = {"ID", "Fecha", "Mascota", "Veterinario", "Motivo", "Diagnóstico", "Costo"};
        modeloTabla = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getSelectionModel().addListSelectionListener(e -> cargarSeleccion());

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Datos de la consulta"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 6, 4, 6);
        g.fill = GridBagConstraints.HORIZONTAL;

        txtFecha = new JTextField(14);
        txtMotivo = new JTextField(14);
        txtDiagnostico = new JTextField(14);
        txtCosto = new JTextField(14);
        txtIdMascota = new JTextField(14);
        lblIdSelec = new JLabel("(ninguno)");

        int f = 0;
        agregarCampo(form, g, "Fecha (AAAA-MM-DD):", txtFecha, f++);
        agregarCampo(form, g, "Motivo:", txtMotivo, f++);
        agregarCampo(form, g, "Diagnóstico:", txtDiagnostico, f++);
        agregarCampo(form, g, "Costo ($):", txtCosto, f++);
        agregarCampo(form, g, "ID Mascota:", txtIdMascota, f++);

        g.gridx = 0;
        g.gridy = f;
        form.add(new JLabel("ID selec.:"), g);
        g.gridx = 1;
        form.add(lblIdSelec, g);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        JButton btnAgregar = new JButton("Agregar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnOrdenar = new JButton("Ordenar por fecha");
        JButton btnLimpiar = new JButton("Limpiar");
        botones.add(btnAgregar);
        botones.add(btnActualizar);
        botones.add(btnEliminar);
        botones.add(btnOrdenar);
        botones.add(btnLimpiar);

        JPanel busqueda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtBuscar = new JTextField(14);
        JButton btnBuscar = new JButton("Buscar mascota");
        JButton btnTodos = new JButton("Mostrar todos");
        busqueda.add(new JLabel("Buscar por mascota:"));
        busqueda.add(txtBuscar);
        busqueda.add(btnBuscar);
        busqueda.add(btnTodos);

        JPanel sur = new JPanel(new BorderLayout());
        sur.add(form, BorderLayout.CENTER);
        sur.add(botones, BorderLayout.SOUTH);

        add(busqueda, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(sur, BorderLayout.SOUTH);

        btnAgregar.addActionListener(e -> agregar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnOrdenar.addActionListener(e -> {
            gestorConsultas.ordenarPorFecha();
            refrescarTabla();
        });
        btnLimpiar.addActionListener(e -> limpiar());
        btnBuscar.addActionListener(e -> refrescarTabla(
                gestorConsultas.buscarPorMascota(txtBuscar.getText().trim())));
        btnTodos.addActionListener(e -> refrescarTabla());
    }

    private void agregarCampo(JPanel p, GridBagConstraints g,
            String label, JTextField campo, int fila) {
        g.gridx = 0;
        g.gridy = fila;
        p.add(new JLabel(label), g);
        g.gridx = 1;
        p.add(campo, g);
    }

    private Mascota buscarMascotaEnDuenos(int idMascota) {
        for (Dueno d : gestorDuenos.getLista()) {
            for (Mascota m : d.getMascotas()) {
                if (m.getId() == idMascota) {
                    return m;
                }
            }
        }
        return null;
    }

    private void agregar() {
        try {
            String fecha = txtFecha.getText().trim();
            String motivo = txtMotivo.getText().trim();
            String diag = txtDiagnostico.getText().trim();
            double costo = Double.parseDouble(txtCosto.getText().trim());
            int idMascota = Integer.parseInt(txtIdMascota.getText().trim());

            Mascota mascota = buscarMascotaEnDuenos(idMascota);
            if (mascota == null) {
                JOptionPane.showMessageDialog(this,
                        "No existe mascota con ID " + idMascota + ".",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            gestorConsultas.agregar(fecha, motivo, diag, costo, mascota, veterinario);
            refrescarTabla();
            limpiar();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Costo debe ser numérico e ID Mascota debe ser entero.",
                    "Error de formato", JOptionPane.ERROR_MESSAGE);
        } catch (CostoInvalidoException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Dato inválido", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizar() {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una consulta.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            gestorConsultas.actualizar(idSeleccionado,
                    txtFecha.getText().trim(),
                    txtMotivo.getText().trim(),
                    txtDiagnostico.getText().trim(),
                    Double.parseDouble(txtCosto.getText().trim()));
            refrescarTabla();
            limpiar();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Costo debe ser numérico.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (CostoInvalidoException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Dato inválido", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminar() {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una consulta.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        gestorConsultas.eliminar(idSeleccionado);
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
        txtFecha.setText((String) modeloTabla.getValueAt(fila, 1));
        txtMotivo.setText((String) modeloTabla.getValueAt(fila, 4));
        txtDiagnostico.setText((String) modeloTabla.getValueAt(fila, 5));
        txtCosto.setText(String.valueOf(modeloTabla.getValueAt(fila, 6)));
    }

    private void refrescarTabla() {
        refrescarTabla(gestorConsultas.getLista());
    }

    private void refrescarTabla(java.util.List<Consulta> lista) {
        modeloTabla.setRowCount(0);
        for (Consulta c : lista) {
            modeloTabla.addRow(new Object[]{
                c.getId(), c.getFecha(),
                c.getMascota().getNombre(),
                c.getVeterinario().getNombre(),
                c.getMotivo(), c.getDiagnostico(), c.getCosto()
            });
        }
    }

    private void limpiar() {
        txtFecha.setText("");
        txtMotivo.setText("");
        txtDiagnostico.setText("");
        txtCosto.setText("");
        txtIdMascota.setText("");
        idSeleccionado = -1;
        lblIdSelec.setText("(ninguno)");
        tabla.clearSelection();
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
