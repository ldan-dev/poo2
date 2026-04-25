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

public class VentanaViaje extends JPanel {

    private final ViajeService viajeService;
    private final Validador validador;
    private final ArchivoService archivoService;
    private final OperadorService operadorService;

    private JTextField txtId;
    private JTextField txtFecha;
    private JTextField txtOrigen;
    private JTextField txtDestino;
    private JComboBox<String> cmbOperador;
    private JComboBox<String> cmbVehiculo;
    private JTextField txtDistancia;
    private JTextField txtTarifa;
    private JTextField txtBuscarId;
    private JTextArea areaResultado;

    private static final String PLACEHOLDER_OPERADOR = "Seleccione un operador";
    private static final String PLACEHOLDER_VEHICULO = "Seleccione un vehículo";

    public VentanaViaje() {
        this.viajeService = new ViajeService();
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
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Datos del viaje"));

        txtId = new JTextField();
        txtId.setEditable(false);
        txtFecha = new JTextField(LocalDate.now().toString());
        txtOrigen = new JTextField();
        txtDestino = new JTextField();
        cmbOperador = new JComboBox<>();
        cmbVehiculo = new JComboBox<>();
        txtDistancia = new JTextField();
        txtTarifa = new JTextField();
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
        txtOrigen.setFont(fuente);
        txtDestino.setFont(fuente);
        cmbOperador.setFont(fuente);
        cmbVehiculo.setFont(fuente);
        txtDistancia.setFont(fuente);
        txtTarifa.setFont(fuente);
        txtBuscarId.setFont(fuente);

        panelFormulario.add(new JLabel("ID:"));
        panelFormulario.add(txtId);
        panelFormulario.add(new JLabel("Fecha (YYYY-MM-DD):"));
        panelFormulario.add(txtFecha);
        panelFormulario.add(new JLabel("Origen:"));
        panelFormulario.add(txtOrigen);
        panelFormulario.add(new JLabel("Destino:"));
        panelFormulario.add(txtDestino);
        panelFormulario.add(new JLabel("Operador:"));
        panelFormulario.add(cmbOperador);
        panelFormulario.add(new JLabel("Vehículo:"));
        panelFormulario.add(cmbVehiculo);
        panelFormulario.add(new JLabel("Distancia (km):"));
        panelFormulario.add(txtDistancia);
        panelFormulario.add(new JLabel("Tarifa por km:"));
        panelFormulario.add(txtTarifa);

        JPanel panelAcciones = new JPanel(new GridLayout(2, 3, 10, 10));
        panelAcciones.add(btnGuardar);
        panelAcciones.add(btnBuscar);
        panelAcciones.add(btnVerTodos);
        panelAcciones.add(btnActualizar);
        panelAcciones.add(btnBorrar);
        panelAcciones.add(btnLimpiar);

        JPanel panelBuscador = new JPanel(new GridLayout(1, 2, 10, 10));
        panelBuscador.setBorder(BorderFactory.createTitledBorder("Buscar viaje"));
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

        btnGuardar.addActionListener(e -> guardarViaje());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnBuscar.addActionListener(e -> buscarViaje());
        btnVerTodos.addActionListener(e -> verTodos());
        btnActualizar.addActionListener(e -> actualizarViaje());
        btnBorrar.addActionListener(e -> borrarViaje());
    }

    private void cargarListas() {
        cmbOperador.removeAllItems();
        cmbOperador.addItem(PLACEHOLDER_OPERADOR);
        for (String operador : operadorService.obtenerOperadoresRegistrados()) {
            cmbOperador.addItem(operador);
        }
        cmbOperador.setSelectedIndex(0);

        cmbVehiculo.removeAllItems();
        cmbVehiculo.addItem(PLACEHOLDER_VEHICULO);
        for (String vehiculo : archivoService.obtenerVehiculosRegistrados()) {
            cmbVehiculo.addItem(vehiculo);
        }
        cmbVehiculo.setSelectedIndex(0);
    }

    private void guardarViaje() {
        String fecha = txtFecha.getText().trim();
        String origen = txtOrigen.getText().trim();
        String destino = txtDestino.getText().trim();
        String operador = cmbOperador.getSelectedItem() != null ? cmbOperador.getSelectedItem().toString() : "";
        String vehiculo = cmbVehiculo.getSelectedItem() != null ? cmbVehiculo.getSelectedItem().toString() : "";
        String distanciaTexto = txtDistancia.getText().trim();
        String tarifaTexto = txtTarifa.getText().trim();

        if (validador.camposVacios(fecha, origen, destino, distanciaTexto, tarifaTexto)) {
            mostrarMensaje("Todos los campos son obligatorios.");
            return;
        }

        try {
            LocalDate.parse(fecha);
        } catch (DateTimeParseException ex) {
            mostrarMensaje("La fecha debe tener formato YYYY-MM-DD.");
            return;
        }

        if (!validador.esTextoValido(origen) || !validador.esTextoValido(destino)) {
            mostrarMensaje("Origen y destino no pueden estar vacíos.");
            return;
        }

        if (!ListaOpcionesUtil.seleccionValida(cmbOperador, PLACEHOLDER_OPERADOR) || !ListaOpcionesUtil.seleccionValida(cmbVehiculo, PLACEHOLDER_VEHICULO)) {
            mostrarMensaje("Debes seleccionar un operador y un vehículo registrados.");
            return;
        }

        if (!validador.esNumeroValido(distanciaTexto) || !validador.esNumeroValido(tarifaTexto)) {
            mostrarMensaje("Distancia y tarifa deben ser numéricas.");
            return;
        }

        double distancia = Double.parseDouble(distanciaTexto);
        double tarifa = Double.parseDouble(tarifaTexto);

        if (distancia <= 0 || tarifa <= 0) {
            mostrarMensaje("Distancia y tarifa deben ser mayores a 0.");
            return;
        }

        int id = viajeService.obtenerSiguienteId();
        txtId.setText(String.valueOf(id));
        Viaje viaje = new Viaje(id, fecha, origen, destino, operador, vehiculo, distancia, tarifa);

        try {
            viajeService.guardarViaje(viaje);
            areaResultado.append("Viaje guardado en Excel\n");
            areaResultado.append(resumenViaje(viaje));
            areaResultado.append("---------------------------------------------\n");
            mostrarMensaje(Constantes.MENSAJE_VIAJE_EXITO);
            limpiarCampos(false);
            cargarSiguienteId();
        } catch (IOException ex) {
            mostrarMensaje(Constantes.MENSAJE_VIAJE_ERROR + "\n" + ex.getMessage());
        }
    }

    private void buscarViaje() {
        String idTexto = txtBuscarId.getText().trim();
        if (idTexto.isEmpty()) {
            mostrarMensaje("Escribe un ID para buscar el viaje.");
            return;
        }

        try {
            Viaje viaje = viajeService.buscarViajePorId(Integer.parseInt(idTexto));
            if (viaje == null) {
                mostrarMensaje("No se encontró el viaje en el archivo Excel.");
                return;
            }

            mostrarViajeEnFormulario(viaje);
        } catch (NumberFormatException ex) {
            mostrarMensaje("El ID debe ser numérico.");
        }
    }

    private void verTodos() {
        List<Viaje> viajes = viajeService.obtenerTodosLosViajes();
        if (viajes.isEmpty()) {
            areaResultado.append("No hay viajes registrados.\n");
            return;
        }

        areaResultado.append("VIAJES REGISTRADOS\n");
        areaResultado.append("---------------------------------------------\n");
        for (Viaje viaje : viajes) {
            areaResultado.append(resumenViaje(viaje));
            areaResultado.append("---------------------------------------------\n");
        }
    }

    private void actualizarViaje() {
        Integer id = obtenerIdActivo();
        if (id == null) {
            mostrarMensaje("Primero busca un viaje por ID.");
            return;
        }

        String fecha = txtFecha.getText().trim();
        String origen = txtOrigen.getText().trim();
        String destino = txtDestino.getText().trim();
        String operador = cmbOperador.getSelectedItem() != null ? cmbOperador.getSelectedItem().toString() : "";
        String vehiculo = cmbVehiculo.getSelectedItem() != null ? cmbVehiculo.getSelectedItem().toString() : "";
        String distanciaTexto = txtDistancia.getText().trim();
        String tarifaTexto = txtTarifa.getText().trim();

        if (validador.camposVacios(fecha, origen, destino, distanciaTexto, tarifaTexto)) {
            mostrarMensaje("Todos los campos son obligatorios.");
            return;
        }

        try {
            LocalDate.parse(fecha);
        } catch (DateTimeParseException ex) {
            mostrarMensaje("La fecha debe tener formato YYYY-MM-DD.");
            return;
        }

        if (!validador.esTextoValido(origen) || !validador.esTextoValido(destino)) {
            mostrarMensaje("Origen y destino no pueden estar vacíos.");
            return;
        }

        if (!ListaOpcionesUtil.seleccionValida(cmbOperador, PLACEHOLDER_OPERADOR) || !ListaOpcionesUtil.seleccionValida(cmbVehiculo, PLACEHOLDER_VEHICULO)) {
            mostrarMensaje("Debes seleccionar un operador y un vehículo registrados.");
            return;
        }

        if (!validador.esNumeroValido(distanciaTexto) || !validador.esNumeroValido(tarifaTexto)) {
            mostrarMensaje("Distancia y tarifa deben ser numéricas.");
            return;
        }

        double distancia = Double.parseDouble(distanciaTexto);
        double tarifa = Double.parseDouble(tarifaTexto);

        if (distancia <= 0 || tarifa <= 0) {
            mostrarMensaje("Distancia y tarifa deben ser mayores a 0.");
            return;
        }

        Viaje viaje = new Viaje(id, fecha, origen, destino, operador, vehiculo, distancia, tarifa);

        try {
            if (!viajeService.actualizarViaje(viaje)) {
                mostrarMensaje("No se encontró el viaje para actualizar.");
                return;
            }

            areaResultado.append("Viaje actualizado\n");
            areaResultado.append(resumenViaje(viaje));
            areaResultado.append("---------------------------------------------\n");
            mostrarMensaje("Viaje actualizado correctamente.");
        } catch (IOException ex) {
            mostrarMensaje("Error al actualizar el viaje.\n" + ex.getMessage());
        }
    }

    private void borrarViaje() {
        Integer id = obtenerIdBusqueda();
        if (id == null) {
            id = obtenerIdActivo();
        }

        if (id == null) {
            mostrarMensaje("Escribe o carga un ID para borrar.");
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(this, "¿Seguro que deseas borrar el viaje #" + id + "?", "Confirmar borrado", JOptionPane.YES_NO_OPTION);
        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            if (!viajeService.eliminarViajePorId(id)) {
                mostrarMensaje("No se encontró el viaje para borrar.");
                return;
            }

            mostrarMensaje("Viaje borrado correctamente.");
            limpiarCampos();
        } catch (IOException ex) {
            mostrarMensaje("Error al borrar el viaje.\n" + ex.getMessage());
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

    private void mostrarViajeEnFormulario(Viaje viaje) {
        txtId.setText(String.valueOf(viaje.getId()));
        txtFecha.setText(viaje.getFecha());
        txtOrigen.setText(viaje.getOrigen());
        txtDestino.setText(viaje.getDestino());
        ListaOpcionesUtil.seleccionarOAgregar(cmbOperador, viaje.getOperador());
        ListaOpcionesUtil.seleccionarOAgregar(cmbVehiculo, viaje.getVehiculo());
        txtDistancia.setText(String.valueOf(viaje.getDistanciaKm()));
        txtTarifa.setText(String.valueOf(viaje.getTarifaPorKm()));
        txtBuscarId.setText(String.valueOf(viaje.getId()));

        areaResultado.append("Viaje encontrado\n");
        areaResultado.append(resumenViaje(viaje));
        areaResultado.append("---------------------------------------------\n");
    }

    private String resumenViaje(Viaje viaje) {
        return "ID: " + viaje.getId() + "\n"
                + "Fecha: " + viaje.getFecha() + "\n"
                + "Origen: " + viaje.getOrigen() + "\n"
                + "Destino: " + viaje.getDestino() + "\n"
                + "Operador: " + viaje.getOperador() + "\n"
                + "Vehículo: " + viaje.getVehiculo() + "\n"
                + "Distancia: " + String.format("%.2f", viaje.getDistanciaKm()) + " km\n"
                + "Tarifa por km: $" + String.format("%.2f", viaje.getTarifaPorKm()) + "\n"
                + "Costo total: $" + String.format("%.2f", viaje.calcularCostoTotal()) + "\n";
    }

    private void limpiarCampos() {
        limpiarCampos(true);
    }

    private void limpiarCampos(boolean limpiarResultado) {
        txtFecha.setEditable(true);
        txtOrigen.setEditable(true);
        txtDestino.setEditable(true);
        txtDistancia.setEditable(true);
        txtTarifa.setEditable(true);
        cmbOperador.setEnabled(true);
        cmbVehiculo.setEnabled(true);
        txtFecha.setText(LocalDate.now().toString());
        txtOrigen.setText("");
        txtDestino.setText("");
        cmbOperador.setSelectedIndex(0);
        cmbVehiculo.setSelectedIndex(0);
        txtDistancia.setText("");
        txtTarifa.setText("");
        txtBuscarId.setText("");
        txtId.setEditable(false);
        if (limpiarResultado) {
            areaResultado.setText("");
        }
        cargarSiguienteId();
        txtFecha.requestFocus();
    }

    private void cargarSiguienteId() {
        txtId.setText(String.valueOf(viajeService.obtenerSiguienteId()));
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