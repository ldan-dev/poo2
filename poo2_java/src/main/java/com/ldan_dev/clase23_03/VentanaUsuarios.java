package com.ldan_dev.clase23_03;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JPasswordField;

public class VentanaUsuarios extends JPanel {

    private final UsuarioService usuarioService;
    private final Validador validador;

    private JTextField txtId;
    private JTextField txtNombreCompleto;
    private JTextField txtNombreUsuario;
    private JPasswordField txtContrasena;
    private JComboBox<String> cmbRol;
    private JComboBox<String> cmbEstado;
    private JTextField txtCorreo;
    private JTextField txtTelefono;
    private JTextField txtFechaAlta;
    private JTextField txtBuscarId;
    private JTextArea areaResultado;

    private static final String[] ROLES = {"Administrador", "Supervisor", "Operador", "Consulta"};
    private static final String[] ESTADOS = {"Activo", "Inactivo"};

    public VentanaUsuarios() {
        this.usuarioService = new UsuarioService();
        this.validador = new Validador();
        inicializarComponentes();
        cargarSiguienteId();
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout(18, 18));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titulo = new JLabel("Gestión de usuarios", JLabel.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 30));
        add(titulo, BorderLayout.NORTH);

        JPanel panelFormulario = new JPanel(new GridLayout(9, 2, 12, 12));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Datos del usuario"));

        txtId = new JTextField();
        txtId.setEditable(false);
        txtNombreCompleto = new JTextField();
        txtNombreUsuario = new JTextField();
        txtContrasena = new JPasswordField();
        cmbRol = new JComboBox<>(ROLES);
        cmbEstado = new JComboBox<>(ESTADOS);
        txtCorreo = new JTextField();
        txtTelefono = new JTextField();
        txtFechaAlta = new JTextField(LocalDate.now().toString());
        txtBuscarId = new JTextField();

        JButton btnGuardar = new JButton("Guardar en Excel");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnBuscar = new JButton("Buscar usuario");
        JButton btnListar = new JButton("Listar usuarios");

        Font fuente = new Font("SansSerif", Font.PLAIN, 18);
        aplicarFuente(panelFormulario, fuente);
        aplicarFuente(btnGuardar, fuente);
        aplicarFuente(btnLimpiar, fuente);
        aplicarFuente(btnBuscar, fuente);
        aplicarFuente(btnListar, fuente);
        txtId.setFont(fuente);
        txtNombreCompleto.setFont(fuente);
        txtNombreUsuario.setFont(fuente);
        txtContrasena.setFont(fuente);
        cmbRol.setFont(fuente);
        cmbEstado.setFont(fuente);
        txtCorreo.setFont(fuente);
        txtTelefono.setFont(fuente);
        txtFechaAlta.setFont(fuente);
        txtBuscarId.setFont(fuente);

        panelFormulario.add(new JLabel("ID:"));
        panelFormulario.add(txtId);
        panelFormulario.add(new JLabel("Nombre completo:"));
        panelFormulario.add(txtNombreCompleto);
        panelFormulario.add(new JLabel("Nombre de usuario:"));
        panelFormulario.add(txtNombreUsuario);
        panelFormulario.add(new JLabel("Contraseña:"));
        panelFormulario.add(txtContrasena);
        panelFormulario.add(new JLabel("Rol:"));
        panelFormulario.add(cmbRol);
        panelFormulario.add(new JLabel("Estado:"));
        panelFormulario.add(cmbEstado);
        panelFormulario.add(new JLabel("Correo:"));
        panelFormulario.add(txtCorreo);
        panelFormulario.add(new JLabel("Teléfono:"));
        panelFormulario.add(txtTelefono);
        panelFormulario.add(new JLabel("Fecha alta:"));
        panelFormulario.add(txtFechaAlta);

        JPanel panelAcciones = new JPanel(new GridLayout(2, 2, 10, 10));
        panelAcciones.add(btnGuardar);
        panelAcciones.add(btnLimpiar);
        panelAcciones.add(btnBuscar);
        panelAcciones.add(btnListar);

        JPanel panelBusqueda = new JPanel(new GridLayout(1, 3, 10, 10));
        panelBusqueda.setBorder(BorderFactory.createTitledBorder("Buscar registro"));
        panelBusqueda.add(new JLabel("ID a buscar:"));
        panelBusqueda.add(txtBuscarId);
        panelBusqueda.add(new JLabel(""));

        areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        areaResultado.setFont(new Font("Monospaced", Font.PLAIN, 22));
        areaResultado.setBorder(BorderFactory.createTitledBorder("Resultado"));

        JPanel centro = new JPanel(new BorderLayout(12, 12));
        centro.add(panelFormulario, BorderLayout.NORTH);
        centro.add(new JScrollPane(areaResultado), BorderLayout.CENTER);

        JPanel inferior = new JPanel(new BorderLayout(10, 10));
        inferior.add(panelAcciones, BorderLayout.NORTH);
        inferior.add(panelBusqueda, BorderLayout.SOUTH);
        centro.add(inferior, BorderLayout.SOUTH);

        add(centro, BorderLayout.CENTER);

        btnGuardar.addActionListener(e -> guardarUsuario());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnBuscar.addActionListener(e -> buscarUsuario());
        btnListar.addActionListener(e -> listarUsuarios());
    }

    private void guardarUsuario() {
        String nombreCompleto = txtNombreCompleto.getText().trim();
        String nombreUsuario = txtNombreUsuario.getText().trim();
        String contrasena = new String(txtContrasena.getPassword()).trim();
        String rol = cmbRol.getSelectedItem().toString();
        String estado = cmbEstado.getSelectedItem().toString();
        String correo = txtCorreo.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String fechaAlta = txtFechaAlta.getText().trim();

        if (validador.camposVacios(nombreCompleto, nombreUsuario, contrasena, rol, estado, correo, telefono, fechaAlta)) {
            mostrarMensaje("Todos los campos son obligatorios.");
            return;
        }

        if (!validador.esTextoValido(nombreCompleto) || !validador.esTextoValido(nombreUsuario) || !validador.esTextoValido(contrasena)) {
            mostrarMensaje("Nombre, usuario y contraseña deben contener al menos 2 caracteres.");
            return;
        }

        if (!correo.contains("@") || !correo.contains(".")) {
            mostrarMensaje("El correo no tiene un formato válido.");
            return;
        }

        if (!telefono.matches("[0-9+\\-\\s]{7,}")) {
            mostrarMensaje("El teléfono no tiene un formato válido.");
            return;
        }

        if (!fechaAlta.matches("\\d{4}-\\d{2}-\\d{2}")) {
            mostrarMensaje("La fecha alta debe tener formato YYYY-MM-DD.");
            return;
        }

        if (usuarioService.buscarUsuarioPorNombreUsuario(nombreUsuario) != null && txtId.getText().trim().isEmpty()) {
            mostrarMensaje("Ya existe un usuario con ese nombre de usuario.");
            return;
        }

        int id = Integer.parseInt(txtId.getText().trim());
        Usuario usuario = new Usuario(id, nombreCompleto, nombreUsuario, contrasena, rol, estado, correo, telefono, fechaAlta);

        try {
            usuarioService.guardarUsuario(usuario);
            areaResultado.append(resumenUsuario(usuario));
            areaResultado.append("---------------------------------------------\n");
            mostrarMensaje(Constantes.MENSAJE_USUARIO_EXITO);
            limpiarCampos(false);
            cargarSiguienteId();
        } catch (IOException ex) {
            mostrarMensaje(Constantes.MENSAJE_USUARIO_ERROR + "\n" + ex.getMessage());
        }
    }

    private void buscarUsuario() {
        String busqueda = txtBuscarId.getText().trim();
        if (busqueda.isEmpty()) {
            mostrarMensaje("Escribe un ID para buscar.");
            return;
        }

        Usuario usuario;
        try {
            usuario = usuarioService.buscarUsuarioPorId(Integer.parseInt(busqueda));
        } catch (NumberFormatException ex) {
            mostrarMensaje("El ID debe ser numérico.");
            return;
        }

        if (usuario == null) {
            mostrarMensaje("No se encontró el usuario.");
            return;
        }

        mostrarEnFormulario(usuario);
    }

    private void listarUsuarios() {
        List<String> usuarios = usuarioService.obtenerUsuariosRegistrados();
        if (usuarios.isEmpty()) {
            areaResultado.append("No hay usuarios registrados.\n");
            return;
        }

        areaResultado.append("USUARIOS REGISTRADOS\n");
        for (String usuario : usuarios) {
            areaResultado.append(usuario + "\n");
        }
        areaResultado.append("---------------------------------------------\n");
    }

    private void mostrarEnFormulario(Usuario usuario) {
        txtId.setText(String.valueOf(usuario.getId()));
        txtNombreCompleto.setText(usuario.getNombreCompleto());
        txtNombreUsuario.setText(usuario.getNombreUsuario());
        txtContrasena.setText(usuario.getContrasena());
        cmbRol.setSelectedItem(usuario.getRol());
        cmbEstado.setSelectedItem(usuario.getEstado());
        txtCorreo.setText(usuario.getCorreo());
        txtTelefono.setText(usuario.getTelefono());
        txtFechaAlta.setText(usuario.getFechaAlta());
        txtBuscarId.setText(String.valueOf(usuario.getId()));

        areaResultado.append("Usuario encontrado\n");
        areaResultado.append(resumenUsuario(usuario));
        areaResultado.append("---------------------------------------------\n");
    }

    private String resumenUsuario(Usuario usuario) {
        return "ID: " + usuario.getId() + "\n"
                + "Nombre completo: " + usuario.getNombreCompleto() + "\n"
                + "Usuario: " + usuario.getNombreUsuario() + "\n"
                + "Rol: " + usuario.getRol() + "\n"
                + "Estado: " + usuario.getEstado() + "\n"
                + "Correo: " + usuario.getCorreo() + "\n"
                + "Teléfono: " + usuario.getTelefono() + "\n"
                + "Fecha alta: " + usuario.getFechaAlta() + "\n";
    }

    private void limpiarCampos() {
        limpiarCampos(true);
    }

    private void limpiarCampos(boolean limpiarResultado) {
        txtNombreCompleto.setText("");
        txtNombreUsuario.setText("");
        txtContrasena.setText("");
        cmbRol.setSelectedIndex(0);
        cmbEstado.setSelectedIndex(0);
        txtCorreo.setText("");
        txtTelefono.setText("");
        txtFechaAlta.setText(LocalDate.now().toString());
        txtBuscarId.setText("");
        if (limpiarResultado) {
            areaResultado.setText("");
        }
        cargarSiguienteId();
    }

    private void cargarSiguienteId() {
        txtId.setText(String.valueOf(usuarioService.obtenerSiguienteId()));
    }

    private void aplicarFuente(java.awt.Component componente, Font fuente) {
        if (componente instanceof javax.swing.JComponent jComponent) {
            jComponent.setFont(fuente);
        }
    }

    private void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }
}