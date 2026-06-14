package com.valletech.ui;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {
        setTitle("ValleTech – Dashboard");
        setSize(420, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 30, 50));
        panel.setBackground(new Color(245, 246, 250));

        // ── Cabecera ──────────────────────────────────────────────────────────
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel lblTitulo = new JLabel("ValleTech", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitulo.setForeground(new Color(41, 128, 185));

        JLabel lblSub = new JLabel("Panel Principal", SwingConstants.CENTER);
        lblSub.setFont(new Font("Arial", Font.PLAIN, 12));
        lblSub.setForeground(Color.GRAY);

        header.add(lblTitulo, BorderLayout.CENTER);
        header.add(lblSub,    BorderLayout.SOUTH);
        panel.add(header, BorderLayout.NORTH);

        // ── Botones ───────────────────────────────────────────────────────────
        JPanel btnPanel = new JPanel(new GridLayout(3, 1, 0, 15));
        btnPanel.setOpaque(false);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        JButton btnProductos = crearBoton("📦   Gestión de Productos", new Color(41, 128, 185));
        JButton btnReportes  = crearBoton("📊   Reportes",              new Color(39, 174, 96));
        JButton btnSalir     = crearBoton("🚪   Cerrar Sesión",          new Color(192, 57, 43));

        btnPanel.add(btnProductos);
        btnPanel.add(btnReportes);
        btnPanel.add(btnSalir);
        panel.add(btnPanel, BorderLayout.CENTER);

        add(panel);

        // ── Eventos ───────────────────────────────────────────────────────────
        btnProductos.addActionListener(e -> new ProductosFrame().setVisible(true));

        btnReportes.addActionListener(e -> new ReporteFrame(this).setVisible(true));

        btnSalir.addActionListener(e -> {
            int ok = JOptionPane.showConfirmDialog(this,
                "¿Desea cerrar sesión?", "Confirmar salida",
                JOptionPane.YES_NO_OPTION);
            if (ok == JOptionPane.YES_OPTION) {
                dispose();
                new LoginFrame().setVisible(true);
            }
        });
    }

    private JButton crearBoton(String texto, Color fondo) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setBackground(fondo);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(280, 50));
        return btn;
    }
}
