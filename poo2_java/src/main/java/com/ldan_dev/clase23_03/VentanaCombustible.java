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

public class VentanaCombustible extends JPanel {

    private final CombustibleService combustibleService;
    private final Validador validador;
    private final ArchivoService archivoService;
    private final OperadorService operadorService;

    private JTextField txtId;
    private JTextField txtFecha;
    private JComboBox<String> cmbVehiculo;
    private JComboBox<String> cmbOperador;
    private JComboBox<String> cmbTipo;
    private JTextField txtLitros;
    private JTextField txtPrecioLitro;
    private JTextField txtBuscarId;
    private JTextArea areaResultado;

    private static final String PLACEHOLDER_OPERADOR = "Seleccione un operador";
    private static final String PLACEHOLDER_VEHICULO = "Seleccione un vehículo";

    public VentanaCombustible() {
        this.combustibleService = new CombustibleService();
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

        JPanel panelFormulario = new JPanel(new GridLayout(7, 2, 12, 12));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Registro de combustible"));

        txtId = new JTextField();
        txtId.setEditable(false);
        txtFecha = new JTextField(LocalDate.now().toString());
        cmbVehiculo = new JComboBox<>();
        cmbOperador = new JComboBox<>();
        cmbTipo = new JComboBox<>(new String[] {
            Constantes.COMBUSTIBLE_GASOLINA,
            Constantes.COMBUSTIBLE_DIESEL,
            Constantes.COMBUSTIBLE_HIBRIDO
        });
        txtLitros = new JTextField();
        txtPrecioLitro = new JTextField();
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
        txtLitros.setFont(fuente);
        txtPrecioLitro.setFont(fuente);
        txtBuscarId.setFont(fuente);

        panelFormulario.add(new JLabel("ID:"));
        panelFormulario.add(txtId);
        panelFormulario.add(new JLabel("Fecha (YYYY-MM-DD):"));
        panelFormulario.add(txtFecha);
        panelFormulario.add(new JLabel("Vehículo:"));
        panelFormulario.add(cmbVehiculo);
        panelFormulario.add(new JLabel("Operador:"));
        panelFormulario.add(cmbOperador);
        panelFormulario.add(new JLabel("Tipo de combustible:"));
        panelFormulario.add(cmbTipo);
        panelFormulario.add(new JLabel("Litros:"));
        panelFormulario.add(txtLitros);
        panelFormulario.add(new JLabel("Precio por litro:"));
        panelFormulario.add(txtPrecioLitro);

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
        String litrosTexto = txtLitros.getText().trim();
        String precioTexto = txtPrecioLitro.getText().trim();

        if (validador.camposVacios(fecha, tipo, litrosTexto, precioTexto)) {
            mostrarMensaje("Todos los campos son obligatorios.");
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

        if (!validador.esNumeroValido(litrosTexto) || !validador.esNumeroValido(precioTexto)) {
            mostrarMensaje("Litros y precio por litro deben ser numéricos.");
            return;
        }

        double litros = Double.parseDouble(litrosTexto);
        double precioLitro = Double.parseDouble(precioTexto);

        if (litros <= 0 || precioLitro <= 0) {
            mostrarMensaje("Litros y precio por litro deben ser mayores a 0.");
            return;
        }

        int id = combustibleService.obtenerSiguienteId();
        txtId.setText(String.valueOf(id));
        Combustible combustible = new Combustible(id, fecha, vehiculo, operador, tipo, litros, precioLitro);

        try {
            combustibleService.guardarRegistro(combustible);
            areaResultado.append("Registro de combustible guardado\n");
            areaResultado.append(resumenCombustible(combustible));
            areaResultado.append("---------------------------------------------\n");
            mostrarMensaje(Constantes.MENSAJE_COMBUSTIBLE_EXITO);
            limpiarCampos(false);
            cargarSiguienteId();
        } catch (IOException ex) {
            mostrarMensaje(Constantes.MENSAJE_COMBUSTIBLE_ERROR + "\n" + ex.getMessage());
        }
    }

    private void buscarRegistro() {
        String idTexto = txtBuscarId.getText().trim();
        if (idTexto.isEmpty()) {
            mostrarMensaje("Escribe un ID para buscar el registro.");
            return;
        }

        try {
            Combustible combustible = combustibleService.buscarRegistroPorId(Integer.parseInt(idTexto));
            if (combustible == null) {
                mostrarMensaje("No se encontró el registro de combustible.");
                return;
            }

            mostrarEnFormulario(combustible);
        } catch (NumberFormatException ex) {
            mostrarMensaje("El ID debe ser numérico.");
        }
    }

    private void verTodos() {
        List<Combustible> registros = combustibleService.obtenerTodosLosRegistros();
        if (registros.isEmpty()) {
            areaResultado.append("No hay registros de combustible.\n");
            return;
        }

        areaResultado.append("REGISTROS DE COMBUSTIBLE\n");
        areaResultado.append("---------------------------------------------\n");
        for (Combustible registro : registros) {
            areaResultado.append(resumenCombustible(registro));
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
        String litrosTexto = txtLitros.getText().trim();
        String precioTexto = txtPrecioLitro.getText().trim();

        if (validador.camposVacios(fecha, tipo, litrosTexto, precioTexto)) {
            mostrarMensaje("Todos los campos son obligatorios.");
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

        if (!validador.esNumeroValido(litrosTexto) || !validador.esNumeroValido(precioTexto)) {
            mostrarMensaje("Litros y precio por litro deben ser numéricos.");
            return;
        }

        double litros = Double.parseDouble(litrosTexto);
        double precioLitro = Double.parseDouble(precioTexto);

        if (litros <= 0 || precioLitro <= 0) {
            mostrarMensaje("Litros y precio por litro deben ser mayores a 0.");
            return;
        }

        Combustible combustible = new Combustible(id, fecha, vehiculo, operador, tipo, litros, precioLitro);

        try {
            if (!combustibleService.actualizarRegistro(combustible)) {
                mostrarMensaje("No se encontró el registro para actualizar.");
                return;
            }

            areaResultado.append("Registro actualizado\n");
            areaResultado.append(resumenCombustible(combustible));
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
            if (!combustibleService.eliminarRegistroPorId(id)) {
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

    private void mostrarEnFormulario(Combustible combustible) {
        txtId.setText(String.valueOf(combustible.getId()));
        txtFecha.setText(combustible.getFecha());
        ListaOpcionesUtil.seleccionarOAgregar(cmbVehiculo, combustible.getVehiculo());
        ListaOpcionesUtil.seleccionarOAgregar(cmbOperador, combustible.getOperador());
        cmbTipo.setSelectedItem(combustible.getTipoCombustible());
        txtLitros.setText(String.valueOf(combustible.getLitros()));
        txtPrecioLitro.setText(String.valueOf(combustible.getPrecioLitro()));
        txtBuscarId.setText(String.valueOf(combustible.getId()));

        areaResultado.append("Registro encontrado\n");
        areaResultado.append(resumenCombustible(combustible));
        areaResultado.append("---------------------------------------------\n");
    }

    private String resumenCombustible(Combustible combustible) {
        return "ID: " + combustible.getId() + "\n"
                + "Fecha: " + combustible.getFecha() + "\n"
                + "Vehículo: " + combustible.getVehiculo() + "\n"
                + "Operador: " + combustible.getOperador() + "\n"
                + "Tipo: " + combustible.getTipoCombustible() + "\n"
                + "Litros: " + String.format("%.2f", combustible.getLitros()) + "\n"
                + "Precio por litro: $" + String.format("%.2f", combustible.getPrecioLitro()) + "\n"
                + "Total: $" + String.format("%.2f", combustible.calcularTotal()) + "\n";
    }

    private void limpiarCampos() {
        limpiarCampos(true);
    }

    private void limpiarCampos(boolean limpiarResultado) {
        txtFecha.setEditable(true);
        txtLitros.setEditable(true);
        txtPrecioLitro.setEditable(true);
        cmbVehiculo.setEnabled(true);
        cmbOperador.setEnabled(true);
        cmbTipo.setEnabled(true);
        txtFecha.setText(LocalDate.now().toString());
        cmbVehiculo.setSelectedIndex(0);
        cmbOperador.setSelectedIndex(0);
        cmbTipo.setSelectedIndex(0);
        txtLitros.setText("");
        txtPrecioLitro.setText("");
        txtBuscarId.setText("");
        txtId.setEditable(false);
        if (limpiarResultado) {
            areaResultado.setText("");
        }
        cargarSiguienteId();
        txtFecha.requestFocus();
    }

    private void cargarSiguienteId() {
        txtId.setText(String.valueOf(combustibleService.obtenerSiguienteId()));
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