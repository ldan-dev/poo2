package com.ldan_dev.clase23_03;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.IOException;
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
    private JComboBox<String> cmbCombustible;
    private JTextArea areaResultado;
    private JButton btnGuardar;
    private JButton btnLimpiar;
    private JButton btnVerOperador;

    private final ExcelService excelService;
    private final Validador validador;
    private final OperadorService operadorService;

    public VentanaRegistro() {
        this.excelService = new ExcelService();
        this.validador = new Validador();
        this.operadorService = new OperadorService();
        configurarVentana();
        inicializarComponentes();
        configurarEventos();
    }

    private void configurarVentana() {
        setTitle(Constantes.TITULO_VENTANA);
        setSize(Constantes.ANCHO_VENTANA, Constantes.ALTO_VENTANA);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
    }

    private void inicializarComponentes() {
        JPanel panelFormulario = new JPanel(new GridLayout(8, 2, 10, 10));
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        txtMarca = new JTextField();
        txtModelo = new JTextField();
        txtKilometraje = new JTextField();
        txtRendimiento = new JTextField();
        txtOperador = new JTextField();

        cmbCombustible = new JComboBox<>(new String[]{
            Constantes.COMBUSTIBLE_GASOLINA,
            Constantes.COMBUSTIBLE_DIESEL,
            Constantes.COMBUSTIBLE_HIBRIDO
        });

        btnGuardar = new JButton("Guardar en Excel");
        btnLimpiar = new JButton("Limpiar");
        btnVerOperador = new JButton("Ver operador");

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

        panelFormulario.add(btnGuardar);
        panelFormulario.add(btnLimpiar);

        panelFormulario.add(new JLabel("Consultar operador:"));
        panelFormulario.add(btnVerOperador);

        areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        areaResultado.setFont(new Font("Monospaced", Font.PLAIN, 13));
        areaResultado.setBorder(BorderFactory.createTitledBorder("Resultado"));

        add(panelFormulario, BorderLayout.NORTH);
        add(new JScrollPane(areaResultado), BorderLayout.CENTER);
    }

    private void configurarEventos() {
        btnGuardar.addActionListener(e -> guardarRegistro());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnVerOperador.addActionListener(e -> mostrarInformacionOperador());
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
            mostrarMensaje("Marca, modelo y operador deben contener al menos 2 caracteres.");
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

        Vehiculo vehiculo = new Vehiculo(marca, modelo, kilometraje, rendimiento, operador, combustible);

        try {
            excelService.guardarVehiculo(vehiculo);
            mostrarResultado(vehiculo);
            limpiarCampos();
            JOptionPane.showMessageDialog(this, Constantes.MENSAJE_EXITO);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, Constantes.MENSAJE_ERROR + "\n" + e.getMessage());
        }
    }

    private void mostrarInformacionOperador() {
        String nombreOperador = txtOperador.getText().trim();

        if (nombreOperador.isEmpty()) {
            mostrarMensaje("Debes escribir el nombre del operador para consultarlo.");
            return;
        }

        Operador operador = operadorService.buscarOperadorPorNombre(nombreOperador);

        if (operador != null) {
            VentanaOperador ventanaOperador = new VentanaOperador(operador);
            ventanaOperador.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(
                this,
                "No se encontró información del operador en el archivo Excel.",
                "Operador no encontrado",
                JOptionPane.ERROR_MESSAGE
            );
        }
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
        txtMarca.setText("");
        txtModelo.setText("");
        txtKilometraje.setText("");
        txtRendimiento.setText("");
        txtOperador.setText("");
        cmbCombustible.setSelectedIndex(0);
        txtMarca.requestFocus();
    }
}