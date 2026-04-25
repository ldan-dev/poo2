package com.ldan_dev.clase23_03;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.IOException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class VentanaRegistro extends JFrame {

    private JTextField txtMarca;
    private JTextField txtModelo;
    private JTextField txtKilometraje;
    private JTextField txtRendimiento;
    private JTextField txtOperador;
    private JTextField txtBuscarId;
    private JComboBox<String> cmbCombustible;
    private JTextArea areaResultado;
    private JTextField txtId;
    private JButton btnGuardar;
    private JButton btnBuscar;
    private JButton btnVerTodos;
    private JButton btnActualizar;
    private JButton btnBorrar;
    private JButton btnLimpiar;

    private final ArchivoService archivoService;
    private final Validador validador;

    public VentanaRegistro() {
        this.archivoService = new ArchivoService();
        this.validador = new Validador();
        configurarVentana();
        inicializarComponentes();
        configurarEventos();
        cargarSiguienteId();
    }

    private void configurarVentana() {
        setTitle(Constantes.TITULO_VENTANA);
        setSize(Constantes.ANCHO_VENTANA, Constantes.ALTO_VENTANA);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
    }

    private void inicializarComponentes() {
        JPanel panelFormulario = new JPanel(new GridLayout(9, 2, 10, 10));
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        txtId = new JTextField();
        txtId.setEditable(false);
        txtMarca = new JTextField();
        txtModelo = new JTextField();
        txtKilometraje = new JTextField();
        txtRendimiento = new JTextField();
        txtOperador = new JTextField();
        txtBuscarId = new JTextField();

        cmbCombustible = new JComboBox<>(new String[]{
            Constantes.COMBUSTIBLE_GASOLINA,
            Constantes.COMBUSTIBLE_DIESEL,
            Constantes.COMBUSTIBLE_HIBRIDO
        });

        btnGuardar = new JButton("Guardar en Excel");
        btnBuscar = new JButton("Buscar");
        btnVerTodos = new JButton("Ver todos");
        btnActualizar = new JButton("Actualizar");
        btnBorrar = new JButton("Borrar por ID");
        btnLimpiar = new JButton("Limpiar");

        Font fuente = new Font("SansSerif", Font.PLAIN, 18);
        txtId.setFont(fuente);
        txtMarca.setFont(fuente);
        txtModelo.setFont(fuente);
        txtKilometraje.setFont(fuente);
        txtRendimiento.setFont(fuente);
        txtOperador.setFont(fuente);
        txtBuscarId.setFont(fuente);
        cmbCombustible.setFont(fuente);
        btnGuardar.setFont(fuente);
        btnBuscar.setFont(fuente);
        btnVerTodos.setFont(fuente);
        btnActualizar.setFont(fuente);
        btnBorrar.setFont(fuente);
        btnLimpiar.setFont(fuente);

        panelFormulario.add(new JLabel("ID:"));
        panelFormulario.add(txtId);

        panelFormulario.add(new JLabel("Marca:"));
        panelFormulario.add(txtMarca);

        panelFormulario.add(new JLabel("Modelo del auto:"));
        panelFormulario.add(txtModelo);

        panelFormulario.add(new JLabel("Kilometraje:"));
        panelFormulario.add(txtKilometraje);

        panelFormulario.add(new JLabel("Rendimiento (km/l):"));
        panelFormulario.add(txtRendimiento);

        panelFormulario.add(new JLabel("Persona que lo opera:"));
        panelFormulario.add(txtOperador);

        panelFormulario.add(new JLabel("Combustible:"));
        panelFormulario.add(cmbCombustible);

        panelFormulario.add(new JLabel("Buscar o borrar ID:"));
        panelFormulario.add(txtBuscarId);

        JPanel panelAcciones = new JPanel(new GridLayout(2, 3, 10, 10));
        panelAcciones.add(btnGuardar);
        panelAcciones.add(btnBuscar);
        panelAcciones.add(btnVerTodos);
        panelAcciones.add(btnActualizar);
        panelAcciones.add(btnBorrar);
        panelAcciones.add(btnLimpiar);

        areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        areaResultado.setFont(new Font("Monospaced", Font.PLAIN, 22));
        areaResultado.setBorder(BorderFactory.createTitledBorder("Resultado"));

        JPanel panelSuperior = new JPanel(new BorderLayout(10, 10));
        panelSuperior.add(panelFormulario, BorderLayout.NORTH);
        panelSuperior.add(panelAcciones, BorderLayout.SOUTH);

        JPanel panelInferior = new JPanel(new BorderLayout(10, 10));
        panelInferior.add(new JScrollPane(areaResultado), BorderLayout.CENTER);

        JPanel panelBuscador = new JPanel(new GridLayout(1, 2, 10, 10));
        panelBuscador.add(new JLabel("ID a buscar o borrar:"));
        panelBuscador.add(txtBuscarId);
        panelInferior.add(panelBuscador, BorderLayout.SOUTH);

        add(panelSuperior, BorderLayout.NORTH);
        add(panelInferior, BorderLayout.CENTER);
    }

    private void configurarEventos() {
        btnGuardar.addActionListener(e -> guardarRegistro());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnBuscar.addActionListener(e -> buscarRegistro());
        btnVerTodos.addActionListener(e -> verTodos());
        btnActualizar.addActionListener(e -> actualizarRegistro());
        btnBorrar.addActionListener(e -> borrarRegistro());
    }

    private void guardarRegistro() {
        String marca = txtMarca.getText().trim();
        String modelo = txtModelo.getText().trim();
        String kilometrajeTexto = txtKilometraje.getText().trim();
        String rendimientoTexto = txtRendimiento.getText().trim();
        String operador = txtOperador.getText().trim();
        String combustible = cmbCombustible.getSelectedItem().toString();

        if (validador.camposVacios(marca, modelo, kilometrajeTexto, rendimientoTexto, operador)) {
            mostrarMensaje("Todos los campos son obligatorios.");
            return;
        }

        if (!validador.esTextoValido(marca) || !validador.esTextoValido(modelo) || !validador.esTextoValido(operador)) {
            mostrarMensaje("Marca, modelo y operador no pueden estar vacíos.");
            return;
        }

        if (!validador.esNumeroValido(kilometrajeTexto) || !validador.esNumeroValido(rendimientoTexto)) {
            mostrarMensaje("Kilometraje y rendimiento deben ser valores numéricos.");
            return;
        }

        double kilometraje = Double.parseDouble(kilometrajeTexto);
        double rendimiento = Double.parseDouble(rendimientoTexto);

        if (!validador.esKilometrajeValido(kilometraje) || !validador.esRendimientoValido(rendimiento)) {
            mostrarMensaje("Verifica que kilometraje sea mayor o igual a 0 y rendimiento mayor a 0.");
            return;
        }

        int id = archivoService.obtenerSiguienteIdVehiculo();
        txtId.setText(String.valueOf(id));
        Vehiculo vehiculo = new Vehiculo(id, marca, modelo, "", kilometraje, rendimiento, operador, combustible);

        try {
            archivoService.guardarVehiculo(vehiculo);
            mostrarResultado(vehiculo);
            limpiarCampos();
            JOptionPane.showMessageDialog(this, Constantes.MENSAJE_EXITO);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, Constantes.MENSAJE_ERROR + "\n" + e.getMessage());
        }
    }

    private void buscarRegistro() {
        String idTexto = txtBuscarId.getText().trim();
        if (idTexto.isEmpty()) {
            mostrarMensaje("Escribe un ID para buscar.");
            return;
        }

        try {
            Vehiculo vehiculo = archivoService.buscarVehiculoPorId(Integer.parseInt(idTexto));
            if (vehiculo == null) {
                mostrarMensaje("No se encontró el vehículo.");
                return;
            }

            mostrarEnFormulario(vehiculo);
        } catch (NumberFormatException ex) {
            mostrarMensaje("El ID debe ser numérico.");
        }
    }

    private void verTodos() {
        List<Vehiculo> vehiculos = archivoService.obtenerTodosLosVehiculos();
        if (vehiculos.isEmpty()) {
            areaResultado.append("No hay vehículos registrados.\n");
            return;
        }

        areaResultado.append("VEHÍCULOS REGISTRADOS\n");
        areaResultado.append("---------------------------------------------\n");
        for (Vehiculo vehiculo : vehiculos) {
            areaResultado.append(vehiculo.mostrarResumen(true) + "\n");
            areaResultado.append("Combustible: " + vehiculo.getCombustible() + "\n");
            areaResultado.append("---------------------------------------------\n");
        }
    }

    private void actualizarRegistro() {
        Integer id = obtenerIdActivo();
        if (id == null) {
            mostrarMensaje("Primero busca un vehículo por ID.");
            return;
        }

        String marca = txtMarca.getText().trim();
        String modelo = txtModelo.getText().trim();
        String kilometrajeTexto = txtKilometraje.getText().trim();
        String rendimientoTexto = txtRendimiento.getText().trim();
        String operador = txtOperador.getText().trim();
        String combustible = cmbCombustible.getSelectedItem().toString();

        if (validador.camposVacios(marca, modelo, kilometrajeTexto, rendimientoTexto, operador)) {
            mostrarMensaje("Todos los campos son obligatorios.");
            return;
        }

        if (!validador.esNumeroValido(kilometrajeTexto) || !validador.esNumeroValido(rendimientoTexto)) {
            mostrarMensaje("Kilometraje y rendimiento deben ser valores numéricos.");
            return;
        }

        double kilometraje = Double.parseDouble(kilometrajeTexto);
        double rendimiento = Double.parseDouble(rendimientoTexto);

        if (!validador.esKilometrajeValido(kilometraje) || !validador.esRendimientoValido(rendimiento)) {
            mostrarMensaje("Verifica que kilometraje sea mayor o igual a 0 y rendimiento mayor a 0.");
            return;
        }

        Vehiculo vehiculo = new Vehiculo(id, marca, modelo, "", kilometraje, rendimiento, operador, combustible);

        try {
            if (!archivoService.actualizarVehiculo(vehiculo)) {
                mostrarMensaje("No se encontró el vehículo para actualizar.");
                return;
            }

            mostrarResultado(vehiculo);
            JOptionPane.showMessageDialog(this, "Vehículo actualizado correctamente.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, Constantes.MENSAJE_ERROR + "\n" + e.getMessage());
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

        int confirmacion = JOptionPane.showConfirmDialog(this, "¿Seguro que deseas borrar el vehículo #" + id + "?", "Confirmar borrado", JOptionPane.YES_NO_OPTION);
        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            if (!archivoService.eliminarVehiculoPorId(id)) {
                mostrarMensaje("No se encontró el vehículo para borrar.");
                return;
            }

            mostrarMensaje("Vehículo borrado correctamente.");
            limpiarCampos();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, Constantes.MENSAJE_ERROR + "\n" + e.getMessage());
        }
    }

    private void mostrarEnFormulario(Vehiculo vehiculo) {
        txtId.setText(String.valueOf(vehiculo.getId()));
        txtMarca.setText(vehiculo.getMarca());
        txtModelo.setText(vehiculo.getModelo());
        txtKilometraje.setText(String.valueOf(vehiculo.getKilometraje()));
        txtRendimiento.setText(String.valueOf(vehiculo.getRendimientoKmLitro()));
        txtOperador.setText(vehiculo.getOperador());
        cmbCombustible.setSelectedItem(vehiculo.getCombustible());
        txtBuscarId.setText(String.valueOf(vehiculo.getId()));

        areaResultado.append("Vehículo encontrado\n");
        areaResultado.append(vehiculo.mostrarResumen(true) + "\n");
        areaResultado.append("---------------------------------------------\n");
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

    private void cargarSiguienteId() {
        txtId.setText(String.valueOf(archivoService.obtenerSiguienteIdVehiculo()));
    }

    private void mostrarResultado(Vehiculo vehiculo) {
        areaResultado.append("Registro almacenado\n");
        areaResultado.append(vehiculo.mostrarResumen(true) + "\n");
        areaResultado.append("Combustible: " + vehiculo.getCombustible() + "\n");
        areaResultado.append("Costo estimado con $24.50/l: $" +
                String.format("%.2f", vehiculo.calcularCostoCombustible(24.50)) + "\n");
        areaResultado.append("---------------------------------------------\n");
    }

    private void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    private void limpiarCampos() {
        cargarSiguienteId();
        txtMarca.setEditable(true);
        txtModelo.setEditable(true);
        txtKilometraje.setEditable(true);
        txtRendimiento.setEditable(true);
        txtOperador.setEditable(true);
        txtMarca.setText("");
        txtModelo.setText("");
        txtKilometraje.setText("");
        txtRendimiento.setText("");
        txtOperador.setText("");
        cmbCombustible.setSelectedIndex(0);
        txtBuscarId.setText("");
        areaResultado.setText("");
        txtMarca.requestFocus();
    }
}