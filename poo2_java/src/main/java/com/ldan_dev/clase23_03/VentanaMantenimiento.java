package com.ldan_dev.clase23_03;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class VentanaMantenimiento extends JPanel {

    private final MantenimientoService mantenimientoService;
    private final Validador validador;
    private final ArchivoService archivoService;
    private final OperadorService operadorService;

    private JTextField txtId;
    private JTextField txtFecha;
    private JComboBox<String> cmbVehiculo;
    private JComboBox<String> cmbOperador;
    private JComboBox<String> cmbTipo;
    private JTextField txtKilometraje;
    private JTextField txtCosto;
    private JTextField txtObservaciones;
    private JTextField txtBuscarId;
    private JTextArea areaResultado;

    private static final String PLACEHOLDER_OPERADOR = "Seleccione un operador";
    private static final String PLACEHOLDER_VEHICULO = "Seleccione un vehículo";

    public VentanaMantenimiento() {
        this.mantenimientoService = new MantenimientoService();
        this.validador = new Validador();
        this.archivoService = new ArchivoService();
        this.operadorService = new OperadorService();
        inicializarComponentes();
        cargarListas();
        cargarSiguienteId();
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout(18, 18));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel panelFormulario = new JPanel(new GridLayout(8, 2, 12, 12));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Registro de mantenimiento"));

        txtId = new JTextField();
        txtId.setEditable(false);
        txtFecha = new JTextField(LocalDate.now().toString());
        cmbVehiculo = new JComboBox<>();
        cmbOperador = new JComboBox<>();
        cmbTipo = new JComboBox<>(new String[] {"Preventivo", "Correctivo", "Inspección"});
        txtKilometraje = new JTextField();
        txtCosto = new JTextField();
        txtObservaciones = new JTextField();
        txtBuscarId = new JTextField();

        JButton btnGuardar = new JButton("Guardar en Excel");
        JButton btnBuscar = new JButton("Buscar");
        JButton btnVerTodos = new JButton("Ver todos");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnBorrar = new JButton("Borrar por ID");
        JButton btnLimpiar = new JButton("Limpiar");

        Font fuente = new Font("SansSerif", Font.PLAIN, 18);
        aplicarFuente(panelFormulario, fuente);
        aplicarFuente(btnGuardar, fuente);
        aplicarFuente(btnBuscar, fuente);
        aplicarFuente(btnVerTodos, fuente);
        aplicarFuente(btnActualizar, fuente);
        aplicarFuente(btnBorrar, fuente);
        aplicarFuente(btnLimpiar, fuente);
        txtId.setFont(fuente);
        txtFecha.setFont(fuente);
        cmbVehiculo.setFont(fuente);
        cmbOperador.setFont(fuente);
        cmbTipo.setFont(fuente);
        txtKilometraje.setFont(fuente);
        txtCosto.setFont(fuente);
        txtObservaciones.setFont(fuente);
        txtBuscarId.setFont(fuente);

        panelFormulario.add(new JLabel("ID:"));
        panelFormulario.add(txtId);
        panelFormulario.add(new JLabel("Fecha (YYYY-MM-DD):"));
        panelFormulario.add(txtFecha);
        panelFormulario.add(new JLabel("Vehículo:"));
        panelFormulario.add(cmbVehiculo);
        panelFormulario.add(new JLabel("Operador:"));
        panelFormulario.add(cmbOperador);
        panelFormulario.add(new JLabel("Tipo:"));
        panelFormulario.add(cmbTipo);
        panelFormulario.add(new JLabel("Kilometraje:"));
        panelFormulario.add(txtKilometraje);
        panelFormulario.add(new JLabel("Costo:"));
        panelFormulario.add(txtCosto);
        panelFormulario.add(new JLabel("Observaciones:"));
        panelFormulario.add(txtObservaciones);

        JPanel panelAcciones = new JPanel(new GridLayout(2, 3, 10, 10));
        panelAcciones.add(btnGuardar);
        panelAcciones.add(btnBuscar);
        panelAcciones.add(btnVerTodos);
        panelAcciones.add(btnActualizar);
        panelAcciones.add(btnBorrar);
        panelAcciones.add(btnLimpiar);

        JPanel panelBuscador = new JPanel(new GridLayout(1, 2, 10, 10));
        panelBuscador.setBorder(BorderFactory.createTitledBorder("Buscar registro"));
        panelBuscador.add(new JLabel("ID a buscar o borrar:"));
        panelBuscador.add(txtBuscarId);

        areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        areaResultado.setFont(new Font("Monospaced", Font.PLAIN, 22));
        areaResultado.setBorder(BorderFactory.createTitledBorder("Resultado"));

        JPanel contenedor = new JPanel(new BorderLayout(12, 12));
        contenedor.add(panelFormulario, BorderLayout.NORTH);
        contenedor.add(new JScrollPane(areaResultado), BorderLayout.CENTER);

        JPanel panelInferior = new JPanel(new GridLayout(2, 1, 10, 10));
        panelInferior.add(panelAcciones);
        panelInferior.add(panelBuscador);
        contenedor.add(panelInferior, BorderLayout.SOUTH);

        add(contenedor, BorderLayout.CENTER);

        btnGuardar.addActionListener(e -> guardarRegistro());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnBuscar.addActionListener(e -> buscarRegistro());
        btnVerTodos.addActionListener(e -> verTodos());
        btnActualizar.addActionListener(e -> actualizarRegistro());
        btnBorrar.addActionListener(e -> borrarRegistro());
    }

    private void cargarListas() {
        cmbVehiculo.removeAllItems();
        cmbVehiculo.addItem(PLACEHOLDER_VEHICULO);
        for (String vehiculo : archivoService.obtenerVehiculosRegistrados()) {
            cmbVehiculo.addItem(vehiculo);
        }
        cmbVehiculo.setSelectedIndex(0);

        cmbOperador.removeAllItems();
        cmbOperador.addItem(PLACEHOLDER_OPERADOR);
        for (String operador : operadorService.obtenerOperadoresRegistrados()) {
            cmbOperador.addItem(operador);
        }
        cmbOperador.setSelectedIndex(0);
    }

    private void guardarRegistro() {
        String fecha = txtFecha.getText().trim();
        String vehiculo = cmbVehiculo.getSelectedItem() != null ? cmbVehiculo.getSelectedItem().toString() : "";
        String operador = cmbOperador.getSelectedItem() != null ? cmbOperador.getSelectedItem().toString() : "";
        String tipo = cmbTipo.getSelectedItem().toString();
        String kilometrajeTexto = txtKilometraje.getText().trim();
        String costoTexto = txtCosto.getText().trim();
        String observaciones = txtObservaciones.getText().trim();

        if (validador.camposVacios(fecha, tipo, kilometrajeTexto, costoTexto)) {
            mostrarMensaje("Todos los campos obligatorios deben llenarse.");
            return;
        }

        try {
            LocalDate.parse(fecha);
        } catch (DateTimeParseException ex) {
            mostrarMensaje("La fecha debe tener formato YYYY-MM-DD.");
            return;
        }

        if (!ListaOpcionesUtil.seleccionValida(cmbVehiculo, PLACEHOLDER_VEHICULO) || !ListaOpcionesUtil.seleccionValida(cmbOperador, PLACEHOLDER_OPERADOR)) {
            mostrarMensaje("Debes seleccionar un vehículo y un operador registrados.");
            return;
        }

        if (!validador.esNumeroValido(kilometrajeTexto) || !validador.esNumeroValido(costoTexto)) {
            mostrarMensaje("Kilometraje y costo deben ser numéricos.");
            return;
        }

        double kilometraje = Double.parseDouble(kilometrajeTexto);
        double costo = Double.parseDouble(costoTexto);

        if (kilometraje < 0 || costo <= 0) {
            mostrarMensaje("Kilometraje debe ser mayor o igual a 0 y costo mayor a 0.");
            return;
        }

        int id = mantenimientoService.obtenerSiguienteId();
        txtId.setText(String.valueOf(id));
        Mantenimiento mantenimiento = new Mantenimiento(id, fecha, vehiculo, operador, tipo, kilometraje, costo, observaciones);

        try {
            mantenimientoService.guardarRegistro(mantenimiento);
            areaResultado.append("Mantenimiento guardado en Excel\n");
            areaResultado.append(resumenMantenimiento(mantenimiento));
            areaResultado.append("---------------------------------------------\n");
            mostrarMensaje(Constantes.MENSAJE_MANTENIMIENTO_EXITO);
            limpiarCampos(false);
            cargarSiguienteId();
        } catch (IOException ex) {
            mostrarMensaje(Constantes.MENSAJE_MANTENIMIENTO_ERROR + "\n" + ex.getMessage());
        }
    }

    private void buscarRegistro() {
        String idTexto = txtBuscarId.getText().trim();
        if (idTexto.isEmpty()) {
            mostrarMensaje("Escribe un ID para buscar el registro.");
            return;
        }

        try {
            Mantenimiento mantenimiento = mantenimientoService.buscarRegistroPorId(Integer.parseInt(idTexto));
            if (mantenimiento == null) {
                mostrarMensaje("No se encontró el registro de mantenimiento.");
                return;
            }

            mostrarEnFormulario(mantenimiento);
        } catch (NumberFormatException ex) {
            mostrarMensaje("El ID debe ser numérico.");
        }
    }

    private void verTodos() {
        List<Mantenimiento> registros = mantenimientoService.obtenerTodosLosRegistros();
        if (registros.isEmpty()) {
            areaResultado.append("No hay registros de mantenimiento.\n");
            return;
        }

        areaResultado.append("REGISTROS DE MANTENIMIENTO\n");
        areaResultado.append("---------------------------------------------\n");
        for (Mantenimiento registro : registros) {
            areaResultado.append(resumenMantenimiento(registro));
            areaResultado.append("---------------------------------------------\n");
        }
    }

    private void actualizarRegistro() {
        Integer id = obtenerIdActivo();
        if (id == null) {
            mostrarMensaje("Primero busca un registro por ID.");
            return;
        }

        String fecha = txtFecha.getText().trim();
        String vehiculo = cmbVehiculo.getSelectedItem() != null ? cmbVehiculo.getSelectedItem().toString() : "";
        String operador = cmbOperador.getSelectedItem() != null ? cmbOperador.getSelectedItem().toString() : "";
        String tipo = cmbTipo.getSelectedItem().toString();
        String kilometrajeTexto = txtKilometraje.getText().trim();
        String costoTexto = txtCosto.getText().trim();
        String observaciones = txtObservaciones.getText().trim();

        if (validador.camposVacios(fecha, tipo, kilometrajeTexto, costoTexto)) {
            mostrarMensaje("Todos los campos obligatorios deben llenarse.");
            return;
        }

        try {
            LocalDate.parse(fecha);
        } catch (DateTimeParseException ex) {
            mostrarMensaje("La fecha debe tener formato YYYY-MM-DD.");
            return;
        }

        if (!ListaOpcionesUtil.seleccionValida(cmbVehiculo, PLACEHOLDER_VEHICULO) || !ListaOpcionesUtil.seleccionValida(cmbOperador, PLACEHOLDER_OPERADOR)) {
            mostrarMensaje("Debes seleccionar un vehículo y un operador registrados.");
            return;
        }

        if (!validador.esNumeroValido(kilometrajeTexto) || !validador.esNumeroValido(costoTexto)) {
            mostrarMensaje("Kilometraje y costo deben ser numéricos.");
            return;
        }

        double kilometraje = Double.parseDouble(kilometrajeTexto);
        double costo = Double.parseDouble(costoTexto);

        if (kilometraje < 0 || costo <= 0) {
            mostrarMensaje("Kilometraje debe ser mayor o igual a 0 y costo mayor a 0.");
            return;
        }

        Mantenimiento mantenimiento = new Mantenimiento(id, fecha, vehiculo, operador, tipo, kilometraje, costo, observaciones);

        try {
            if (!mantenimientoService.actualizarRegistro(mantenimiento)) {
                mostrarMensaje("No se encontró el registro para actualizar.");
                return;
            }

            areaResultado.append("Registro actualizado\n");
            areaResultado.append(resumenMantenimiento(mantenimiento));
            areaResultado.append("---------------------------------------------\n");
            mostrarMensaje("Registro actualizado correctamente.");
        } catch (IOException ex) {
            mostrarMensaje("Error al actualizar el registro.\n" + ex.getMessage());
        }
    }

    private void borrarRegistro() {
        Integer id = obtenerIdBusqueda();
        if (id == null) {
            id = obtenerIdActivo();
        }

        if (id == null) {
            mostrarMensaje("Escribe o carga un ID para borrar.");
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(this, "¿Seguro que deseas borrar el registro #" + id + "?", "Confirmar borrado", JOptionPane.YES_NO_OPTION);
        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            if (!mantenimientoService.eliminarRegistroPorId(id)) {
                mostrarMensaje("No se encontró el registro para borrar.");
                return;
            }

            mostrarMensaje("Registro borrado correctamente.");
            limpiarCampos();
        } catch (IOException ex) {
            mostrarMensaje("Error al borrar el registro.\n" + ex.getMessage());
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

    private void mostrarEnFormulario(Mantenimiento mantenimiento) {
        txtId.setText(String.valueOf(mantenimiento.getId()));
        txtFecha.setText(mantenimiento.getFecha());
        ListaOpcionesUtil.seleccionarOAgregar(cmbVehiculo, mantenimiento.getVehiculo());
        ListaOpcionesUtil.seleccionarOAgregar(cmbOperador, mantenimiento.getOperador());
        cmbTipo.setSelectedItem(mantenimiento.getTipoMantenimiento());
        txtKilometraje.setText(String.valueOf(mantenimiento.getKilometraje()));
        txtCosto.setText(String.valueOf(mantenimiento.getCosto()));
        txtObservaciones.setText(mantenimiento.getObservaciones());
        txtBuscarId.setText(String.valueOf(mantenimiento.getId()));

        areaResultado.append("Registro encontrado\n");
        areaResultado.append(resumenMantenimiento(mantenimiento));
        areaResultado.append("---------------------------------------------\n");
    }

    private String resumenMantenimiento(Mantenimiento mantenimiento) {
        return "ID: " + mantenimiento.getId() + "\n"
                + "Fecha: " + mantenimiento.getFecha() + "\n"
                + "Vehículo: " + mantenimiento.getVehiculo() + "\n"
                + "Operador: " + mantenimiento.getOperador() + "\n"
                + "Tipo: " + mantenimiento.getTipoMantenimiento() + "\n"
                + "Kilometraje: " + String.format("%.2f", mantenimiento.getKilometraje()) + "\n"
                + "Costo: $" + String.format("%.2f", mantenimiento.getCosto()) + "\n"
                + "Observaciones: " + (mantenimiento.getObservaciones() != null ? mantenimiento.getObservaciones() : "") + "\n";
    }

    private void limpiarCampos() {
        limpiarCampos(true);
    }

    private void limpiarCampos(boolean limpiarResultado) {
        txtFecha.setEditable(true);
        txtKilometraje.setEditable(true);
        txtCosto.setEditable(true);
        txtObservaciones.setEditable(true);
        cmbVehiculo.setEnabled(true);
        cmbOperador.setEnabled(true);
        cmbTipo.setEnabled(true);
        txtFecha.setText(LocalDate.now().toString());
        cmbVehiculo.setSelectedIndex(0);
        cmbOperador.setSelectedIndex(0);
        cmbTipo.setSelectedIndex(0);
        txtKilometraje.setText("");
        txtCosto.setText("");
        txtObservaciones.setText("");
        txtBuscarId.setText("");
        txtId.setEditable(false);
        if (limpiarResultado) {
            areaResultado.setText("");
        }
        cargarSiguienteId();
        txtFecha.requestFocus();
    }

    private void cargarSiguienteId() {
        txtId.setText(String.valueOf(mantenimientoService.obtenerSiguienteId()));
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