package com.ldan_dev.clase23_03;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.File;
import java.io.IOException;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JSplitPane;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.filechooser.FileNameExtensionFilter;

public class VentanaOperador extends JPanel {

    private final OperadorService operadorService;
    private final Validador validador;

    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtEdad;
    private JTextField txtLicencia;
    private JTextField txtAntiguedad;
    private JTextField txtSalario;
    private JTextField txtFoto;
    private JLabel lblFoto;
    private JTextArea areaResultado;

    private File fotoSeleccionada;

    public VentanaOperador() {
        this(null);
    }

    public VentanaOperador(Operador operador) {
        this.operadorService = new OperadorService();
        this.validador = new Validador();
        configurarPanel();
        inicializarComponentes();
        configurarEventos();
        if (operador != null) {
            mostrarOperadorEnFormulario(operador);
        } else {
            txtId.setText(String.valueOf(operadorService.obtenerSiguienteId()));
        }
    }

    private void configurarPanel() {
        setLayout(new BorderLayout(10, 10));
        setOpaque(true);
    }

    private void inicializarComponentes() {
        JPanel contenedor = new JPanel(new BorderLayout(18, 18));
        contenedor.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel panelFormulario = new JPanel(new GridLayout(7, 2, 14, 14));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Datos del operador"));

        txtId = new JTextField();
        txtNombre = new JTextField();
        txtEdad = new JTextField();
        txtLicencia = new JTextField();
        txtAntiguedad = new JTextField();
        txtSalario = new JTextField();
        txtFoto = new JTextField();
        txtFoto.setEditable(false);

        txtId.setColumns(20);
        txtNombre.setColumns(20);
        txtEdad.setColumns(20);
        txtLicencia.setColumns(20);
        txtAntiguedad.setColumns(20);
        txtSalario.setColumns(20);
        txtFoto.setColumns(20);

        JButton btnBuscarFoto = new JButton("Buscar foto");
        JButton btnGuardar = new JButton("Guardar en Excel");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnBuscar = new JButton("Buscar por nombre");

        Font fuente = new Font("SansSerif", Font.PLAIN, 18);
        Font fuenteTitulo = new Font("SansSerif", Font.BOLD, 22);

        panelFormulario.add(new JLabel("ID:"));
        panelFormulario.add(txtId);

        panelFormulario.add(new JLabel("Nombre:"));
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Edad:"));
        panelFormulario.add(txtEdad);

        panelFormulario.add(new JLabel("Licencia:"));
        panelFormulario.add(txtLicencia);

        panelFormulario.add(new JLabel("Antigüedad:"));
        panelFormulario.add(txtAntiguedad);

        panelFormulario.add(new JLabel("Salario:"));
        panelFormulario.add(txtSalario);

        panelFormulario.add(new JLabel("Foto:"));
        panelFormulario.add(txtFoto);

        JPanel panelAcciones = new JPanel(new GridLayout(2, 2, 10, 10));
        panelAcciones.add(btnBuscarFoto);
        panelAcciones.add(btnBuscar);
        panelAcciones.add(btnGuardar);
        panelAcciones.add(btnLimpiar);

        aplicarFuente(panelFormulario, fuente);
        aplicarFuente(panelAcciones, fuente);
        aplicarFuente(btnBuscarFoto, fuente);
        aplicarFuente(btnGuardar, fuente);
        aplicarFuente(btnLimpiar, fuente);
        aplicarFuente(btnBuscar, fuente);

        lblFoto = new JLabel("Sin foto", SwingConstants.CENTER);
        lblFoto.setPreferredSize(new Dimension(520, 380));
        lblFoto.setBorder(BorderFactory.createTitledBorder("Vista previa"));
        lblFoto.setFont(fuenteTitulo);

        areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        areaResultado.setFont(new Font("Monospaced", Font.PLAIN, 18));
        areaResultado.setBorder(BorderFactory.createTitledBorder("Resultado"));

        JPanel panelSuperior = new JPanel(new BorderLayout(10, 10));
        panelSuperior.add(panelFormulario, BorderLayout.CENTER);
        panelSuperior.add(panelAcciones, BorderLayout.SOUTH);

        JPanel panelVista = new JPanel(new BorderLayout(10, 10));
        panelVista.add(lblFoto, BorderLayout.NORTH);
        panelVista.add(new JScrollPane(areaResultado), BorderLayout.CENTER);

        JSplitPane separador = new JSplitPane(JSplitPane.VERTICAL_SPLIT, panelSuperior, panelVista);
        separador.setResizeWeight(0.33);
        separador.setDividerLocation(260);
        separador.setBorder(null);

        contenedor.add(separador, BorderLayout.CENTER);

        add(contenedor, BorderLayout.CENTER);

        btnBuscarFoto.addActionListener(e -> seleccionarFoto());
        btnGuardar.addActionListener(e -> guardarOperador());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnBuscar.addActionListener(e -> buscarOperador());
    }

    private void aplicarFuente(JPanel panel, Font fuente) {
        for (java.awt.Component componente : panel.getComponents()) {
            if (componente instanceof javax.swing.JComponent jComponent) {
                jComponent.setFont(fuente);
            }
        }
    }

    private void aplicarFuente(java.awt.Component componente, Font fuente) {
        if (componente instanceof javax.swing.JComponent jComponent) {
            jComponent.setFont(fuente);
        }
    }

    private void configurarEventos() {
        txtNombre.addActionListener(e -> buscarOperador());
    }

    private void seleccionarFoto() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("Imágenes", "jpg", "jpeg", "png", "gif", "bmp"));

        int resultado = chooser.showOpenDialog(this);
        if (resultado == JFileChooser.APPROVE_OPTION) {
            fotoSeleccionada = chooser.getSelectedFile();
            txtFoto.setText(fotoSeleccionada.getAbsolutePath());
            cargarVistaPrevia(fotoSeleccionada.getAbsolutePath());
        }
    }

    private void guardarOperador() {
        String idTexto = txtId.getText().trim();
        String nombre = txtNombre.getText().trim();
        String edadTexto = txtEdad.getText().trim();
        String licencia = txtLicencia.getText().trim();
        String antiguedadTexto = txtAntiguedad.getText().trim();
        String salarioTexto = txtSalario.getText().trim();

        if (validador.camposVacios(nombre, edadTexto, licencia, antiguedadTexto, salarioTexto)) {
            mostrarMensaje("Todos los campos son obligatorios.");
            return;
        }

        if (!validador.esTextoValido(nombre) || !validador.esTextoValido(licencia)) {
            mostrarMensaje("Nombre y licencia deben contener al menos 2 caracteres.");
            return;
        }

        if (!validador.esNumeroValido(edadTexto) || !validador.esNumeroValido(antiguedadTexto) || !validador.esNumeroValido(salarioTexto)) {
            mostrarMensaje("Edad, antigüedad y salario deben ser valores numéricos válidos.");
            return;
        }

        int id = idTexto.isEmpty() ? operadorService.obtenerSiguienteId() : Integer.parseInt(idTexto);
        int edad = Integer.parseInt(edadTexto);
        int antiguedad = Integer.parseInt(antiguedadTexto);
        double salario = Double.parseDouble(salarioTexto);

        String rutaFotoGuardada = "";
        try {
            if (fotoSeleccionada != null) {
                rutaFotoGuardada = operadorService.copiarFotoOperador(fotoSeleccionada, nombre);
            } else if (!txtFoto.getText().trim().isEmpty()) {
                rutaFotoGuardada = txtFoto.getText().trim();
            }

            Operador operador = new Operador(id, nombre, edad, licencia, antiguedad, salario, rutaFotoGuardada);
            operadorService.guardarOperador(operador);

            areaResultado.append("Operador guardado en Excel\n");
            areaResultado.append("ID: " + operador.getId() + "\n");
            areaResultado.append("Nombre: " + operador.getNombre() + "\n");
            areaResultado.append("Edad: " + operador.getEdad() + "\n");
            areaResultado.append("Licencia: " + operador.getTipoLicencia() + "\n");
            areaResultado.append("Antigüedad: " + operador.getAntiguedad() + "\n");
            areaResultado.append("Salario: $" + String.format("%.2f", operador.getSalario()) + "\n");
            areaResultado.append("Foto: " + operador.getRutaFoto() + "\n");
            areaResultado.append("---------------------------------------------\n");

            mostrarMensaje(Constantes.MENSAJE_OPERADOR_EXITO);
            limpiarCampos(false);
            txtId.setText(String.valueOf(operadorService.obtenerSiguienteId()));
        } catch (IOException ex) {
            mostrarMensaje(Constantes.MENSAJE_OPERADOR_ERROR + "\n" + ex.getMessage());
        }
    }

    private void buscarOperador() {
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            mostrarMensaje("Escribe el nombre del operador para buscarlo.");
            return;
        }

        Operador operador = operadorService.buscarOperadorPorNombre(nombre);
        if (operador == null) {
            mostrarMensaje("No se encontró el operador en el archivo Excel.");
            return;
        }

        mostrarOperadorEnFormulario(operador);
    }

    private void mostrarOperadorEnFormulario(Operador operador) {
        txtId.setText(String.valueOf(operador.getId()));
        txtNombre.setText(operador.getNombre());
        txtEdad.setText(String.valueOf(operador.getEdad()));
        txtLicencia.setText(operador.getTipoLicencia());
        txtAntiguedad.setText(String.valueOf(operador.getAntiguedad()));
        txtSalario.setText(String.valueOf(operador.getSalario()));
        txtFoto.setText(operador.getRutaFoto() != null ? operador.getRutaFoto() : "");
        fotoSeleccionada = operador.getRutaFoto() != null && !operador.getRutaFoto().isBlank() ? new File(operador.getRutaFoto()) : null;
        cargarVistaPrevia(operador.getRutaFoto());

        areaResultado.append("Operador encontrado\n");
        areaResultado.append("ID: " + operador.getId() + "\n");
        areaResultado.append("Nombre: " + operador.getNombre() + "\n");
        areaResultado.append("Edad: " + operador.getEdad() + "\n");
        areaResultado.append("Licencia: " + operador.getTipoLicencia() + "\n");
        areaResultado.append("Antigüedad: " + operador.getAntiguedad() + "\n");
        areaResultado.append("Salario: $" + String.format("%.2f", operador.getSalario()) + "\n");
        areaResultado.append("Foto: " + (operador.getRutaFoto() != null && !operador.getRutaFoto().isBlank() ? operador.getRutaFoto() : "Sin foto") + "\n");
        areaResultado.append("---------------------------------------------\n");
    }

    private void cargarVistaPrevia(String rutaFoto) {
        if (rutaFoto == null || rutaFoto.isBlank()) {
            lblFoto.setIcon(null);
            lblFoto.setText("Sin foto");
            return;
        }

        File archivo = new File(rutaFoto);
        if (!archivo.exists()) {
            lblFoto.setIcon(null);
            lblFoto.setText("Foto no encontrada");
            return;
        }

        ImageIcon icono = new ImageIcon(rutaFoto);
        java.awt.Image imagen = icono.getImage().getScaledInstance(520, 380, java.awt.Image.SCALE_SMOOTH);
        lblFoto.setIcon(new ImageIcon(imagen));
        lblFoto.setText("");
    }

    private void limpiarCampos() {
        limpiarCampos(true);
    }

    private void limpiarCampos(boolean limpiarResultado) {
        txtNombre.setText("");
        txtEdad.setText("");
        txtLicencia.setText("");
        txtAntiguedad.setText("");
        txtSalario.setText("");
        txtFoto.setText("");
        txtId.setText("");
        fotoSeleccionada = null;
        lblFoto.setIcon(null);
        lblFoto.setText("Sin foto");
        if (limpiarResultado) {
            areaResultado.setText("");
        }
        txtNombre.requestFocus();
    }

    private void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }
}