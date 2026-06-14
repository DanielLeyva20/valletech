package com.valletech.ui;

import com.valletech.dao.ProductoDAO;
import com.valletech.model.Producto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class ProductosFrame extends JFrame {

    private final JTextField txtId        = new JTextField(6);
    private final JTextField txtNombre    = new JTextField(20);
    private final JTextField txtCategoria = new JTextField(15);
    private final JTextField txtPrecio    = new JTextField(10);
    private final JTextField txtStock     = new JTextField(8);
    private final JTextField txtBuscar    = new JTextField(20);

    private final DefaultTableModel modelo;
    private final JTable            tabla;
    private final ProductoDAO       dao = new ProductoDAO();

    public ProductosFrame() {
        setTitle("Gestión de Productos – ValleTech");
        setSize(820, 580);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // ── Modelo de tabla ───────────────────────────────────────────────────
        String[] cols = {"ID", "Nombre", "Categoría", "Precio (S/.)", "Stock"};
        modelo = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modelo);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setRowHeight(22);
        tabla.getTableHeader().setReorderingAllowed(false);
        tabla.getTableHeader().setBackground(new Color(41, 128, 185));
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

        // Anchos de columna
        tabla.getColumnModel().getColumn(0).setPreferredWidth(40);
        tabla.getColumnModel().getColumn(1).setPreferredWidth(200);
        tabla.getColumnModel().getColumn(2).setPreferredWidth(130);
        tabla.getColumnModel().getColumn(3).setPreferredWidth(100);
        tabla.getColumnModel().getColumn(4).setPreferredWidth(70);

        // ── Layout general ────────────────────────────────────────────────────
        JPanel main = new JPanel(new BorderLayout(5, 8));
        main.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        main.add(panelFormulario(),  BorderLayout.NORTH);
        main.add(panelAcciones(),    BorderLayout.CENTER);
        main.add(new JScrollPane(tabla), BorderLayout.SOUTH);

        // Darle más espacio a la tabla
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setPreferredSize(new Dimension(800, 300));
        main.add(scroll, BorderLayout.CENTER);

        add(main);

        // ── Clic en fila ──────────────────────────────────────────────────────
        tabla.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                int fila = tabla.getSelectedRow();
                if (fila < 0) return;
                txtId.setText(modelo.getValueAt(fila, 0).toString());
                txtNombre.setText(modelo.getValueAt(fila, 1).toString());
                txtCategoria.setText(modelo.getValueAt(fila, 2).toString());
                txtPrecio.setText(modelo.getValueAt(fila, 3).toString());
                txtStock.setText(modelo.getValueAt(fila, 4).toString());
            }
        });

        cargarTabla();
    }

    // ── Panel formulario ──────────────────────────────────────────────────────

    private JPanel panelFormulario() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBorder(BorderFactory.createTitledBorder("Datos del Producto"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 6, 4, 6);
        g.fill   = GridBagConstraints.HORIZONTAL;

        txtId.setEditable(false);
        txtId.setBackground(new Color(220, 220, 220));

        // Fila 0
        agregar(p, g, "ID:",         txtId,        0, 0, 0.1);
        agregar(p, g, "Nombre:",     txtNombre,    2, 0, 0.6);

        // Fila 1
        agregar(p, g, "Categoría:",  txtCategoria, 0, 1, 0.4);
        agregar(p, g, "Precio S/.:", txtPrecio,    2, 1, 0.3);
        agregar(p, g, "Stock:",      txtStock,     4, 1, 0.2);

        return p;
    }

    private void agregar(JPanel p, GridBagConstraints g,
                         String label, JTextField campo,
                         int col, int fila, double peso) {
        g.gridx = col; g.gridy = fila; g.weightx = 0;
        p.add(new JLabel(label), g);
        g.gridx = col + 1; g.weightx = peso;
        p.add(campo, g);
    }

    // ── Panel acciones (botones + búsqueda) ───────────────────────────────────

    private JPanel panelAcciones() {
        JPanel wrapper = new JPanel(new BorderLayout(0, 4));

        // Botones CRUD
        JPanel crud = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        JButton btnNuevo    = btn("Nuevo",    new Color(52, 73, 94));
        JButton btnGuardar  = btn("Guardar",  new Color(39, 174, 96));
        JButton btnModif    = btn("Modificar",new Color(230, 126, 34));
        JButton btnEliminar = btn("Eliminar", new Color(192, 57, 43));
        JButton btnLimpiar  = btn("Limpiar",  new Color(127, 140, 141));
        crud.add(btnNuevo); crud.add(btnGuardar);
        crud.add(btnModif); crud.add(btnEliminar); crud.add(btnLimpiar);

        // Búsqueda
        JPanel buscar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        buscar.add(new JLabel("🔍 Buscar por nombre:"));
        buscar.add(txtBuscar);
        JButton btnBuscar = btn("Buscar",       new Color(41, 128, 185));
        JButton btnTodos  = btn("Mostrar todos", new Color(100, 100, 100));
        buscar.add(btnBuscar);
        buscar.add(btnTodos);

        wrapper.add(crud,   BorderLayout.NORTH);
        wrapper.add(buscar, BorderLayout.SOUTH);

        // ── Eventos ───────────────────────────────────────────────────────────
        btnNuevo.addActionListener(e -> limpiar());

        btnGuardar.addActionListener(e -> {
            if (!validar()) return;
            Producto p = obtenerDesdeForm();
            if (dao.insertar(p)) {
                info("Producto registrado correctamente.");
                cargarTabla(); limpiar();
            } else error("No se pudo registrar el producto.");
        });

        btnModif.addActionListener(e -> {
            if (txtId.getText().isBlank()) { info("Selecciona un producto de la tabla."); return; }
            if (!validar()) return;
            Producto p = obtenerDesdeForm();
            p.setId(Integer.parseInt(txtId.getText()));
            if (dao.actualizar(p)) {
                info("Producto actualizado correctamente.");
                cargarTabla(); limpiar();
            } else error("No se pudo actualizar el producto.");
        });

        btnEliminar.addActionListener(e -> {
            if (txtId.getText().isBlank()) { info("Selecciona un producto de la tabla."); return; }
            int ok = JOptionPane.showConfirmDialog(this,
                "¿Eliminar el producto seleccionado?", "Confirmar",
                JOptionPane.YES_NO_OPTION);
            if (ok == JOptionPane.YES_OPTION) {
                if (dao.eliminar(Integer.parseInt(txtId.getText()))) {
                    info("Producto eliminado.");
                    cargarTabla(); limpiar();
                } else error("No se pudo eliminar el producto.");
            }
        });

        btnLimpiar.addActionListener(e -> limpiar());

        btnBuscar.addActionListener(e -> {
            String q = txtBuscar.getText().trim();
            if (q.isEmpty()) { cargarTabla(); return; }
            poblarTabla(dao.buscarPorNombre(q));
        });

        btnTodos.addActionListener(e -> { txtBuscar.setText(""); cargarTabla(); });

        return wrapper;
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private JButton btn(String texto, Color color) {
        JButton b = new JButton(texto);
        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setFont(new Font("Arial", Font.BOLD, 12));
        return b;
    }

    private void cargarTabla() { poblarTabla(dao.listarTodos()); }

    private void poblarTabla(List<Producto> lista) {
        modelo.setRowCount(0);
        for (Producto p : lista) {
            modelo.addRow(new Object[]{
                p.getId(), p.getNombre(), p.getCategoria(),
                String.format("%.2f", p.getPrecio()),
                p.getStock()
            });
        }
    }

    private boolean validar() {
        if (txtNombre.getText().isBlank()) {
            error("El nombre es obligatorio."); txtNombre.requestFocus(); return false;
        }
        if (txtCategoria.getText().isBlank()) {
            error("La categoría es obligatoria."); txtCategoria.requestFocus(); return false;
        }
        try {
            double v = Double.parseDouble(txtPrecio.getText().trim());
            if (v < 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            error("Precio inválido (ej. 25.50)."); txtPrecio.requestFocus(); return false;
        }
        try {
            int v = Integer.parseInt(txtStock.getText().trim());
            if (v < 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            error("Stock inválido (número entero ≥ 0)."); txtStock.requestFocus(); return false;
        }
        return true;
    }

    private Producto obtenerDesdeForm() {
        Producto p = new Producto();
        p.setNombre(txtNombre.getText().trim());
        p.setCategoria(txtCategoria.getText().trim());
        p.setPrecio(Double.parseDouble(txtPrecio.getText().trim()));
        p.setStock(Integer.parseInt(txtStock.getText().trim()));
        return p;
    }

    private void limpiar() {
        txtId.setText(""); txtNombre.setText("");
        txtCategoria.setText(""); txtPrecio.setText(""); txtStock.setText("");
        tabla.clearSelection();
        txtNombre.requestFocus();
    }

    private void info(String msg)  { JOptionPane.showMessageDialog(this, msg); }
    private void error(String msg) { JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE); }
}
