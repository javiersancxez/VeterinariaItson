package iu;

import gestores.GestorDuenos;
import modelos.Dueno;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class DuenosPanel extends javax.swing.JPanel {

    private GestorDuenos gestor;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private JTextField txtNombre, txtTelefono, txtDireccion, txtBuscar;
    private JLabel lblIdSeleccionado;
    private int idSeleccionado = -1;

    public DuenosPanel(GestorDuenos gestor) {
        this.gestor = gestor;
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        initComponentes();
    }

    private void initComponentes() {
        // Tabla
        String[] columnas = {"ID", "Nombre", "Teléfono", "Dirección", "Mascotas"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getSelectionModel().addListSelectionListener(e -> cargarSeleccion());

        JScrollPane scroll = new JScrollPane(tabla);

        // Formulario
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Datos del dueño"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 6, 4, 6);
        g.fill = GridBagConstraints.HORIZONTAL;

        txtNombre = new JTextField(16);
        txtTelefono = new JTextField(16);
        txtDireccion = new JTextField(16);
        lblIdSeleccionado = new JLabel("(ninguno)");

        agregarCampo(form, g, "Nombre:", txtNombre, 0);
        agregarCampo(form, g, "Teléfono:", txtTelefono, 1);
        agregarCampo(form, g, "Dirección:", txtDireccion, 2);

        g.gridx = 0;
        g.gridy = 3;
        form.add(new JLabel("ID selec.:"), g);
        g.gridx = 1;
        form.add(lblIdSeleccionado, g);

        // Botones CRUD
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        JButton btnAgregar = new JButton("Agregar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");

        botones.add(btnAgregar);
        botones.add(btnActualizar);
        botones.add(btnEliminar);
        botones.add(btnLimpiar);

        // Búsqueda
        JPanel busqueda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtBuscar = new JTextField(14);
        JButton btnBuscar = new JButton("Buscar");
        JButton btnMostrarTodos = new JButton("Mostrar todos");
        busqueda.add(new JLabel("Buscar por nombre:"));
        busqueda.add(txtBuscar);
        busqueda.add(btnBuscar);
        busqueda.add(btnMostrarTodos);

        JPanel sur = new JPanel(new BorderLayout());
        sur.add(form, BorderLayout.CENTER);
        sur.add(botones, BorderLayout.SOUTH);

        add(busqueda, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(sur, BorderLayout.SOUTH);

        // Eventos
        btnAgregar.addActionListener(e -> agregar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        btnBuscar.addActionListener(e -> buscar());
        btnMostrarTodos.addActionListener(e -> refrescarTabla(gestor.getLista()));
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
        String nombre = txtNombre.getText().trim();
        String tel = txtTelefono.getText().trim();
        String dir = txtDireccion.getText().trim();

        if (nombre.isEmpty() || tel.isEmpty() || dir.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Completa todos los campos.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        gestor.agregar(nombre, tel, dir);
        refrescarTabla(gestor.getLista());
        limpiarFormulario();
    }

    private void actualizar() {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un dueño de la tabla.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        gestor.actualizar(idSeleccionado,
                txtNombre.getText().trim(),
                txtTelefono.getText().trim(),
                txtDireccion.getText().trim());
        refrescarTabla(gestor.getLista());
        limpiarFormulario();
    }

    private void eliminar() {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un dueño de la tabla.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int conf = JOptionPane.showConfirmDialog(this,
                "¿Eliminar al dueño con ID " + idSeleccionado + "?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (conf == JOptionPane.YES_OPTION) {
            gestor.eliminar(idSeleccionado);
            refrescarTabla(gestor.getLista());
            limpiarFormulario();
        }
    }

    private void buscar() {
        String texto = txtBuscar.getText().trim();
        if (texto.isEmpty()) {
            refrescarTabla(gestor.getLista());
            return;
        }
        refrescarTabla(gestor.buscarPorNombre(texto));
    }

    private void cargarSeleccion() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            return;
        }
        idSeleccionado = (int) modeloTabla.getValueAt(fila, 0);
        lblIdSeleccionado.setText(String.valueOf(idSeleccionado));
        txtNombre.setText((String) modeloTabla.getValueAt(fila, 1));
        txtTelefono.setText((String) modeloTabla.getValueAt(fila, 2));
        txtDireccion.setText((String) modeloTabla.getValueAt(fila, 3));
    }

    private void refrescarTabla(java.util.List<Dueno> lista) {
        modeloTabla.setRowCount(0);
        for (Dueno d : lista) {
            modeloTabla.addRow(new Object[]{
                d.getId(), d.getNombre(), d.getTelefono(),
                d.getDireccion(), d.getMascotas().size()
            });
        }
    }

    private void limpiarFormulario() {
        txtNombre.setText("");
        txtTelefono.setText("");
        txtDireccion.setText("");
        idSeleccionado = -1;
        lblIdSeleccionado.setText("(ninguno)");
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
