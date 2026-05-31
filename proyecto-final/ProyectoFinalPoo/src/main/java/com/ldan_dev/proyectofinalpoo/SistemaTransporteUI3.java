/*
 * AVIÑA NERI LEONARDO DANIEL
 * Fecha: 30/05/2026  (dd/mm/aaaa)
 * MAJOR: LIDIA
 * Universidad de Guanajuato - Campus Irapuato-Salamanca
 * Email: ld.avinaneri@ugto.mx
 * UDA: Programación Orientada A Objetos 2
 * DESCRIPTION: Interfaz principal que aloja el Dashboard, formularios y tablas para administrar todos los modulos.
 */

package com.ldan_dev.proyectofinalpoo;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

public class SistemaTransporteUI3
extends JFrame {
    private JPanel panelContenido;
    private String rolUsuario;
    private static int contadorViajes = 1;
    private static int contadorCombustible = 1;
    private static int contadorMantenimiento = 1;
    private static int contadorOperadores = 1;

    public SistemaTransporteUI3(String rolUsuario) {
        String[] opciones;
        this.rolUsuario = (rolUsuario != null) ? rolUsuario : "OPERADOR";
        this.setTitle("Sistema de Transporte  [" + this.rolUsuario + "]");
        this.setSize(1400, 850);
        this.setDefaultCloseOperation(3);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());
        JPanel menu = new JPanel(new GridLayout(8, 1, 3, 3));
        menu.setBackground(new Color(35, 35, 35));
        menu.setPreferredSize(new Dimension(220, 0));
        for (String op : opciones = new String[]{"Veh\u00edculos", "Operadores", "Viajes", "Combustible", "Mantenimiento", "Reportes", "Salir"}) {
            // Nivel 1: Filtrado en Menú — Operadores bloqueado para OPERADOR
            if (op.equals("Operadores") && !this.esAdmin()) continue;
            menu.add(this.crearBotonMenu(op));
        }
        this.panelContenido = new JPanel(new BorderLayout());
        this.panelContenido.setBackground(Color.WHITE);
        
        // Mensaje de bienvenida inicial al arrancar el programa
        JLabel bienvenida = new JLabel("Seleccione un m\u00f3dulo", 0);
        bienvenida.setFont(new Font("Segoe UI", 1, 24));
        this.panelContenido.add(bienvenida);
        this.add((Component)menu, "West");
        this.add((Component)this.panelContenido, "Center");
    }

    /** Nivel 2: Evaluación del rol en el renderizador de vistas */
    private boolean esAdmin() {
        return "ADMIN".equalsIgnoreCase(this.rolUsuario)
            || "Administrador".equalsIgnoreCase(this.rolUsuario);
    }

    private JTextField crearCampo() {
        JTextField campo = new JTextField();
        campo.setPreferredSize(new Dimension(100, 25));
        return campo;
    }

    private String generarIdViaje() {
        return String.format("VJ-%04d", contadorViajes++);
    }

    private String generarIdCombustible() {
        return String.format("CB-%04d", contadorCombustible++);
    }

    private String generarIdMantenimiento() {
        return String.format("MT-%04d", contadorMantenimiento++);
    }

    private String generarIdOperador() {
        System.out.println("Generando ID operador...");
        String letras = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        char letra1 = letras.charAt((int)(Math.random() * (double)letras.length()));
        char letra2 = letras.charAt((int)(Math.random() * (double)letras.length()));
        return String.format("%c%c%04d", Character.valueOf(letra1), Character.valueOf(letra2), contadorOperadores++);
    }

    private JButton crearBotonMenu(String texto) {
        final JButton btn = new JButton(texto);
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(60, 60, 60));
        btn.setFont(new Font("Segoe UI", 1, 14));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(12));
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(new Color(90, 90, 90));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(new Color(60, 60, 60));
            }
        });
        btn.addActionListener(e -> this.cargarVista(texto));
        return btn;
    }

    private JButton crearBoton(String texto) {
        JButton btn = new JButton(texto);
        btn.setBackground(new Color(100, 100, 100));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", 1, 12));
        btn.setFocusPainted(false);
        return btn;
    }

    private void cargarVista(String op) {
        if (op.equals("Salir")) {
            if (JOptionPane.showConfirmDialog(this, "\u00bfSalir?") == 0) {
                System.exit(0);
            }
            return;
        }
        this.panelContenido.removeAll();
        
        // Control de navegacion que intercambia los paneles segun la opcion seleccionada
        switch (op) {
            case "Veh\u00edculos": {
                this.mostrarVehiculos();
                break;
            }
            case "Operadores": {
                this.mostrarOperadores();
                break;
            }
            case "Viajes": {
                this.mostrarViajes();
                break;
            }
            case "Combustible": {
                this.mostrarCombustible();
                break;
            }
            case "Mantenimiento": {
                this.mostrarMantenimiento();
                break;
            }
            case "Reportes": {
                this.mostrarReportes();
                break;
            }
            default: {
                this.panelContenido.add(new JLabel("M\u00f3dulo en construcci\u00f3n", 0));
            }
        }
        this.panelContenido.revalidate();
        this.panelContenido.repaint();
    }

    private void mostrarVehiculos() {
        if (this.esAdmin()) {
            JPanel panelPrincipal = new JPanel(new BorderLayout());
            JTabbedPane tabs = new JTabbedPane();
            tabs.addTab("Registro Veh\u00edculos", this.crearPanelRegistroVehiculo());
            tabs.addTab("Consulta Veh\u00edculo", this.crearPanelConsultaVehiculo());
            panelPrincipal.add((Component)tabs, "Center");
            this.panelContenido.add(panelPrincipal);
        } else {
            this.panelContenido.add(this.crearPanelConsultaVehiculo(), BorderLayout.CENTER);
        }
    }

    private JPanel crearPanelRegistroVehiculo() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = 2;
        gbc.anchor = 17;
        gbc.weightx = 1.0;
        int fila = 0;
        JTextField txtId = this.crearCampo();
        txtId.setText(String.format("VH-%04d", (int)(Math.random() * 10000.0)));
        txtId.setEnabled(false);
        txtId.setBackground(Color.LIGHT_GRAY);
        txtId.setEnabled(false);
        JTextField txtPlacas = this.crearCampo();
        JTextField txtMarca = this.crearCampo();
        JComboBox<String> cmbModelo = new JComboBox<String>(new String[]{"2020", "2021", "2022", "2023", "2024", "2025", "2026"});
        JTextField txtVersion = this.crearCampo();
        JTextField txtColor = this.crearCampo();
        JTextField txtKilometraje = this.crearCampo();
        JTextField txtRendimiento = this.crearCampo();
        JComboBox<String> cmbSeguro = new JComboBox<String>(new String[]{"SI", "NO"});
        JSpinner spVencimiento = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor editorVencimiento = new JSpinner.DateEditor(spVencimiento, "dd/MM/yyyy");
        spVencimiento.setEditor(editorVencimiento);
        JSpinner spMantenimiento = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor editorMantenimiento = new JSpinner.DateEditor(spMantenimiento, "dd/MM/yyyy");
        spMantenimiento.setEditor(editorMantenimiento);
        JComboBox<String> cmbEstado = new JComboBox<String>(new String[]{"Activo", "Disponible", "Mantenimiento"});
        JTextField txtRutaFoto = this.crearCampo();
        JButton btnFoto = this.crearBoton("Subir Foto");
        JLabel lblFoto = new JLabel();
        lblFoto.setPreferredSize(new Dimension(180, 140));
        lblFoto.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        btnFoto.addActionListener(e -> {
            JFileChooser file = new JFileChooser();
            int opcion = file.showOpenDialog(this);
            if (opcion == 0) {
                File archivo = file.getSelectedFile();
                txtRutaFoto.setText(archivo.getAbsolutePath());
                ImageIcon icono = new ImageIcon(archivo.getAbsolutePath());
                Image imagen = icono.getImage().getScaledInstance(180, 140, 4);
                lblFoto.setIcon(new ImageIcon(imagen));
            }
        });
        gbc.gridx = 0;
        gbc.gridy = fila++;
        form.add((Component)new JLabel("ID Veh\u00edculo"), gbc);
        gbc.gridx = 1;
        form.add((Component)txtId, gbc);
        gbc.gridx = 0;
        gbc.gridy = fila++;
        form.add((Component)new JLabel("Placas"), gbc);
        gbc.gridx = 1;
        form.add((Component)txtPlacas, gbc);
        gbc.gridx = 0;
        gbc.gridy = fila++;
        form.add((Component)new JLabel("Marca"), gbc);
        gbc.gridx = 1;
        form.add((Component)txtMarca, gbc);
        gbc.gridx = 0;
        gbc.gridy = fila++;
        form.add((Component)new JLabel("Modelo"), gbc);
        gbc.gridx = 1;
        form.add(cmbModelo, gbc);
        gbc.gridx = 0;
        gbc.gridy = fila++;
        form.add((Component)new JLabel("Versi\u00f3n"), gbc);
        gbc.gridx = 1;
        form.add((Component)txtVersion, gbc);
        gbc.gridx = 0;
        gbc.gridy = fila++;
        form.add((Component)new JLabel("Color"), gbc);
        gbc.gridx = 1;
        form.add((Component)txtColor, gbc);
        gbc.gridx = 0;
        gbc.gridy = fila++;
        form.add((Component)new JLabel("Kilometraje"), gbc);
        gbc.gridx = 1;
        form.add((Component)txtKilometraje, gbc);
        gbc.gridx = 0;
        gbc.gridy = fila++;
        form.add((Component)new JLabel("Rendimiento"), gbc);
        gbc.gridx = 1;
        form.add((Component)txtRendimiento, gbc);
        gbc.gridx = 0;
        gbc.gridy = fila++;
        form.add((Component)new JLabel("Seguro"), gbc);
        gbc.gridx = 1;
        form.add(cmbSeguro, gbc);
        gbc.gridx = 0;
        gbc.gridy = fila++;
        form.add((Component)new JLabel("Vencimiento Seguro"), gbc);
        gbc.gridx = 1;
        form.add((Component)spVencimiento, gbc);
        gbc.gridx = 0;
        gbc.gridy = fila++;
        form.add((Component)new JLabel("\u00daltimo Mantenimiento"), gbc);
        gbc.gridx = 1;
        form.add((Component)spMantenimiento, gbc);
        gbc.gridx = 0;
        gbc.gridy = fila++;
        form.add((Component)new JLabel("Estado"), gbc);
        gbc.gridx = 1;
        form.add(cmbEstado, gbc);
        gbc.gridx = 0;
        gbc.gridy = fila++;
        form.add((Component)new JLabel("Ruta Foto"), gbc);
        gbc.gridx = 1;
        form.add((Component)txtRutaFoto, gbc);
        gbc.gridx = 2;
        form.add((Component)btnFoto, gbc);
        gbc.gridx = 1;
        gbc.gridy = fila;
        gbc.gridwidth = 2;
        form.add((Component)lblFoto, gbc);
        gbc.gridwidth = 1;
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"ID", "Placas", "Marca", "Modelo", "Versi\u00f3n", "Estado"}, 0) { @Override public boolean isCellEditable(int row, int column) { return false; } };
        JTable tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        JPanel botones = new JPanel();
        JButton btnGuardar = this.crearBoton("Guardar");
        botones.add(btnGuardar);
        btnGuardar.addActionListener(e -> {
            try {
                String placas = txtPlacas.getText().trim().toUpperCase();
                if (!placas.matches("[A-Z0-9]{7}")) {
                    JOptionPane.showMessageDialog(this, "Las placas deben tener 7 caracteres alfanum\u00e9ricos");
                    return;
                }
                if (!txtColor.getText().matches("[a-zA-Z\u00e1\u00e9\u00ed\u00f3\u00fa\u00c1\u00c9\u00cd\u00d3\u00da\u00f1\u00d1 ]+")) {
                    JOptionPane.showMessageDialog(this, "El color solo debe contener letras");
                    return;
                }
                if (!txtKilometraje.getText().matches("\\d+")) {
                    JOptionPane.showMessageDialog(this, "El kilometraje solo debe contener n\u00fameros");
                    return;
                }
                double rend = Double.parseDouble(txtRendimiento.getText());
                if (rend < 10.0 || rend > 20.0) {
                    JOptionPane.showMessageDialog(this, "El rendimiento debe estar entre 10 y 20");
                    return;
                }
                Vehiculo vehiculo = new Vehiculo(txtId.getText(), placas, txtMarca.getText(), cmbModelo.getSelectedItem().toString(), txtVersion.getText(), txtColor.getText(), txtKilometraje.getText(), txtRendimiento.getText(), cmbSeguro.getSelectedItem().toString(), spVencimiento.getValue().toString(), spMantenimiento.getValue().toString(), cmbEstado.getSelectedItem().toString(), txtRutaFoto.getText());
                ExcelVehiculoUtil.guardarVehiculo(vehiculo);
                modelo.addRow(new Object[]{txtId.getText(), placas, txtMarca.getText(), cmbModelo.getSelectedItem(), txtVersion.getText(), cmbEstado.getSelectedItem()});
                JOptionPane.showMessageDialog(this, "Veh\u00edculo guardado correctamente");
            }
            catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error en datos");
            }
        });
        panel.add((Component)form, "North");
        panel.add((Component)scroll, "Center");
        panel.add((Component)botones, "South");
        return panel;
    }

    private JPanel crearPanelConsultaVehiculo() {
        JTextField[] campos;
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JPanel panelBusqueda = new JPanel(new GridLayout(2, 4, 5, 5));
        JTextField txtBuscarId = this.crearCampo();
        JTextField txtBuscarPlacas = this.crearCampo();
        JButton btnBuscar = this.crearBoton("Buscar");
        JButton btnLimpiar = this.crearBoton("Limpiar");
        JButton btnMostrarTodos = this.crearBoton("Mostrar Todos");
        panelBusqueda.add(new JLabel("Buscar por ID"));
        panelBusqueda.add(txtBuscarId);
        panelBusqueda.add(new JLabel("Buscar por Placas"));
        panelBusqueda.add(txtBuscarPlacas);
        panelBusqueda.add(btnBuscar);
        panelBusqueda.add(btnLimpiar);
        panelBusqueda.add(btnMostrarTodos);
        JPanel panelFoto = new JPanel(new BorderLayout());
        panelFoto.setBorder(BorderFactory.createTitledBorder("Fotograf\u00eda"));
        JLabel lblFoto = new JLabel("Sin Foto", 0);
        lblFoto.setPreferredSize(new Dimension(250, 250));
        lblFoto.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        panelFoto.add((Component)lblFoto, "Center");
        JPanel panelInfo = new JPanel(new GridLayout(21, 2, 5, 5));
        JTextField txtId = this.crearCampo();
        JTextField txtPlacas = this.crearCampo();
        JTextField txtNumeroEconomico = this.crearCampo();
        JTextField txtMarca = this.crearCampo();
        JTextField txtModelo = this.crearCampo();
        JTextField txtAnio = this.crearCampo();
        JTextField txtColor = this.crearCampo();
        JTextField txtCombustible = this.crearCampo();
        JTextField txtRendimiento = this.crearCampo();
        JTextField txtKilometraje = this.crearCampo();
        JTextField txtEstado = this.crearCampo();
        JTextField txtOperador = this.crearCampo();
        JTextField txtRuta = this.crearCampo();
        JTextField txtSeguro = this.crearCampo();
        JTextField txtVencimiento = this.crearCampo();
        JTextField txtMantenimiento = this.crearCampo();
        JTextField txtRutaFoto = this.crearCampo();
        JTextField txtTipoVehiculo = this.crearCampo();
        JTextField txtNumeroSerie = this.crearCampo();
        JTextField txtFechaAlta = this.crearCampo();
        JTextField txtVerificacion = this.crearCampo();
        for (JTextField campo : campos = new JTextField[]{txtId, txtPlacas, txtNumeroEconomico, txtMarca, txtModelo, txtAnio, txtColor, txtCombustible, txtRendimiento, txtKilometraje, txtEstado, txtOperador, txtRuta, txtSeguro, txtVencimiento, txtMantenimiento, txtRutaFoto, txtTipoVehiculo, txtNumeroSerie, txtFechaAlta, txtVerificacion}) {
            campo.setEnabled(false);
        }
        panelInfo.add(new JLabel("ID"));
        panelInfo.add(txtId);
        panelInfo.add(new JLabel("Placas"));
        panelInfo.add(txtPlacas);
        panelInfo.add(new JLabel("N\u00famero Econ\u00f3mico"));
        panelInfo.add(txtNumeroEconomico);
        panelInfo.add(new JLabel("Marca"));
        panelInfo.add(txtMarca);
        panelInfo.add(new JLabel("Modelo"));
        panelInfo.add(txtModelo);
        panelInfo.add(new JLabel("A\u00f1o"));
        panelInfo.add(txtAnio);
        panelInfo.add(new JLabel("Color"));
        panelInfo.add(txtColor);
        panelInfo.add(new JLabel("Combustible"));
        panelInfo.add(txtCombustible);
        panelInfo.add(new JLabel("Rendimiento"));
        panelInfo.add(txtRendimiento);
        panelInfo.add(new JLabel("Kilometraje"));
        panelInfo.add(txtKilometraje);
        panelInfo.add(new JLabel("Estado"));
        panelInfo.add(txtEstado);
        panelInfo.add(new JLabel("Operador Asignado"));
        panelInfo.add(txtOperador);
        panelInfo.add(new JLabel("Ruta"));
        panelInfo.add(txtRuta);
        panelInfo.add(new JLabel("Seguro"));
        panelInfo.add(txtSeguro);
        panelInfo.add(new JLabel("Vencimiento Seguro"));
        panelInfo.add(txtVencimiento);
        panelInfo.add(new JLabel("\u00daltimo Mantenimiento"));
        panelInfo.add(txtMantenimiento);
        panelInfo.add(new JLabel("Ruta Foto"));
        panelInfo.add(txtRutaFoto);
        panelInfo.add(new JLabel("Tipo Veh\u00edculo"));
        panelInfo.add(txtTipoVehiculo);
        panelInfo.add(new JLabel("N\u00famero Serie"));
        panelInfo.add(txtNumeroSerie);
        panelInfo.add(new JLabel("Fecha Alta"));
        panelInfo.add(txtFechaAlta);
        panelInfo.add(new JLabel("Verificaci\u00f3n"));
        panelInfo.add(txtVerificacion);
        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.add((Component)panelFoto, "West");
        centro.add((Component)panelInfo, "Center");
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"ID", "Placas", "Marca", "Modelo", "Estado", "Operador"}, 0) { @Override public boolean isCellEditable(int row, int column) { return false; } };
        JTable tabla = new JTable(modelo);
        JScrollPane scrollTabla = new JScrollPane(tabla);
        btnBuscar.addActionListener(e -> {
            modelo.setRowCount(0);
            String idBusq = txtBuscarId.getText().trim();
            String placaBusq = txtBuscarPlacas.getText().trim();
            if (idBusq.isEmpty() && placaBusq.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese un ID o Placa para buscar.");
                return;
            }
            java.util.List<Vehiculo> vehiculos = ExcelVehiculoUtil.obtenerVehiculos();
            Vehiculo encontrado = null;
            for (Vehiculo v : vehiculos) {
                if (v.getIdVehiculo() != null && !idBusq.isEmpty() && v.getIdVehiculo().equalsIgnoreCase(idBusq)) {
                    encontrado = v; break;
                }
                if (v.getPlacas() != null && !placaBusq.isEmpty() && v.getPlacas().equalsIgnoreCase(placaBusq)) {
                    encontrado = v; break;
                }
            }
            if (encontrado != null) {
                for (JTextField c : campos) { c.setText(""); }
                txtId.setText(encontrado.getIdVehiculo());
                txtPlacas.setText(encontrado.getPlacas());
                txtMarca.setText(encontrado.getMarca());
                txtModelo.setText(encontrado.getModelo());
                txtAnio.setText(encontrado.getVersion());
                txtColor.setText(encontrado.getColor());
                txtKilometraje.setText(encontrado.getKilometraje());
                txtRendimiento.setText(encontrado.getRendimiento());
                txtSeguro.setText(encontrado.getSeguro());
                txtVencimiento.setText(encontrado.getVencimientoSeguro());
                txtMantenimiento.setText(encontrado.getUltimoMantenimiento());
                txtEstado.setText(encontrado.getEstado());
                txtRutaFoto.setText(encontrado.getRutaFoto());
                
                modelo.addRow(new Object[]{encontrado.getIdVehiculo(), encontrado.getPlacas(), encontrado.getMarca(), encontrado.getModelo(), encontrado.getEstado(), "N/A"});
                
                String rutaFoto = encontrado.getRutaFoto();
                if (rutaFoto != null && !rutaFoto.trim().isEmpty() && new File(rutaFoto).exists()) {
                    ImageIcon icono = new ImageIcon(rutaFoto);
                    Image imagen = icono.getImage().getScaledInstance(250, 250, 4);
                    lblFoto.setIcon(new ImageIcon(imagen));
                    lblFoto.setText("");
                } else {
                    lblFoto.setIcon(null);
                    lblFoto.setText("Sin Foto");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Veh\u00edculo no encontrado.");
                btnLimpiar.doClick();
            }
        });
        btnLimpiar.addActionListener(e -> {
            txtBuscarId.setText("");
            txtBuscarPlacas.setText("");
            for (JTextField c : campos) {
                c.setText("");
            }
            modelo.setRowCount(0);
            lblFoto.setIcon(null);
            lblFoto.setText("Sin Foto");
        });
        btnMostrarTodos.addActionListener(e -> {
            modelo.setRowCount(0);
            java.util.List<Vehiculo> vehiculos = ExcelVehiculoUtil.obtenerVehiculos();
            for (Vehiculo v : vehiculos) {
                modelo.addRow(new Object[]{v.getIdVehiculo(), v.getPlacas(), v.getMarca(), v.getModelo(), v.getEstado(), "N/A"});
            }
        });
        panel.add((Component)panelBusqueda, "North");
        panel.add((Component)centro, "Center");
        panel.add((Component)scrollTabla, "South");
        return panel;
    }

    private void mostrarOperadores() {
        // Nivel 2: bloqueo en renderizador — OPERADOR nunca instancia este panel
        if (!this.esAdmin()) {
            JLabel lblDenegado = new JLabel("\u26d4 Acceso denegado: m\u00f3dulo exclusivo para Administradores", 0);
            lblDenegado.setFont(new Font("Segoe UI", Font.BOLD, 18));
            lblDenegado.setForeground(new Color(180, 30, 30));
            this.panelContenido.add(lblDenegado);
            return;
        }
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Registro Operadores", this.crearPanelRegistroOperador());
        tabs.addTab("Asignaci\u00f3n Vehicular", this.crearPanelAsignacionVehicular());
        panelPrincipal.add((Component)tabs, "Center");
        this.panelContenido.add(panelPrincipal);
    }

    private JPanel crearPanelRegistroOperador() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JPanel panelFoto = new JPanel(new BorderLayout(5, 5));
        panelFoto.setBorder(BorderFactory.createTitledBorder("Fotograf\u00eda"));
        JLabel lblFotoOperador = new JLabel("Sin Foto", 0);
        lblFotoOperador.setPreferredSize(new Dimension(200, 200));
        lblFotoOperador.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        JTextField txtRutaFotoOperador = this.crearCampo();
        txtRutaFotoOperador.setEnabled(false);
        JButton btnFotoOperador = this.crearBoton("Subir Foto");
        btnFotoOperador.addActionListener(e -> {
            JFileChooser archivo = new JFileChooser();
            int resultado = archivo.showOpenDialog(this);
            if (resultado == 0) {
                File file = archivo.getSelectedFile();
                txtRutaFotoOperador.setText(file.getAbsolutePath());
                ImageIcon imageIcon = new ImageIcon(file.getAbsolutePath());
                Image img = imageIcon.getImage().getScaledInstance(200, 200, 4);
                lblFotoOperador.setIcon(new ImageIcon(img));
            }
        });
        panelFoto.add((Component)lblFotoOperador, "Center");
        panelFoto.add((Component)btnFotoOperador, "South");
        JPanel form = new JPanel(new GridLayout(8, 4, 5, 5));
        JTextField txtId = new JTextField(ExcelOperadorUtil.generarIdOperador());
        txtId.setEnabled(false);
        txtId.setBackground(Color.LIGHT_GRAY);
        JTextField txtNombre = this.crearCampo();
        JTextField txtApellidoP = this.crearCampo();
        JTextField txtApellidoM = this.crearCampo();
        JSpinner spEdad = new JSpinner(new SpinnerNumberModel(18, 0, 60, 1));
        JTextField txtTelefono = this.crearCampo();
        JComboBox<String> cmbLicencia = new JComboBox<String>(new String[]{"A", "B", "C", "D"});
        JTextField txtSalario = this.crearCampo();
        JTextField txtUsuario = this.crearCampo();
        JTextField txtPassword = this.crearCampo();
        JTextField txtVehiculoAsignado = this.crearCampo();
        txtVehiculoAsignado.setEnabled(false);
        JComboBox<String> cmbRol = new JComboBox<String>(new String[]{"Administrador", "Operador"});
        form.add(new JLabel("ID"));
        form.add(txtId);
        form.add(new JLabel("Nombre"));
        form.add(txtNombre);
        form.add(new JLabel("Apellido P."));
        form.add(txtApellidoP);
        form.add(new JLabel("Apellido M."));
        form.add(txtApellidoM);
        form.add(new JLabel("Edad"));
        form.add(spEdad);
        form.add(new JLabel("Telefono"));
        form.add(txtTelefono);
        form.add(new JLabel("Tipo Licencia"));
        form.add(cmbLicencia);
        form.add(new JLabel("Salario"));
        form.add(txtSalario);
        form.add(new JLabel("Usuario"));
        form.add(txtUsuario);
        form.add(new JLabel("Contrase\u00f1a"));
        form.add(txtPassword);
        form.add(new JLabel("Rol"));
        form.add(cmbRol);
        form.add(new JLabel("Ruta Foto"));
        form.add(txtRutaFotoOperador);
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"ID", "Nombre", "Telefono", "Licencia", "Veh\u00edculo", "Rol"}, 0) { @Override public boolean isCellEditable(int row, int column) { return false; } };
        actualizarTablaOperadores(modelo);
        JTable tabla = new JTable(modelo);
        JButton btnGuardar = this.crearBoton("Guardar Operador");
        JPanel botones = new JPanel();
        botones.add(btnGuardar);
        btnGuardar.addActionListener(e -> {
            if (!txtNombre.getText().matches("[a-zA-Z\u00e1\u00e9\u00ed\u00f3\u00fa\u00c1\u00c9\u00cd\u00d3\u00da\u00f1\u00d1 ]+")) {
                JOptionPane.showMessageDialog(this, "El nombre solo acepta letras");
                return;
            }
            if (!txtApellidoP.getText().matches("[a-zA-Z\u00e1\u00e9\u00ed\u00f3\u00fa\u00c1\u00c9\u00cd\u00d3\u00da\u00f1\u00d1 ]+")) {
                JOptionPane.showMessageDialog(this, "El apellido paterno solo acepta letras");
                return;
            }
            if (!txtApellidoM.getText().matches("[a-zA-Z\u00e1\u00e9\u00ed\u00f3\u00fa\u00c1\u00c9\u00cd\u00d3\u00da\u00f1\u00d1 ]+")) {
                JOptionPane.showMessageDialog(this, "El apellido materno solo acepta letras");
                return;
            }
            if (!txtTelefono.getText().matches("\\d{10}")) {
                JOptionPane.showMessageDialog(this, "El tel\u00e9fono debe contener 10 n\u00fameros");
                return;
            }
            Operador op = new Operador();
            op.setId(txtId.getText());
            op.setNombre(txtNombre.getText());
            op.setApellidoP(txtApellidoP.getText());
            op.setApellidoM(txtApellidoM.getText());
            op.setEdad((Integer)spEdad.getValue());
            op.setTelefono(txtTelefono.getText());
            op.setLicencia((String)cmbLicencia.getSelectedItem());
            try { op.setSalario(Double.parseDouble(txtSalario.getText())); } catch (Exception ex) { op.setSalario(0.0); }
            op.setRol((String)cmbRol.getSelectedItem());
            op.setUsuario(txtUsuario.getText());
            op.setLogin(txtPassword.getText());
            op.setRutaFoto(txtRutaFotoOperador.getText());
            
            ExcelOperadorUtil.guardarOperador(op);
            JOptionPane.showMessageDialog(this, "Operador guardado correctamente en Excel.");
            
            actualizarTablaOperadores(modelo);
            txtId.setText(ExcelOperadorUtil.generarIdOperador());
        });
        JPanel superior = new JPanel(new BorderLayout());
        superior.add((Component)panelFoto, "West");
        superior.add((Component)form, "Center");
        panel.add((Component)superior, "North");
        panel.add((Component)new JScrollPane(tabla), "Center");
        panel.add((Component)botones, "South");
        return panel;
    }

    private void actualizarTablaOperadores(DefaultTableModel modelo) {
        modelo.setRowCount(0);
        java.util.List<Operador> operadores = ExcelOperadorUtil.obtenerOperadores();
        for (Operador op : operadores) {
            modelo.addRow(new Object[]{
                op.getId(),
                op.getNombre() + " " + op.getApellidoP(),
                op.getTelefono(),
                op.getLicencia(),
                "Ninguno", // vehiculo asignado logica pendiente
                op.getRol()
            });
        }
    }

    private JPanel crearPanelAsignacionVehicular() {
        JTextField[] campos;
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JPanel panelOperador = new JPanel(new GridLayout(2, 6, 5, 5));
        panelOperador.setBorder(BorderFactory.createTitledBorder("Datos Operador"));
        JTextField txtIdOperador = this.crearCampo();
        JButton btnBuscarOperador = this.crearBoton("Buscar");
        JTextField txtNombreOperador = this.crearCampo();
        JTextField txtLicenciaOperador = this.crearCampo();
        JTextField txtVehiculoActual = this.crearCampo();
        txtNombreOperador.setEnabled(false);
        txtLicenciaOperador.setEnabled(false);
        txtVehiculoActual.setEnabled(false);
        panelOperador.add(new JLabel("ID Operador"));
        panelOperador.add(txtIdOperador);
        panelOperador.add(btnBuscarOperador);
        panelOperador.add(new JLabel("Nombre"));
        panelOperador.add(txtNombreOperador);
        panelOperador.add(new JLabel("")); 
        panelOperador.add(new JLabel("Licencia"));
        panelOperador.add(txtLicenciaOperador);
        panelOperador.add(new JLabel("Veh\u00edculo Actual"));
        panelOperador.add(txtVehiculoActual);
        panelOperador.add(new JLabel("")); 
        panelOperador.add(new JLabel("")); 

        btnBuscarOperador.addActionListener(e -> {
            String idOp = txtIdOperador.getText().trim();
            if (idOp.isEmpty()) return;
            java.util.List<Operador> ops = ExcelOperadorUtil.obtenerOperadores();
            Operador encontrado = null;
            for (Operador op : ops) {
                if (op.getId() != null && op.getId().equalsIgnoreCase(idOp)) {
                    encontrado = op; break;
                }
            }
            if (encontrado != null) {
                txtNombreOperador.setText(encontrado.getNombre() + " " + encontrado.getApellidoP());
                txtLicenciaOperador.setText(encontrado.getLicencia());
                txtVehiculoActual.setText("Ninguno");
            } else {
                JOptionPane.showMessageDialog(this, "Operador no encontrado");
            }
        });
        JPanel panelBusqueda = new JPanel(new GridLayout(2, 4, 5, 5));
        panelBusqueda.setBorder(BorderFactory.createTitledBorder("Buscar Veh\u00edculo"));
        JTextField txtBuscarId = this.crearCampo();
        JTextField txtBuscarPlacas = this.crearCampo();
        JButton btnBuscar = this.crearBoton("Buscar");
        JButton btnLimpiar = this.crearBoton("Limpiar");
        panelBusqueda.add(new JLabel("ID Veh\u00edculo"));
        panelBusqueda.add(txtBuscarId);
        panelBusqueda.add(new JLabel("Placas"));
        panelBusqueda.add(txtBuscarPlacas);
        panelBusqueda.add(btnBuscar);
        panelBusqueda.add(btnLimpiar);
        JPanel panelFoto = new JPanel(new BorderLayout());
        panelFoto.setBorder(BorderFactory.createTitledBorder("Fotograf\u00eda"));
        JLabel lblFoto = new JLabel("Sin Foto", 0);
        lblFoto.setPreferredSize(new Dimension(250, 250));
        lblFoto.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        panelFoto.add((Component)lblFoto, "Center");
        JPanel panelInfo = new JPanel(new GridLayout(14, 2, 5, 5));
        panelInfo.setBorder(BorderFactory.createTitledBorder("Informaci\u00f3n Veh\u00edculo"));
        JTextField txtIdVehiculo = this.crearCampo();
        JTextField txtPlacas = this.crearCampo();
        JTextField txtMarca = this.crearCampo();
        JTextField txtModelo = this.crearCampo();
        JTextField txtAnio = this.crearCampo();
        JTextField txtColor = this.crearCampo();
        JTextField txtEstado = this.crearCampo();
        JTextField txtKilometraje = this.crearCampo();
        JTextField txtRuta = this.crearCampo();
        JTextField txtSeguro = this.crearCampo();
        JTextField txtVencimiento = this.crearCampo();
        JTextField txtOperadorActual = this.crearCampo();
        JTextField txtEstadoAsignacion = this.crearCampo();
        JTextField txtCombustible = this.crearCampo();
        for (JTextField c : campos = new JTextField[]{txtIdVehiculo, txtPlacas, txtMarca, txtModelo, txtAnio, txtColor, txtEstado, txtKilometraje, txtRuta, txtSeguro, txtVencimiento, txtOperadorActual, txtEstadoAsignacion, txtCombustible}) {
            c.setEnabled(false);
        }
        panelInfo.add(new JLabel("ID"));
        panelInfo.add(txtIdVehiculo);
        panelInfo.add(new JLabel("Placas"));
        panelInfo.add(txtPlacas);
        panelInfo.add(new JLabel("Marca"));
        panelInfo.add(txtMarca);
        panelInfo.add(new JLabel("Modelo"));
        panelInfo.add(txtModelo);
        panelInfo.add(new JLabel("A\u00f1o"));
        panelInfo.add(txtAnio);
        panelInfo.add(new JLabel("Color"));
        panelInfo.add(txtColor);
        panelInfo.add(new JLabel("Combustible"));
        panelInfo.add(txtCombustible);
        panelInfo.add(new JLabel("Estado"));
        panelInfo.add(txtEstado);
        panelInfo.add(new JLabel("Kilometraje"));
        panelInfo.add(txtKilometraje);
        panelInfo.add(new JLabel("Ruta"));
        panelInfo.add(txtRuta);
        panelInfo.add(new JLabel("Seguro"));
        panelInfo.add(txtSeguro);
        panelInfo.add(new JLabel("Vencimiento"));
        panelInfo.add(txtVencimiento);
        panelInfo.add(new JLabel("Operador Actual"));
        panelInfo.add(txtOperadorActual);
        panelInfo.add(new JLabel("Estado Asignaci\u00f3n"));
        panelInfo.add(txtEstadoAsignacion);
        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.add((Component)panelFoto, "West");
        centro.add((Component)panelInfo, "Center");
        JPanel panelBotones = new JPanel();
        JButton btnAsignar = this.crearBoton("Asignar Veh\u00edculo");
        JButton btnLiberar = this.crearBoton("Liberar");
        JButton btnCancelar = this.crearBoton("Cancelar");
        panelBotones.add(btnAsignar);
        panelBotones.add(btnLiberar);
        panelBotones.add(btnCancelar);
        btnBuscar.addActionListener(e -> {
            String idBusq = txtBuscarId.getText().trim();
            String placaBusq = txtBuscarPlacas.getText().trim();
            if (idBusq.isEmpty() && placaBusq.isEmpty()) return;
            java.util.List<Vehiculo> vehiculos = ExcelVehiculoUtil.obtenerVehiculos();
            Vehiculo encontrado = null;
            for (Vehiculo v : vehiculos) {
                if (v.getIdVehiculo() != null && !idBusq.isEmpty() && v.getIdVehiculo().equalsIgnoreCase(idBusq)) {
                    encontrado = v; break;
                }
                if (v.getPlacas() != null && !placaBusq.isEmpty() && v.getPlacas().equalsIgnoreCase(placaBusq)) {
                    encontrado = v; break;
                }
            }
            if (encontrado != null) {
                txtIdVehiculo.setText(encontrado.getIdVehiculo());
                txtPlacas.setText(encontrado.getPlacas());
                txtMarca.setText(encontrado.getMarca());
                txtModelo.setText(encontrado.getModelo());
                txtAnio.setText(encontrado.getVersion());
                txtColor.setText(encontrado.getColor());
                txtCombustible.setText(encontrado.getRendimiento());
                txtEstado.setText(encontrado.getEstado());
                txtKilometraje.setText(encontrado.getKilometraje());
                txtRuta.setText("N/A");
                txtSeguro.setText(encontrado.getSeguro());
                txtVencimiento.setText(encontrado.getVencimientoSeguro());
                txtOperadorActual.setText("Sin Asignar");
                txtEstadoAsignacion.setText(encontrado.getEstado());
                
                String rutaFoto = encontrado.getRutaFoto();
                if (rutaFoto != null && !rutaFoto.trim().isEmpty() && new File(rutaFoto).exists()) {
                    ImageIcon icono = new ImageIcon(rutaFoto);
                    Image imagen = icono.getImage().getScaledInstance(250, 250, 4);
                    lblFoto.setIcon(new ImageIcon(imagen));
                    lblFoto.setText("");
                } else {
                    lblFoto.setIcon(null);
                    lblFoto.setText("Sin Foto");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Veh\u00edculo no encontrado");
            }
        });

        btnAsignar.addActionListener(e -> {
            String idOp = txtIdOperador.getText().trim();
            String idVeh = txtIdVehiculo.getText().trim();
            String estadoVeh = txtEstadoAsignacion.getText().trim();
            if (idOp.isEmpty() || idVeh.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Debe buscar un Operador y un Veh\u00edculo primero.");
                return;
            }
            if (!estadoVeh.equalsIgnoreCase("Disponible")) {
                JOptionPane.showMessageDialog(this, "El veh\u00edculo seleccionado no est\u00e1 'Disponible'.");
                return;
            }
            JOptionPane.showMessageDialog(this, "Asignaci\u00f3n exitosa (Validaci\u00f3n de estado 'Disponible' completada).");
        });
        btnLimpiar.addActionListener(e -> {
            txtBuscarId.setText("");
            txtBuscarPlacas.setText("");
            for (JTextField c : campos) {
                c.setText("");
            }
            lblFoto.setIcon(null);
            lblFoto.setText("Sin Foto");
        });
        JPanel superior = new JPanel(new BorderLayout(10, 10));
        superior.add((Component)panelOperador, "North");
        superior.add((Component)panelBusqueda, "South");
        panel.add((Component)superior, "North");
        panel.add((Component)centro, "Center");
        panel.add((Component)panelBotones, "South");
        return panel;
    }

    private void mostrarViajes() {
        if (this.esAdmin()) {
            JPanel panelPrincipal = new JPanel(new BorderLayout());
            JTabbedPane tabs = new JTabbedPane();
            tabs.addTab("Registro Viaje", this.crearPanelRegistroViaje());
            tabs.addTab("Consulta Viaje", this.crearPanelConsultaViaje());
            panelPrincipal.add((Component)tabs, "Center");
            this.panelContenido.add(panelPrincipal);
        } else {
            this.panelContenido.add(this.crearPanelConsultaViaje(), BorderLayout.CENTER);
        }
    }

    private JPanel crearPanelRegistroViaje() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JPanel panelGeneral = new JPanel(new GridLayout(0, 4, 5, 5));
        panelGeneral.setBorder(BorderFactory.createTitledBorder("Informaci\u00f3n General"));
        JTextField txtIdViaje = this.crearCampo();
        txtIdViaje.setText(this.generarIdViaje());
        txtIdViaje.setEnabled(false);
        JTextField txtFecha = this.crearCampo();
        JTextField txtHoraSalida = this.crearCampo();
        JTextField txtHoraLlegada = this.crearCampo();
        JComboBox<String> cmbEstado = new JComboBox<String>(new String[]{"Programado", "En Ruta", "Finalizado", "Cancelado"});
        panelGeneral.add(new JLabel("ID Viaje"));
        panelGeneral.add(txtIdViaje);
        panelGeneral.add(new JLabel("Fecha"));
        panelGeneral.add(txtFecha);
        panelGeneral.add(new JLabel("Hora Salida"));
        panelGeneral.add(txtHoraSalida);
        panelGeneral.add(new JLabel("Hora Llegada"));
        panelGeneral.add(txtHoraLlegada);
        panelGeneral.add(new JLabel("Estado"));
        panelGeneral.add(cmbEstado);
        JPanel panelOperador = new JPanel(new GridLayout(0, 4, 5, 5));
        panelOperador.setBorder(BorderFactory.createTitledBorder("Operador"));
        JTextField txtIdOperador = this.crearCampo();
        JTextField txtNombreOperador = this.crearCampo();
        JTextField txtLicencia = this.crearCampo();
        JTextField txtTelefono = this.crearCampo();
        panelOperador.add(new JLabel("ID"));
        panelOperador.add(txtIdOperador);
        panelOperador.add(new JLabel("Nombre"));
        panelOperador.add(txtNombreOperador);
        panelOperador.add(new JLabel("Licencia"));
        panelOperador.add(txtLicencia);
        panelOperador.add(new JLabel("Tel\u00e9fono"));
        panelOperador.add(txtTelefono);
        JPanel panelVehiculo = new JPanel(new GridLayout(0, 4, 5, 5));
        panelVehiculo.setBorder(BorderFactory.createTitledBorder("Veh\u00edculo"));
        JTextField txtIdVehiculo = this.crearCampo();
        JTextField txtMarca = this.crearCampo();
        JTextField txtModelo = this.crearCampo();
        JTextField txtPlacas = this.crearCampo();
        panelVehiculo.add(new JLabel("ID"));
        panelVehiculo.add(txtIdVehiculo);
        panelVehiculo.add(new JLabel("Marca"));
        panelVehiculo.add(txtMarca);
        panelVehiculo.add(new JLabel("Modelo"));
        panelVehiculo.add(txtModelo);
        panelVehiculo.add(new JLabel("Placas"));
        panelVehiculo.add(txtPlacas);
        JPanel panelRuta = new JPanel(new GridLayout(0, 4, 5, 5));
        panelRuta.setBorder(BorderFactory.createTitledBorder("Ruta"));
        JTextField txtRuta = this.crearCampo();
        String[] estadosMexico = {"Aguascalientes", "Baja California", "Baja California Sur", "Campeche", "Chiapas", "Chihuahua", "Ciudad de M\u00e9xico", "Coahuila", "Colima", "Durango", "Guanajuato", "Guerrero", "Hidalgo", "Jalisco", "Estado de M\u00e9xico", "Michoac\u00e1n", "Morelos", "Nayarit", "Nuevo Le\u00f3n", "Oaxaca", "Puebla", "Quer\u00e9taro", "Quintana Roo", "San Luis Potos\u00ed", "Sinaloa", "Sonora", "Tabasco", "Tamaulipas", "Tlaxcala", "Veracruz", "Yucat\u00e1n", "Zacatecas"};
        JComboBox<String> cmbOrigen = new JComboBox<>(estadosMexico);
        JComboBox<String> cmbDestino = new JComboBox<>(estadosMexico);
        JTextField txtDistancia = this.crearCampo();
        JTextField txtTiempo = this.crearCampo();
        panelRuta.add(new JLabel("Ruta"));
        panelRuta.add(txtRuta);
        panelRuta.add(new JLabel("Origen"));
        panelRuta.add(cmbOrigen);
        panelRuta.add(new JLabel("Destino"));
        panelRuta.add(cmbDestino);
        panelRuta.add(new JLabel("Distancia"));
        panelRuta.add(txtDistancia);
        panelRuta.add(new JLabel("Tiempo Estimado"));
        panelRuta.add(txtTiempo);
        JPanel panelInforme = new JPanel(new BorderLayout());
        panelInforme.setBorder(BorderFactory.createTitledBorder("Informe del Viaje"));
        JTextArea txtInforme = new JTextArea(10, 20);
        panelInforme.add(new JScrollPane(txtInforme));
        JPanel panelBotones = new JPanel();
        JButton btnGuardar = this.crearBoton("Guardar Viaje");
        JButton btnLimpiar = this.crearBoton("Limpiar");
        panelBotones.add(btnGuardar);
        panelBotones.add(btnLimpiar);
        btnGuardar.addActionListener(e -> {
            if (!txtNombreOperador.getText().matches("[a-zA-Z\u00e1\u00e9\u00ed\u00f3\u00fa\u00c1\u00c9\u00cd\u00d3\u00da\u00f1\u00d1 ]+")) {
                JOptionPane.showMessageDialog(this, "El nombre de operador solo acepta letras");
                return;
            }
            if (!txtTelefono.getText().matches("\\d{10}")) {
                JOptionPane.showMessageDialog(this, "El tel\u00e9fono debe contener 10 n\u00fameros");
                return;
            }
            Viaje viaje = new Viaje(
                txtIdViaje.getText(), txtFecha.getText(), txtHoraSalida.getText(), txtHoraLlegada.getText(),
                (String)cmbEstado.getSelectedItem(), txtIdOperador.getText(), txtNombreOperador.getText(),
                txtLicencia.getText(), txtTelefono.getText(), txtIdVehiculo.getText(), txtMarca.getText(),
                txtModelo.getText(), txtPlacas.getText(), txtRuta.getText(), (String)cmbOrigen.getSelectedItem(),
                (String)cmbDestino.getSelectedItem(), txtDistancia.getText(), txtTiempo.getText(), txtInforme.getText()
            );
            ExcelViajeUtil.guardarViaje(viaje);

            JOptionPane.showMessageDialog(this, "Viaje guardado en Excel correctamente");
            txtIdViaje.setText(this.generarIdViaje());
            txtInforme.setText("");
        });
        JPanel superior = new JPanel(new GridLayout(0, 1, 10, 10));
        superior.add(panelGeneral);
        superior.add(panelOperador);
        superior.add(panelVehiculo);
        superior.add(panelRuta);
        panel.add((Component)superior, "North");
        panel.add((Component)panelInforme, "Center");
        panel.add((Component)panelBotones, "South");
        return panel;
    }

    private JPanel crearPanelConsultaViaje() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JPanel panelBusqueda = new JPanel(new GridLayout(2, 4, 5, 5));
        JTextField txtBuscarId = this.crearCampo();
        JTextField txtBuscarOperador = this.crearCampo();
        JTextField txtBuscarVehiculo = this.crearCampo();
        JButton btnBuscar = this.crearBoton("Buscar");
        JButton btnMostrar = this.crearBoton("Mostrar Todos");
        panelBusqueda.add(new JLabel("ID Viaje"));
        panelBusqueda.add(txtBuscarId);
        panelBusqueda.add(new JLabel("Operador"));
        panelBusqueda.add(txtBuscarOperador);
        panelBusqueda.add(new JLabel("Veh\u00edculo"));
        panelBusqueda.add(txtBuscarVehiculo);
        panelBusqueda.add(btnBuscar);
        panelBusqueda.add(btnMostrar);
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"ID Viaje", "Fecha", "Operador", "Veh\u00edculo", "Ruta", "Estado"}, 0) { @Override public boolean isCellEditable(int row, int column) { return false; } };
        JTable tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        btnBuscar.addActionListener(e -> {
            modelo.setRowCount(0);
            String idBusq = txtBuscarId.getText().trim();
            String opBusq = txtBuscarOperador.getText().trim();
            String vehBusq = txtBuscarVehiculo.getText().trim();
            if (idBusq.isEmpty() && opBusq.isEmpty() && vehBusq.isEmpty()) return;
            java.util.List<Viaje> viajes = ExcelViajeUtil.obtenerViajes();
            for (Viaje v : viajes) {
                boolean matchId = idBusq.isEmpty() || (v.getIdViaje() != null && v.getIdViaje().equalsIgnoreCase(idBusq));
                boolean matchOp = opBusq.isEmpty() || (v.getNombreOperador() != null && v.getNombreOperador().toLowerCase().contains(opBusq.toLowerCase()));
                boolean matchVeh = vehBusq.isEmpty() || (v.getMarca() != null && v.getMarca().toLowerCase().contains(vehBusq.toLowerCase()));
                if (matchId && matchOp && matchVeh) {
                    modelo.addRow(new Object[]{
                        v.getIdViaje(), v.getFecha(), v.getNombreOperador(), v.getMarca(), v.getRuta(), v.getEstado()
                    });
                }
            }
            if (modelo.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No se encontraron viajes con esos criterios.");
            }
        });
        btnMostrar.addActionListener(e -> {
            modelo.setRowCount(0);
            java.util.List<Viaje> viajes = ExcelViajeUtil.obtenerViajes();
            for (Viaje v : viajes) {
                modelo.addRow(new Object[]{
                    v.getIdViaje(), v.getFecha(), v.getNombreOperador(), v.getMarca(), v.getRuta(), v.getEstado()
                });
            }
        });
        panel.add((Component)panelBusqueda, "North");
        panel.add((Component)scroll, "Center");
        return panel;
    }

    private void mostrarCombustible() {
        if (this.esAdmin()) {
            JPanel panelPrincipal = new JPanel(new BorderLayout());
            JTabbedPane tabs = new JTabbedPane();
            tabs.addTab("Registro Combustible", this.crearPanelRegistroCombustible());
            tabs.addTab("Consulta Combustible", this.crearPanelConsultaCombustible());
            panelPrincipal.add((Component)tabs, "Center");
            this.panelContenido.add(panelPrincipal);
        } else {
            this.panelContenido.add(this.crearPanelConsultaCombustible(), BorderLayout.CENTER);
        }
    }

    private JPanel crearPanelRegistroCombustible() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JPanel form = new JPanel(new GridLayout(0, 4, 5, 5));
        JTextField txtId = this.crearCampo();
        txtId.setText(this.generarIdCombustible());
        txtId.setEnabled(false);
        JTextField txtFecha = this.crearCampo();
        JTextField txtHora = this.crearCampo();
        JTextField txtIdVehiculo = this.crearCampo();
        JTextField txtPlacas = this.crearCampo();
        JTextField txtMarca = this.crearCampo();
        JTextField txtModelo = this.crearCampo();
        JTextField txtOperador = this.crearCampo();
        JComboBox<String> cmbTipo = new JComboBox<String>(new String[]{"Gasolina", "Diesel", "Premium"});
        JTextField txtLitros = this.crearCampo();
        JTextField txtCostoLitro = this.crearCampo();
        JTextField txtTotal = this.crearCampo();
        JTextField txtKmInicial = this.crearCampo();
        JTextField txtKmFinal = this.crearCampo();
        JTextField txtKmRecorridos = this.crearCampo();
        JTextField txtRendimiento = this.crearCampo();
        JTextField txtGasolinera = this.crearCampo();
        JComboBox<String> cmbPago = new JComboBox<String>(new String[]{"Efectivo", "Tarjeta", "Transferencia"});
        JTextArea txtObs = new JTextArea(4, 20);
        JScrollPane scrollObs = new JScrollPane(txtObs);
        form.add(new JLabel("ID Registro"));
        form.add(txtId);
        form.add(new JLabel("Fecha"));
        form.add(txtFecha);
        form.add(new JLabel("Hora"));
        form.add(txtHora);
        form.add(new JLabel("ID Veh\u00edculo"));
        form.add(txtIdVehiculo);
        form.add(new JLabel("Placas"));
        form.add(txtPlacas);
        form.add(new JLabel("Marca"));
        form.add(txtMarca);
        form.add(new JLabel("Modelo"));
        form.add(txtModelo);
        form.add(new JLabel("Operador"));
        form.add(txtOperador);
        form.add(new JLabel("Tipo Combustible"));
        form.add(cmbTipo);
        form.add(new JLabel("Litros"));
        form.add(txtLitros);
        form.add(new JLabel("Costo Litro"));
        form.add(txtCostoLitro);
        form.add(new JLabel("Total"));
        form.add(txtTotal);
        form.add(new JLabel("Km Inicial"));
        form.add(txtKmInicial);
        form.add(new JLabel("Km Final"));
        form.add(txtKmFinal);
        form.add(new JLabel("Km Recorridos"));
        form.add(txtKmRecorridos);
        form.add(new JLabel("Rendimiento"));
        form.add(txtRendimiento);
        form.add(new JLabel("Gasolinera"));
        form.add(txtGasolinera);
        form.add(new JLabel("M\u00e9todo Pago"));
        form.add(cmbPago);
        
        txtTotal.setEditable(false);
        txtKmRecorridos.setEditable(false);
        txtRendimiento.setEditable(false);
        
        // Listener de escucha activa para calcular en tiempo real los totales sin requerir un boton
        DocumentListener calculoListener = new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { calcularValores(); }
            public void removeUpdate(DocumentEvent e) { calcularValores(); }
            public void changedUpdate(DocumentEvent e) { calcularValores(); }
            
            private void calcularValores() {
                try {
                    double litros = Double.parseDouble(txtLitros.getText().isEmpty() ? "0" : txtLitros.getText());
                    double costoLitro = Double.parseDouble(txtCostoLitro.getText().isEmpty() ? "0" : txtCostoLitro.getText());
                    double kmInicial = Double.parseDouble(txtKmInicial.getText().isEmpty() ? "0" : txtKmInicial.getText());
                    double kmFinal = Double.parseDouble(txtKmFinal.getText().isEmpty() ? "0" : txtKmFinal.getText());
                    
                    double total = litros * costoLitro;
                    txtTotal.setText(String.format("%.2f", total));
                    
                    double kmRecorridos = kmFinal - kmInicial;
                    txtKmRecorridos.setText(String.format("%.2f", kmRecorridos));
                    
                    if (litros > 0) {
                        double rendimiento = kmRecorridos / litros;
                        txtRendimiento.setText(String.format("%.2f", rendimiento));
                    } else {
                        txtRendimiento.setText("0.00");
                    }
                } catch (NumberFormatException ex) {
                    // Ignorar errores parciales durante la escritura
                }
            }
        };
        
        txtLitros.getDocument().addDocumentListener(calculoListener);
        txtCostoLitro.getDocument().addDocumentListener(calculoListener);
        txtKmInicial.getDocument().addDocumentListener(calculoListener);
        txtKmFinal.getDocument().addDocumentListener(calculoListener);

        DefaultTableModel modelo = new DefaultTableModel(new String[]{"ID", "Veh\u00edculo", "Litros", "Total", "Rendimiento"}, 0) { @Override public boolean isCellEditable(int row, int column) { return false; } };
        JTable tabla = new JTable(modelo);
        JScrollPane scrollTabla = new JScrollPane(tabla);
        JPanel botones = new JPanel();
        JButton btnGuardar = this.crearBoton("Guardar");
        JButton btnLimpiar = this.crearBoton("Limpiar");
        botones.add(btnGuardar);
        botones.add(btnLimpiar);
        btnGuardar.addActionListener(e -> {
            if (!txtOperador.getText().matches("[a-zA-Z\u00e1\u00e9\u00ed\u00f3\u00fa\u00c1\u00c9\u00cd\u00d3\u00da\u00f1\u00d1 ]+")) {
                JOptionPane.showMessageDialog(this, "El nombre de operador solo acepta letras");
                return;
            }
            try {
                double litros = Double.parseDouble(txtLitros.getText());
                double costoLitro = Double.parseDouble(txtCostoLitro.getText());
                double total = Double.parseDouble(txtTotal.getText());
                double kmInicial = Double.parseDouble(txtKmInicial.getText());
                double kmFinal = Double.parseDouble(txtKmFinal.getText());
                double kmRecorridos = Double.parseDouble(txtKmRecorridos.getText());
                double rendimiento = Double.parseDouble(txtRendimiento.getText());
                
                Combustible combustible = new Combustible(
                    txtId.getText(), txtFecha.getText(), txtHora.getText(), txtIdVehiculo.getText(),
                    txtPlacas.getText(), txtMarca.getText(), txtModelo.getText(), txtOperador.getText(),
                    (String)cmbTipo.getSelectedItem(), litros, costoLitro, total, kmInicial, kmFinal,
                    kmRecorridos, rendimiento, txtGasolinera.getText(), (String)cmbPago.getSelectedItem(),
                    txtObs.getText()
                );
                ExcelCombustibleUtil.guardarCombustible(combustible);
                
                modelo.addRow(new Object[]{txtId.getText(), txtMarca.getText(), litros, total, String.format("%.2f", rendimiento)});
                JOptionPane.showMessageDialog(this, "Registro guardado correctamente en Excel.");
                txtId.setText(this.generarIdCombustible());
            }
            catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error en datos num\u00e9ricos");
            }
        });
        panel.add((Component)form, "North");
        panel.add((Component)scrollObs, "Center");
        panel.add((Component)scrollTabla, "South");
        panel.add((Component)botones, "Last");
        return panel;
    }

    private JPanel crearPanelConsultaCombustible() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JPanel busqueda = new JPanel(new GridLayout(2, 4, 5, 5));
        JTextField txtBuscarVehiculo = this.crearCampo();
        JTextField txtBuscarFecha = this.crearCampo();
        JButton btnBuscar = this.crearBoton("Buscar");
        JButton btnMostrar = this.crearBoton("Mostrar Todos");
        busqueda.add(new JLabel("Veh\u00edculo"));
        busqueda.add(txtBuscarVehiculo);
        busqueda.add(new JLabel("Fecha"));
        busqueda.add(txtBuscarFecha);
        busqueda.add(btnBuscar);
        busqueda.add(btnMostrar);
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"ID", "Fecha", "Veh\u00edculo", "Litros", "Total", "Rendimiento"}, 0) { @Override public boolean isCellEditable(int row, int column) { return false; } };
        JTable tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        btnBuscar.addActionListener(e -> {
            modelo.setRowCount(0);
            String vehBusq = txtBuscarVehiculo.getText().trim();
            String fchBusq = txtBuscarFecha.getText().trim();
            if (vehBusq.isEmpty() && fchBusq.isEmpty()) return;
            java.util.List<Combustible> combustibles = ExcelCombustibleUtil.obtenerCombustibles();
            for (Combustible c : combustibles) {
                boolean matchVeh = vehBusq.isEmpty() || (c.getMarca() != null && c.getMarca().toLowerCase().contains(vehBusq.toLowerCase())) || (c.getPlacas() != null && c.getPlacas().toLowerCase().contains(vehBusq.toLowerCase()));
                boolean matchFch = fchBusq.isEmpty() || (c.getFecha() != null && c.getFecha().equalsIgnoreCase(fchBusq));
                if (matchVeh && matchFch) {
                    modelo.addRow(new Object[]{c.getIdRegistro(), c.getFecha(), c.getMarca(), c.getLitros(), "$" + String.format("%.2f", c.getTotal()), String.format("%.2f", c.getRendimiento()) + " km/l"});
                }
            }
            if (modelo.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No se encontraron registros de combustible con esos criterios.");
            }
        });
        btnMostrar.addActionListener(e -> {
            modelo.setRowCount(0);
            java.util.List<Combustible> combustibles = ExcelCombustibleUtil.obtenerCombustibles();
            for (Combustible c : combustibles) {
                modelo.addRow(new Object[]{c.getIdRegistro(), c.getFecha(), c.getMarca(), c.getLitros(), "$" + String.format("%.2f", c.getTotal()), String.format("%.2f", c.getRendimiento()) + " km/l"});
            }
        });
        panel.add((Component)busqueda, "North");
        panel.add((Component)scroll, "Center");
        return panel;
    }

    private void mostrarMantenimiento() {
        if (this.esAdmin()) {
            JPanel panelPrincipal = new JPanel(new BorderLayout());
            JTabbedPane tabs = new JTabbedPane();
            tabs.addTab("Registro Mantenimiento", this.crearPanelRegistroMantenimiento());
            tabs.addTab("Programaci\u00f3n Mantenimiento", this.crearPanelProgramacionMantenimiento());
            tabs.addTab("Consulta Mantenimiento", this.crearPanelConsultaMantenimiento());
            panelPrincipal.add((Component)tabs, "Center");
            this.panelContenido.add(panelPrincipal);
        } else {
            this.panelContenido.add(this.crearPanelConsultaMantenimiento(), BorderLayout.CENTER);
        }
    }

    private JPanel crearPanelRegistroMantenimiento() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JPanel form = new JPanel(new GridLayout(0, 4, 5, 5));
        JTextField txtId = this.crearCampo();
        txtId.setText(this.generarIdMantenimiento());
        txtId.setEnabled(false);
        JTextField txtFecha = this.crearCampo();
        JTextField txtHora = this.crearCampo();
        JTextField txtIdVehiculo = this.crearCampo();
        JTextField txtPlacas = this.crearCampo();
        JTextField txtMarca = this.crearCampo();
        JTextField txtModelo = this.crearCampo();
        JTextField txtOperador = this.crearCampo();
        JTextField txtKilometraje = this.crearCampo();
        JComboBox<String> cmbTipo = new JComboBox<String>(new String[]{"Preventivo", "Correctivo", "Emergencia", "Cambio Aceite", "Frenos", "Motor", "Suspensi\u00f3n"});
        JTextField txtDescripcion = this.crearCampo();
        JTextArea txtDiagnostico = new JTextArea(3, 20);
        JScrollPane scrollDiag = new JScrollPane(txtDiagnostico);
        JTextArea txtTrabajo = new JTextArea(3, 20);
        JScrollPane scrollTrab = new JScrollPane(txtTrabajo);
        JTextField txtRefacciones = this.crearCampo();
        JTextField txtTaller = this.crearCampo();
        JTextField txtTecnico = this.crearCampo();
        JTextField txtCostoMano = this.crearCampo();
        JTextField txtCostoRefacciones = this.crearCampo();
        JTextField txtCostoTotal = this.crearCampo();
        JTextField txtFechaProximo = this.crearCampo();
        JTextField txtKmProximo = this.crearCampo();
        JComboBox<String> cmbEstado = new JComboBox<String>(new String[]{"Pendiente", "En Taller", "Finalizado"});
        JTextField txtRutaFoto = this.crearCampo();
        JTextField txtRutaFactura = this.crearCampo();
        JTextArea txtObs = new JTextArea(4, 20);
        JScrollPane scrollObs = new JScrollPane(txtObs);
        form.add(new JLabel("ID"));
        form.add(txtId);
        form.add(new JLabel("Fecha"));
        form.add(txtFecha);
        form.add(new JLabel("Hora"));
        form.add(txtHora);
        form.add(new JLabel("ID Veh\u00edculo"));
        form.add(txtIdVehiculo);
        form.add(new JLabel("Placas"));
        form.add(txtPlacas);
        form.add(new JLabel("Marca"));
        form.add(txtMarca);
        form.add(new JLabel("Modelo"));
        form.add(txtModelo);
        form.add(new JLabel("Operador"));
        form.add(txtOperador);
        form.add(new JLabel("Kilometraje"));
        form.add(txtKilometraje);
        form.add(new JLabel("Tipo"));
        form.add(cmbTipo);
        form.add(new JLabel("Descripci\u00f3n"));
        form.add(txtDescripcion);
        form.add(new JLabel("Diagn\u00f3stico"));
        form.add(scrollDiag);
        form.add(new JLabel("Trabajo"));
        form.add(scrollTrab);
        form.add(new JLabel("Refacciones"));
        form.add(txtRefacciones);
        form.add(new JLabel("Taller"));
        form.add(txtTaller);
        form.add(new JLabel("T\u00e9cnico"));
        form.add(txtTecnico);
        form.add(new JLabel("Costo Mano Obra"));
        form.add(txtCostoMano);
        form.add(new JLabel("Costo Refacciones"));
        form.add(txtCostoRefacciones);
        form.add(new JLabel("Costo Total"));
        form.add(txtCostoTotal);
        form.add(new JLabel("Fecha Pr\u00f3ximo Servicio"));
        form.add(txtFechaProximo);
        form.add(new JLabel("Pr\u00f3ximo Kilometraje"));
        form.add(txtKmProximo);
        form.add(new JLabel("Estado"));
        form.add(cmbEstado);
        form.add(new JLabel("Ruta Foto"));
        form.add(txtRutaFoto);
        form.add(new JLabel("Ruta Factura"));
        form.add(txtRutaFactura);
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"ID", "Veh\u00edculo", "Tipo", "Costo", "Estado"}, 0) { @Override public boolean isCellEditable(int row, int column) { return false; } };
        JTable tabla = new JTable(modelo);
        JScrollPane scrollTabla = new JScrollPane(tabla);
        JPanel botones = new JPanel();
        JButton btnGuardar = this.crearBoton("Guardar");
        botones.add(btnGuardar);
        btnGuardar.addActionListener(e -> {
            try {
                double mano = Double.parseDouble(txtCostoMano.getText());
                double ref = Double.parseDouble(txtCostoRefacciones.getText());
                double total = mano + ref;
                txtCostoTotal.setText(String.valueOf(total));
                
                Mantenimiento mant = new Mantenimiento(
                    txtId.getText(), txtFecha.getText(), txtHora.getText(), txtIdVehiculo.getText(),
                    txtPlacas.getText(), txtMarca.getText(), txtModelo.getText(), txtOperador.getText(),
                    txtKilometraje.getText(), (String)cmbTipo.getSelectedItem(), txtDescripcion.getText(),
                    txtDiagnostico.getText(), txtTrabajo.getText(), txtRefacciones.getText(), txtTaller.getText(),
                    txtTecnico.getText(), mano, ref, total, txtFechaProximo.getText(), txtKmProximo.getText(),
                    (String)cmbEstado.getSelectedItem(), txtObs.getText(), txtRutaFoto.getText(), txtRutaFactura.getText()
                );
                ExcelMantenimientoUtil.guardarMantenimiento(mant);
                
                modelo.addRow(new Object[]{txtId.getText(), txtPlacas.getText(), cmbTipo.getSelectedItem(), total, cmbEstado.getSelectedItem()});
                JOptionPane.showMessageDialog(this, "Mantenimiento guardado en Excel");
                txtId.setText(this.generarIdMantenimiento());
            }
            catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error en datos num\u00e9ricos");
            }
        });
        panel.add((Component)form, "North");
        panel.add((Component)scrollObs, "Center");
        panel.add((Component)scrollTabla, "South");
        panel.add((Component)botones, "Last");
        return panel;
    }

    private JPanel crearPanelConsultaMantenimiento() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JPanel busqueda = new JPanel(new GridLayout(2, 4, 5, 5));
        JTextField txtVehiculo = this.crearCampo();
        JTextField txtFecha = this.crearCampo();
        JButton btnBuscar = this.crearBoton("Buscar");
        JButton btnMostrar = this.crearBoton("Mostrar Todos");
        busqueda.add(new JLabel("Veh\u00edculo"));
        busqueda.add(txtVehiculo);
        busqueda.add(new JLabel("Fecha"));
        busqueda.add(txtFecha);
        busqueda.add(btnBuscar);
        busqueda.add(btnMostrar);
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"ID", "Veh\u00edculo", "Tipo", "Fecha", "Costo", "Estado"}, 0) { @Override public boolean isCellEditable(int row, int column) { return false; } };
        JTable tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        btnBuscar.addActionListener(e -> {
            modelo.setRowCount(0);
            String vehBusq = txtVehiculo.getText().trim();
            String fchBusq = txtFecha.getText().trim();
            if (vehBusq.isEmpty() && fchBusq.isEmpty()) return;
            java.util.List<Mantenimiento> mantenimientos = ExcelMantenimientoUtil.obtenerMantenimientos();
            for (Mantenimiento m : mantenimientos) {
                boolean matchVeh = vehBusq.isEmpty() || (m.getMarca() != null && m.getMarca().toLowerCase().contains(vehBusq.toLowerCase())) || (m.getModelo() != null && m.getModelo().toLowerCase().contains(vehBusq.toLowerCase())) || (m.getPlacas() != null && m.getPlacas().toLowerCase().contains(vehBusq.toLowerCase()));
                boolean matchFch = fchBusq.isEmpty() || (m.getFecha() != null && m.getFecha().equalsIgnoreCase(fchBusq));
                if (matchVeh && matchFch) {
                    modelo.addRow(new Object[]{m.getIdMantenimiento(), m.getMarca() + " " + m.getModelo(), m.getTipoMantenimiento(), m.getFecha(), "$" + m.getCostoTotal(), m.getEstado()});
                }
            }
            if (modelo.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No se encontraron mantenimientos con esos criterios.");
            }
        });
        btnMostrar.addActionListener(e -> {
            modelo.setRowCount(0);
            java.util.List<Mantenimiento> mantenimientos = ExcelMantenimientoUtil.obtenerMantenimientos();
            for (Mantenimiento m : mantenimientos) {
                modelo.addRow(new Object[]{m.getIdMantenimiento(), m.getMarca() + " " + m.getModelo(), m.getTipoMantenimiento(), m.getFecha(), "$" + m.getCostoTotal(), m.getEstado()});
            }
        });
        panel.add((Component)busqueda, "North");
        panel.add((Component)scroll, "Center");
        return panel;
    }

    private JPanel crearPanelProgramacionMantenimiento() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"Veh\u00edculo", "Placas", "Pr\u00f3ximo Servicio", "Pr\u00f3ximo KM", "Prioridad", "Estado"}, 0) { @Override public boolean isCellEditable(int row, int column) { return false; } };
        JTable tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        modelo.addRow(new Object[]{"Toyota Hilux", "GTO-123-A", "30/06/2026", "50000", "Alta", "Pendiente"});
        modelo.addRow(new Object[]{"Ford Ranger", "GTO-456-B", "15/07/2026", "75000", "Media", "Programado"});
        modelo.addRow(new Object[]{"Nissan NP300", "GTO-789-C", "01/06/2026", "120000", "Urgente", "Vencido"});
        JLabel titulo = new JLabel("Programaci\u00f3n de Mantenimiento", 0);
        titulo.setFont(new Font("Segoe UI", 1, 24));
        panel.add((Component)titulo, "North");
        panel.add((Component)scroll, "Center");
        return panel;
    }

    private void mostrarReportes() {
        if (this.esAdmin()) {
            JPanel panelPrincipal = new JPanel(new BorderLayout());
            JTabbedPane tabs = new JTabbedPane();
            tabs.addTab("Dashboard", this.crearPanelDashboard());
            tabs.addTab("Veh\u00edculos", this.crearPanelReporteVehiculos());
            tabs.addTab("Operadores", this.crearPanelReporteOperadores());
            tabs.addTab("Viajes", this.crearPanelReporteViajes());
            tabs.addTab("Combustible", this.crearPanelReporteCombustible());
            tabs.addTab("Mantenimiento", this.crearPanelReporteMantenimiento());
            tabs.addTab("Financieros", this.crearPanelReporteFinanciero());
            tabs.addTab("Estad\u00edsticas", this.crearPanelEstadisticas());
            panelPrincipal.add((Component)tabs, "Center");
            this.panelContenido.add(panelPrincipal);
        } else {
            this.panelContenido.add(this.crearPanelReporteViajes(), BorderLayout.CENTER);
        }
    }

    private JPanel crearPanelDashboard() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JPanel tarjetas = new JPanel(new GridLayout(2, 3, 10, 10));
        
        int totalVeh = ExcelVehiculoUtil.obtenerVehiculos().size();
        int totalOp = ExcelOperadorUtil.obtenerOperadores().size();
        int totalViajes = ExcelViajeUtil.obtenerViajes().size();
        int totalMant = ExcelMantenimientoUtil.obtenerMantenimientos().size();
        
        double costoComb = 0;
        for (Combustible c : ExcelCombustibleUtil.obtenerCombustibles()) costoComb += c.getTotal();
        
        double costoMant = 0;
        for (Mantenimiento m : ExcelMantenimientoUtil.obtenerMantenimientos()) costoMant += m.getCostoTotal();
        
        tarjetas.add(this.crearTarjeta("Veh\u00edculos Registrados", String.valueOf(totalVeh)));
        tarjetas.add(this.crearTarjeta("Operadores de Alta", String.valueOf(totalOp)));
        tarjetas.add(this.crearTarjeta("Historial de Viajes", String.valueOf(totalViajes)));
        tarjetas.add(this.crearTarjeta("Gasto Combustible", String.format("$%.2f", costoComb)));
        tarjetas.add(this.crearTarjeta("Unidades en Taller", String.valueOf(totalMant)));
        tarjetas.add(this.crearTarjeta("Inversi\u00f3n Talleres", String.format("$%.2f", costoMant)));
        
        panel.add((Component)tarjetas, "North");
        
        // Resumen textual del estado actual del sistema cargado en el dashboard
        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setText("        RESUMEN OPERATIVO DEL SISTEMA (EJECUCI\u00d3N REAL)\n" +
                     "--------------------------------------------------------------\n" +
                     "* Flota Vehicular: " + totalVeh + " unidades mapeadas.\n" +
                     "* Fuerza Laboral:  " + totalOp + " operadores integrados.\n" +
                     "* Log\u00edstica:       " + totalViajes + " despachos generados en la hoja de Viajes.\n" +
                     "* Mantenimiento:   " + totalMant + " registros acumulados en el historial t\u00e9cnico.\n" +
                     "--------------------------------------------------------------\n" +
                     "Los datos superiores se sincronizan de forma automatizada al abrir el panel de Reportes.");
        panel.add((Component)new JScrollPane(area), "Center");
        return panel;
    }

    private JPanel crearTarjeta(String titulo, String valor) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        JLabel lblTitulo = new JLabel(titulo, 0);
        lblTitulo.setFont(new Font("Segoe UI", 1, 12));
        JLabel lblValor = new JLabel(valor, 0);
        lblValor.setFont(new Font("Segoe UI", 1, 20));
        lblValor.setForeground(new Color(0, 153, 51));
        card.add((Component)lblTitulo, "North");
        card.add((Component)lblValor, "Center");
        return card;
    }

    private JPanel crearPanelReporteVehiculos() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"ID", "Placas", "Marca", "Modelo", "Estado", "Operador"}, 0) { @Override public boolean isCellEditable(int row, int column) { return false; } };
        JTable tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        for (Vehiculo v : ExcelVehiculoUtil.obtenerVehiculos()) {
            modelo.addRow(new Object[]{v.getIdVehiculo(), v.getPlacas(), v.getMarca(), v.getModelo(), v.getEstado(), "N/A"});
        }
        panel.add((Component)scroll, "Center");
        return panel;
    }

    private JPanel crearPanelReporteOperadores() {
        JPanel panel = new JPanel(new BorderLayout());
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"ID", "Nombre", "Veh\u00edculo", "Licencia", "Estado"}, 0) { @Override public boolean isCellEditable(int row, int column) { return false; } };
        JTable tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        for (Operador op : ExcelOperadorUtil.obtenerOperadores()) {
            modelo.addRow(new Object[]{op.getId(), op.getNombre(), "N/A", op.getLicencia(), "Activo"});
        }
        panel.add((Component)scroll, "Center");
        return panel;
    }

    private JPanel crearPanelReporteViajes() {
        JPanel panel = new JPanel(new BorderLayout());
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"ID Viaje", "Fecha", "Operador", "Veh\u00edculo", "Ruta", "Estado"}, 0) { @Override public boolean isCellEditable(int row, int column) { return false; } };
        JTable tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        for (Viaje v : ExcelViajeUtil.obtenerViajes()) {
            modelo.addRow(new Object[]{v.getIdViaje(), v.getFecha(), v.getNombreOperador(), v.getMarca(), v.getRuta(), v.getEstado()});
        }
        panel.add((Component)scroll, "Center");
        return panel;
    }

    private JPanel crearPanelReporteCombustible() {
        JPanel panel = new JPanel(new BorderLayout());
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"Veh\u00edculo", "Litros", "Costo", "Rendimiento"}, 0) { @Override public boolean isCellEditable(int row, int column) { return false; } };
        JTable tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        for (Combustible c : ExcelCombustibleUtil.obtenerCombustibles()) {
            modelo.addRow(new Object[]{c.getMarca(), c.getLitros(), String.format("$%.2f", c.getTotal()), c.getRendimiento() + " km/l"});
        }
        panel.add((Component)scroll, "Center");
        return panel;
    }

    private JPanel crearPanelReporteMantenimiento() {
        JPanel panel = new JPanel(new BorderLayout());
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"Veh\u00edculo", "Tipo", "Fecha", "Costo", "Estado"}, 0) { @Override public boolean isCellEditable(int row, int column) { return false; } };
        JTable tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        for (Mantenimiento m : ExcelMantenimientoUtil.obtenerMantenimientos()) {
            modelo.addRow(new Object[]{m.getMarca() + " " + m.getModelo(), m.getTipoMantenimiento(), m.getFecha(), String.format("$%.2f", m.getCostoTotal()), m.getEstado()});
        }
        panel.add((Component)scroll, "Center");
        return panel;
    }

    private JPanel crearPanelReporteFinanciero() {
        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        double totalComb = 0;
        for (Combustible c : ExcelCombustibleUtil.obtenerCombustibles()) totalComb += c.getTotal();
        double totalMant = 0;
        for (Mantenimiento m : ExcelMantenimientoUtil.obtenerMantenimientos()) totalMant += m.getCostoTotal();
        panel.add(this.crearTarjeta("Inversi\u00f3n Total en Combustible", String.format("$%.2f", totalComb)));
        panel.add(this.crearTarjeta("Inversi\u00f3n Total en Talleres / Mantenimiento", String.format("$%.2f", totalMant)));
        panel.add(this.crearTarjeta("Balance de Egresos Operativos Consolidados", String.format("$%.2f", totalComb + totalMant)));
        return panel;
    }

    private JPanel crearPanelEstadisticas() {
        JPanel panel = new JPanel(new BorderLayout());
        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 14));
        
        // Se realiza una busqueda iterativa (Max-Search) para encontrar la reparacion mas cara del historial
        double maxCosto = 0;
        String maxVehiculo = "Ninguno";
        for (Mantenimiento m : ExcelMantenimientoUtil.obtenerMantenimientos()) {
            if (m.getCostoTotal() > maxCosto) {
                maxCosto = m.getCostoTotal();
                maxVehiculo = m.getMarca() + " " + m.getModelo() + " (Placas: " + m.getPlacas() + ")";
            }
        }
        
        int totalVehiculos = ExcelVehiculoUtil.obtenerVehiculos().size();
        int totalOperadores = ExcelOperadorUtil.obtenerOperadores().size();
        int totalViajes = ExcelViajeUtil.obtenerViajes().size();
        int totalCombustible = ExcelCombustibleUtil.obtenerCombustibles().size();
        int totalMantenimiento = ExcelMantenimientoUtil.obtenerMantenimientos().size();
        
        String texto = "ESTAD\u00cdSTICAS AVANZADAS DEL SISTEMA\n";
        texto += "========================================\n\n";
        texto += "[ MAX-SEARCH ]\n";
        texto += "Veh\u00edculo con mayor costo de reparaci\u00f3n \u00fanica registrado:\n";
        texto += "  -> " + maxVehiculo + " con un costo de: $" + String.format("%.2f", maxCosto) + "\n\n";
        texto += "[ AUDITOR\u00cdA DE ALMACENAMIENTO DE REGISTROS ]\n";
        texto += String.format("  - M\u00f3dulo Veh\u00edculos:     %d registros.\n", totalVehiculos);
        texto += String.format("  - M\u00f3dulo Operadores:    %d registros.\n", totalOperadores);
        texto += String.format("  - M\u00f3dulo Viajes:        %d registros.\n", totalViajes);
        texto += String.format("  - M\u00f3dulo Combustible:   %d registros.\n", totalCombustible);
        texto += String.format("  - M\u00f3dulo Mantenimiento: %d registros.\n", totalMantenimiento);
        
        area.setText(texto);
        panel.add((Component)new JScrollPane(area), "Center");
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SistemaTransporteUI3("ADMIN").setVisible(true));
    }
}

