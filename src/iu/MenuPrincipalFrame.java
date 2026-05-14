package iu;

import gestores.GestorDuenos;
import gestores.GestorConsultas;
import modelos.Veterinario;
import javax.swing.*;
import java.awt.*;

public class MenuPrincipalFrame extends javax.swing.JFrame {

    private GestorDuenos gestorDuenos;
    private GestorConsultas gestorConsultas;
    private Veterinario veterinario;

    public MenuPrincipalFrame(Veterinario veterinario) {
        this.veterinario = veterinario;
        this.gestorDuenos = new GestorDuenos();
        this.gestorConsultas = new GestorConsultas();

        setTitle("Clínica Veterinaria - Dr. " + veterinario.getNombre());
        setSize(820, 580);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponentes();
    }

    private void initComponentes() {
        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab("👥 Dueños",
                new DuenosPanel(gestorDuenos));
        tabs.addTab("🐾 Mascotas",
                new MascotasPanel(gestorDuenos));
        tabs.addTab("📋 Consultas",
                new ConsultasPanel(gestorConsultas, gestorDuenos, veterinario));

        JPanel statusBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusBar.setBorder(BorderFactory.createEtchedBorder());
        statusBar.add(new JLabel(
                "  Sesión activa: Dr. " + veterinario.getNombre()
                + "  |  " + veterinario.getEspecialidad()));

        add(tabs, BorderLayout.CENTER);
        add(statusBar, BorderLayout.SOUTH);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
