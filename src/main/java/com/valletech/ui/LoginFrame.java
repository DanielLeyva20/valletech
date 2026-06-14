package com.valletech.ui;

import com.valletech.dao.ProductoDAO;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private final JTextField     txtUsuario;
    private final JPasswordField txtPassword;
    private final JLabel         lblMensaje;

    public LoginFrame() {
        setTitle("ValleTech – Login");
        setSize(380, 280);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // ── Panel principal ───────────────────────────────────────────────────
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(6, 5, 6, 5);

        // Título
        JLabel lblTitulo = new JLabel("ValleTech", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setForeground(new Color(41, 128, 185));
        g.gridx = 0; g.gridy = 0; g.gridwidth = 2;
        panel.add(lblTitulo, g);

        JLabel lblSub = new JLabel("Sistema de Gestión de Productos", SwingConstants.CENTER);
        lblSub.setFont(new Font("Arial", Font.PLAIN, 11));
        lblSub.setForeground(Color.GRAY);
        g.gridy = 1;
        panel.add(lblSub, g);

        // Separador
        g.gridy = 2;
        panel.add(new JSeparator(), g);

        // Usuario
        g.gridwidth = 1;
        g.gridx = 0; g.gridy = 3;
        panel.add(new JLabel("Usuario:"), g);
        txtUsuario = new JTextField(16);
        g.gridx = 1;
        panel.add(txtUsuario, g);

        // Contraseña
        g.gridx = 0; g.gridy = 4;
        panel.add(new JLabel("Contraseña:"), g);
        txtPassword = new JPasswordField(16);
        g.gridx = 1;
        panel.add(txtPassword, g);

        // Botón
        JButton btnIngresar = new JButton("Ingresar");
        btnIngresar.setBackground(new Color(41, 128, 185));
        btnIngresar.setForeground(Color.WHITE);
        btnIngresar.setFont(new Font("Arial", Font.BOLD, 13));
        btnIngresar.setFocusPainted(false);
        g.gridx = 0; g.gridy = 5; g.gridwidth = 2;
        panel.add(btnIngresar, g);

        // Mensaje resultado
        lblMensaje = new JLabel("", SwingConstants.CENTER);
        lblMensaje.setFont(new Font("Arial", Font.BOLD, 11));
        g.gridy = 6;
        panel.add(lblMensaje, g);

        add(panel);

        // ── Eventos ───────────────────────────────────────────────────────────
        btnIngresar.addActionListener(e -> login());
        txtPassword.addActionListener(e -> login());
    }

    private void login() {
        String usuario  = txtUsuario.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        if (usuario.isEmpty() || password.isEmpty()) {
            mostrarMensaje("Complete todos los campos", Color.ORANGE.darker());
            return;
        }

        ProductoDAO dao = new ProductoDAO();
        if (dao.validarUsuario(usuario, password)) {
            mostrarMensaje("✔ Acceso correcto", new Color(39, 174, 96));
            // Abre el Dashboard después de 700 ms
            Timer t = new Timer(700, e -> {
                dispose();
                new DashboardFrame().setVisible(true);
            });
            t.setRepeats(false);
            t.start();
        } else {
            mostrarMensaje("✖ Usuario o contraseña incorrectos", Color.RED);
            txtPassword.setText("");
            txtPassword.requestFocus();
        }
    }

    private void mostrarMensaje(String texto, Color color) {
        lblMensaje.setText(texto);
        lblMensaje.setForeground(color);
    }
}
