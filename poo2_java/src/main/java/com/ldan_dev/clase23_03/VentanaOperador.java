package com.ldan_dev.clase23_03;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.File;
import java.io.IOException;
import java.util.List;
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
    private JTextField txtNss;
    private JTextField txtEdad;
    private JTextField txtLicencia;
    private JTextField txtAntiguedad;
    private JTextField txtSalario;
    private JTextField txtFoto;
    private JTextField txtBuscarId;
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
        setLayout(new BorderLayout(18, 18));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titulo = new JLabel("Gestión de operadores", JLabel.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 30));
        add(titulo, BorderLayout.NORTH);

        JPanel panelFormulario = new JPanel(new GridLayout(8, 2, 12, 12));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Datos del operador"));

        txtId = new JTextField();
        txtNombre = new JTextField();
        txtNss = new JTextField();
        txtEdad = new JTextField();
        txtLicencia = new JTextField();
        txtAntiguedad = new JTextField();
        txtSalario = new JTextField();
        txtFoto = new JTextField();
        txtId.setEditable(false);
        txtFoto.setEditable(false);
        txtBuscarId = new JTextField();

        txtId.setColumns(20);
        txtNombre.setColumns(20);
        txtNss.setColumns(20);
        txtEdad.setColumns(20);
        txtLicencia.setColumns(20);
        txtAntiguedad.setColumns(20);
        txtSalario.setColumns(20);
        txtFoto.setColumns(20);

        JButton btnBuscarFoto = new JButton("Buscar foto");
        JButton btnGuardar = new JButton("Guardar en Excel");
        JButton btnBuscar = new JButton("Buscar");
        JButton btnVerTodos = new JButton("Ver todos");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnBorrar = new JButton("Borrar por ID");
        JButton btnLimpiar = new JButton("Limpiar");

        Font fuente = new Font("SansSerif", Font.PLAIN, 18);
        Font fuenteTitulo = new Font("SansSerif", Font.BOLD, 22);

        panelFormulario.add(new JLabel("ID:"));
        panelFormulario.add(txtId);

        panelFormulario.add(new JLabel("Nombre:"));
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("NSS:"));
        panelFormulario.add(txtNss);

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

        JPanel panelAcciones = new JPanel(new GridLayout(2, 3, 10, 10));
        panelAcciones.add(btnBuscarFoto);
        panelAcciones.add(btnBuscar);
        panelAcciones.add(btnGuardar);
        panelAcciones.add(btnVerTodos);
        panelAcciones.add(btnActualizar);
        panelAcciones.add(btnBorrar);
        panelAcciones.add(btnLimpiar);

        aplicarFuente(panelFormulario, fuente);
        aplicarFuente(panelAcciones, fuente);
        aplicarFuente(btnBuscarFoto, fuente);
        aplicarFuente(btnGuardar, fuente);
        aplicarFuente(btnBuscar, fuente);
        aplicarFuente(btnVerTodos, fuente);
        aplicarFuente(btnActualizar, fuente);
        aplicarFuente(btnBorrar, fuente);
        aplicarFuente(btnLimpiar, fuente);
        txtBuscarId.setFont(fuente);

        lblFoto = new JLabel("Sin foto", SwingConstants.CENTER);
        lblFoto.setPreferredSize(new Dimension(420, 300));
        lblFoto.setBorder(BorderFactory.createTitledBorder("Vista previa"));
        lblFoto.setFont(fuenteTitulo);

        areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        areaResultado.setFont(new Font("Monospaced", Font.PLAIN, 22));
        areaResultado.setBorder(BorderFactory.createTitledBorder("Resultado"));

        JPanel panelBusqueda = new JPanel(new GridLayout(1, 2, 10, 10));
        panelBusqueda.setBorder(BorderFactory.createTitledBorder("Buscar registro"));
        panelBusqueda.add(new JLabel("ID a buscar o borrar:"));
        panelBusqueda.add(txtBuscarId);

        JPanel inferiorAcciones = new JPanel(new BorderLayout(10, 10));
        inferiorAcciones.add(panelAcciones, BorderLayout.NORTH);
        inferiorAcciones.add(panelBusqueda, BorderLayout.SOUTH);

        JPanel panelSuperior = new JPanel(new BorderLayout(12, 12));
        panelSuperior.add(panelFormulario, BorderLayout.NORTH);
        panelSuperior.add(inferiorAcciones, BorderLayout.SOUTH);

        JPanel panelResultado = new JPanel(new BorderLayout(10, 10));
        panelResultado.add(new JScrollPane(areaResultado), BorderLayout.CENTER);

        JPanel panelFoto = new JPanel(new BorderLayout(10, 10));
        panelFoto.add(lblFoto, BorderLayout.CENTER);

        JSplitPane panelInferior = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, panelResultado, panelFoto);
        panelInferior.setResizeWeight(0.55);
        panelInferior.setDividerLocation(720);
        panelInferior.setBorder(null);

        JPanel contenedor = new JPanel(new BorderLayout(18, 18));
        contenedor.add(panelSuperior, BorderLayout.NORTH);
        contenedor.add(panelInferior, BorderLayout.CENTER);

        add(contenedor, BorderLayout.CENTER);

        setPreferredSize(new Dimension(1320, 860));

        btnBuscarFoto.addActionListener(e -> seleccionarFoto());
        btnGuardar.addActionListener(e -> guardarOperador());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnBuscar.addActionListener(e -> buscarOperador());
        btnVerTodos.addActionListener(e -> verTodos());
        btnActualizar.addActionListener(e -> actualizarOperador());
        btnBorrar.addActionListener(e -> borrarOperador());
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
        String nombre = txtNombre.getText().trim();
        String nss = txtNss.getText().trim();
        String edadTexto = txtEdad.getText().trim();
        String licencia = txtLicencia.getText().trim();
        String antiguedadTexto = txtAntiguedad.getText().trim();
        String salarioTexto = txtSalario.getText().trim();

        if (validador.camposVacios(nombre, nss, edadTexto, licencia, antiguedadTexto, salarioTexto)) {
            mostrarMensaje("Todos los campos son obligatorios.");
            return;
        }

        if (!validador.esTextoValido(nombre) || !validador.esTextoValido(nss) || !validador.esTextoValido(licencia)) {
            mostrarMensaje("Nombre, NSS y licencia no pueden estar vacíos.");
            return;
        }

        if (!nss.matches("\\d+")) {
            mostrarMensaje("El NSS debe contener solo números.");
            return;
        }

        if (!validador.esNumeroValido(edadTexto) || !validador.esNumeroValido(antiguedadTexto) || !validador.esNumeroValido(salarioTexto)) {
            mostrarMensaje("Edad, antigüedad y salario deben ser valores numéricos válidos.");
            return;
        }

        int id = operadorService.obtenerSiguienteId();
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

            Operador operador = new Operador(id, nombre, nss, edad, licencia, antiguedad, salario, rutaFotoGuardada);
            operadorService.guardarOperador(operador);

            areaResultado.append("Operador guardado en Excel\n");
            areaResultado.append("ID: " + operador.getId() + "\n");
            areaResultado.append("Nombre: " + operador.getNombre() + "\n");
            areaResultado.append("NSS: " + operador.getNss() + "\n");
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
        String idTexto = txtBuscarId.getText().trim();
        if (idTexto.isEmpty()) {
            mostrarMensaje("Escribe un ID para buscarlo.");
            return;
        }

        Operador operador;
        try {
            operador = operadorService.buscarOperadorPorId(Integer.parseInt(idTexto));
        } catch (NumberFormatException ex) {
            mostrarMensaje("El ID debe ser numérico.");
            return;
        }

        if (operador == null) {
            mostrarMensaje("No se encontró el operador en el archivo Excel.");
            return;
        }

        mostrarOperadorEnFormulario(operador);
    }

    private void mostrarOperadorEnFormulario(Operador operador) {
        txtId.setText(String.valueOf(operador.getId()));
        txtNombre.setText(operador.getNombre());
        txtNss.setText(operador.getNss() != null ? operador.getNss() : "");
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
        areaResultado.append("NSS: " + (operador.getNss() != null && !operador.getNss().isBlank() ? operador.getNss() : "Sin NSS") + "\n");
        areaResultado.append("Edad: " + operador.getEdad() + "\n");
        areaResultado.append("Licencia: " + operador.getTipoLicencia() + "\n");
        areaResultado.append("Antigüedad: " + operador.getAntiguedad() + "\n");
        areaResultado.append("Salario: $" + String.format("%.2f", operador.getSalario()) + "\n");
        areaResultado.append("Foto: " + (operador.getRutaFoto() != null && !operador.getRutaFoto().isBlank() ? operador.getRutaFoto() : "Sin foto") + "\n");
        areaResultado.append("---------------------------------------------\n");
    }

    private void verTodos() {
        List<Operador> operadores = operadorService.obtenerTodosLosOperadores();
        if (operadores.isEmpty()) {
            areaResultado.append("No hay operadores registrados.\n");
            return;
        }

        areaResultado.append("OPERADORES REGISTRADOS\n");
        areaResultado.append("---------------------------------------------\n");
        for (Operador operador : operadores) {
            areaResultado.append("ID: " + operador.getId() + "\n");
            areaResultado.append("Nombre: " + operador.getNombre() + "\n");
            areaResultado.append("NSS: " + (operador.getNss() != null && !operador.getNss().isBlank() ? operador.getNss() : "Sin NSS") + "\n");
            areaResultado.append("Edad: " + operador.getEdad() + "\n");
            areaResultado.append("Licencia: " + operador.getTipoLicencia() + "\n");
            areaResultado.append("Antigüedad: " + operador.getAntiguedad() + "\n");
            areaResultado.append("Salario: $" + String.format("%.2f", operador.getSalario()) + "\n");
            areaResultado.append("Foto: " + (operador.getRutaFoto() != null && !operador.getRutaFoto().isBlank() ? operador.getRutaFoto() : "Sin foto") + "\n");
            areaResultado.append("---------------------------------------------\n");
        }
    }

    private void actualizarOperador() {
        Integer id = obtenerIdActivo();
        if (id == null) {
            mostrarMensaje("Primero busca un operador por ID.");
            return;
        }

        String nombre = txtNombre.getText().trim();
        String nss = txtNss.getText().trim();
        String edadTexto = txtEdad.getText().trim();
        String licencia = txtLicencia.getText().trim();
        String antiguedadTexto = txtAntiguedad.getText().trim();
        String salarioTexto = txtSalario.getText().trim();

        if (validador.camposVacios(nombre, nss, edadTexto, licencia, antiguedadTexto, salarioTexto)) {
            mostrarMensaje("Todos los campos son obligatorios.");
            return;
        }

        if (!nss.matches("\\d+")) {
            mostrarMensaje("El NSS debe contener solo números.");
            return;
        }

        if (!validador.esNumeroValido(edadTexto) || !validador.esNumeroValido(antiguedadTexto) || !validador.esNumeroValido(salarioTexto)) {
            mostrarMensaje("Edad, antigüedad y salario deben ser valores numéricos válidos.");
            return;
        }

        int edad = Integer.parseInt(edadTexto);
        int antiguedad = Integer.parseInt(antiguedadTexto);
        double salario = Double.parseDouble(salarioTexto);

        String rutaFotoGuardada = txtFoto.getText().trim();
        Operador operador = new Operador(id, nombre, nss, edad, licencia, antiguedad, salario, rutaFotoGuardada);

        try {
            if (!operadorService.actualizarOperador(operador)) {
                mostrarMensaje("No se encontró el operador para actualizar.");
                return;
            }

            areaResultado.append("Operador actualizado\n");
            areaResultado.append("ID: " + operador.getId() + "\n");
            areaResultado.append("Nombre: " + operador.getNombre() + "\n");
            areaResultado.append("NSS: " + operador.getNss() + "\n");
            areaResultado.append("Edad: " + operador.getEdad() + "\n");
            areaResultado.append("Licencia: " + operador.getTipoLicencia() + "\n");
            areaResultado.append("Antigüedad: " + operador.getAntiguedad() + "\n");
            areaResultado.append("Salario: $" + String.format("%.2f", operador.getSalario()) + "\n");
            areaResultado.append("Foto: " + operador.getRutaFoto() + "\n");
            areaResultado.append("---------------------------------------------\n");
            mostrarMensaje("Operador actualizado correctamente.");
        } catch (IOException ex) {
            mostrarMensaje("Error al actualizar el operador.\n" + ex.getMessage());
        }
    }

    private void borrarOperador() {
        Integer id = obtenerIdBusqueda();
        if (id == null) {
            id = obtenerIdActivo();
        }

        if (id == null) {
            mostrarMensaje("Escribe o carga un ID para borrar.");
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(this, "¿Seguro que deseas borrar el operador #" + id + "?", "Confirmar borrado", JOptionPane.YES_NO_OPTION);
        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            if (!operadorService.eliminarOperadorPorId(id)) {
                mostrarMensaje("No se encontró el operador para borrar.");
                return;
            }

            mostrarMensaje("Operador borrado correctamente.");
            limpiarCampos();
        } catch (IOException ex) {
            mostrarMensaje("Error al borrar el operador.\n" + ex.getMessage());
        }
    }

    private Integer obtenerIdBusqueda() {
        String texto = txtBuscarId.getText().trim();
        if (texto.isEmpty()) {
            return null;
        }

        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException ex) {
            mostrarMensaje("El ID debe ser numérico.");
            return null;
        }
    }

    private Integer obtenerIdActivo() {
        String texto = txtId.getText().trim();
        if (texto.isEmpty()) {
            return null;
        }

        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException ex) {
            return null;
        }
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
        txtId.setEditable(false);
        txtNombre.setEditable(true);
        txtEdad.setEditable(true);
        txtLicencia.setEditable(true);
        txtAntiguedad.setEditable(true);
        txtSalario.setEditable(true);
        txtFoto.setEditable(false);
        txtNombre.setText("");
        txtEdad.setText("");
        txtLicencia.setText("");
        txtAntiguedad.setText("");
        txtSalario.setText("");
        txtFoto.setText("");
        txtId.setText("");
        txtNss.setText("");
        fotoSeleccionada = null;
        lblFoto.setIcon(null);
        lblFoto.setText("Sin foto");
        txtId.setEditable(false);
        if (limpiarResultado) {
            areaResultado.setText("");
        }
        txtNombre.requestFocus();
    }

    private void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }
}