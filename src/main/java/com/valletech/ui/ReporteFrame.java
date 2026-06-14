package com.valletech.ui;

import com.valletech.util.ConexionDB;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.swing.JRViewer;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;

public class ReporteFrame extends JFrame {

    private JasperPrint jasperPrint;

    public ReporteFrame(JFrame parent) {
        setTitle("Reporte de Productos – ValleTech");
        setSize(920, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(0, 5));

        // ── Barra superior ────────────────────────────────────────────────────
        JPanel top = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 6));
        top.setBackground(new Color(44, 62, 80));

        JLabel lblTitulo = new JLabel("Reporte de Productos");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 14));
        top.add(lblTitulo);
        top.add(Box.createHorizontalStrut(30));

        JButton btnPDF = new JButton("⬇  Exportar PDF");
        btnPDF.setBackground(new Color(192, 57, 43));
        btnPDF.setForeground(Color.WHITE);
        btnPDF.setFocusPainted(false);
        btnPDF.setBorderPainted(false);
        btnPDF.setFont(new Font("Arial", Font.BOLD, 12));
        btnPDF.addActionListener(e -> exportarPDF());
        top.add(btnPDF);

        add(top, BorderLayout.NORTH);

        // ── Generar y mostrar reporte ─────────────────────────────────────────
        generarReporte();
    }

    private void generarReporte() {
        try {
            InputStream stream = getClass().getResourceAsStream("/reportes/productos.jrxml");
            if (stream == null) {
                JOptionPane.showMessageDialog(this,
                    "No se encontró el archivo:\n/reportes/productos.jrxml",
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Compilar plantilla en memoria
            JasperReport jasperReport = JasperCompileManager.compileReport(stream);

            // Rellenar con datos de MySQL
            Connection conn = ConexionDB.getConexion();
            Map<String, Object> params = new HashMap<>();

            jasperPrint = JasperFillManager.fillReport(jasperReport, params, conn);

            // Mostrar con JRViewer
            JRViewer viewer = new JRViewer(jasperPrint);
            add(viewer, BorderLayout.CENTER);
            validate();

        } catch (JRException ex) {
            JOptionPane.showMessageDialog(this,
                "Error al generar el reporte:\n" + ex.getMessage(),
                "Error JasperReports", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void exportarPDF() {
        if (jasperPrint == null) {
            JOptionPane.showMessageDialog(this, "El reporte aún no está listo.");
            return;
        }

        JFileChooser fc = new JFileChooser();
        fc.setSelectedFile(new File("reporte_productos.pdf"));
        fc.setDialogTitle("Guardar reporte como PDF");

        if (fc.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;

        File archivo = fc.getSelectedFile();
        if (!archivo.getName().toLowerCase().endsWith(".pdf")) {
            archivo = new File(archivo.getAbsolutePath() + ".pdf");
        }

        try {
            JRPdfExporter exporter = new JRPdfExporter();
            exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(archivo));
            exporter.exportReport();

            JOptionPane.showMessageDialog(this,
                "PDF exportado exitosamente:\n" + archivo.getAbsolutePath());

        } catch (JRException ex) {
            JOptionPane.showMessageDialog(this,
                "Error al exportar PDF:\n" + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
}
