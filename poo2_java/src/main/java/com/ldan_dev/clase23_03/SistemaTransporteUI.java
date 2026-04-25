/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.ldan_dev.clase23_03;
 
import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
 
public class SistemaTransporteUI extends JFrame {
 
    private final JPanel panelContenido;
    private final ArrayList<Vehiculo> listaVehiculos = new ArrayList<>();
 
    public SistemaTransporteUI() {
        setTitle("Sistema de Transporte");
        setSize(1540, 1150);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                confirmarSalida();
            }
        });
 
        //configuracion del panel lateral
        JPanel menu = new JPanel();
        menu.setLayout(new GridLayout(8, 1));
        menu.setBackground(new Color(40, 40, 40));
        menu.setPreferredSize(new Dimension(230, 0));
 
        String[] opciones = {
            "Vehículos", "Operadores", "Viajes",
            "Combustible", "Mantenimiento",
            "Reportes", "Usuarios", "Salir"
        };
 
        for (String op : opciones) {
            JButton btn = new JButton(op);
            btn.setForeground(Color.WHITE);
            btn.setBackground(new Color(60, 60, 60));
            btn.setFocusPainted(false);
            btn.setFont(new Font("SansSerif", Font.BOLD, 18));
 
            btn.addActionListener(e -> cargarVista(op));
            menu.add(btn);
        }
 
        // configuracion del panel principal
        panelContenido = new JPanel(new BorderLayout());
        panelContenido.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
 
        JLabel bienvenida = new JLabel("Bienvenido al Sistema", JLabel.CENTER);
        bienvenida.setFont(new Font("SansSerif", Font.BOLD, 34));
        panelContenido.add(bienvenida, BorderLayout.CENTER);
 
        add(menu, BorderLayout.WEST);
        add(panelContenido, BorderLayout.CENTER);
    }
 
    // cambio de visyaas
    private void cargarVista(String opcion) {
        if (opcion.equals("Salir")) {
            confirmarSalida();
            return;
        }

        panelContenido.removeAll();

        if (opcion.equals("Vehículos")) {
            mostrarModuloVehiculos();
        } else if (opcion.equals("Operadores")) {
            JPanel panelOperadores = new VentanaOperador();
            panelContenido.add(panelOperadores, BorderLayout.CENTER);
        } else if (opcion.equals("Viajes")) {
            JPanel panelViajes = new VentanaViaje();
            panelContenido.add(panelViajes, BorderLayout.CENTER);
        } else if (opcion.equals("Combustible")) {
            JPanel panelCombustible = new VentanaCombustible();
            panelContenido.add(panelCombustible, BorderLayout.CENTER);
        } else if (opcion.equals("Mantenimiento")) {
            JPanel panelMantenimiento = new VentanaMantenimiento();
            panelContenido.add(panelMantenimiento, BorderLayout.CENTER);
        } else if (opcion.equals("Reportes")) {
            JPanel panelReportes = new VentanaReportes();
            panelContenido.add(panelReportes, BorderLayout.CENTER);
        } else if (opcion.equals("Usuarios")) {
            JPanel panelUsuarios = new VentanaUsuarios();
            panelContenido.add(panelUsuarios, BorderLayout.CENTER);
        } else {
            JLabel label = new JLabel("Módulo: " + opcion, JLabel.CENTER);
            label.setFont(new Font("SansSerif", Font.BOLD, 22));
            panelContenido.add(label, BorderLayout.CENTER);
        }
 
        panelContenido.revalidate();
        panelContenido.repaint();
    }

    private void confirmarSalida() {
        int respuesta = JOptionPane.showConfirmDialog(
            this,
            "¿Seguro que deseas salir del sistema?",
            "Confirmar salida",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );

        if (respuesta == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
 
    // modulo de vehiculos
    private void mostrarModuloVehiculos() {
        JPanel panelFormulario = new JPanel(new GridLayout(8, 2, 10, 10));
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField txtMarca = new JTextField();
        JTextField txtModelo = new JTextField();
        JTextField txtKilometraje = new JTextField();
        JTextField txtRendimiento = new JTextField();
        JComboBox<String> cmbOperador = new JComboBox<>();

        JComboBox<String> cmbCombustible = new JComboBox<>(new String[]{
            Constantes.COMBUSTIBLE_GASOLINA,
            Constantes.COMBUSTIBLE_DIESEL,
            Constantes.COMBUSTIBLE_HIBRIDO
        });

        JButton btnGuardar = new JButton("Guardar en CSV");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnVerOperador = new JButton("Ver operador");

        Font fuente = new Font("SansSerif", Font.PLAIN, 18);
        Font fuenteTitulo = new Font("SansSerif", Font.BOLD, 20);
        OperadorService operadorService = new OperadorService();

        cmbOperador.addItem("Seleccione un operador");
        for (String nombreOperador : operadorService.obtenerOperadoresRegistrados()) {
            cmbOperador.addItem(nombreOperador);
        }

        panelFormulario.setFont(fuente);
        txtMarca.setFont(fuente);
        txtModelo.setFont(fuente);
        txtKilometraje.setFont(fuente);
        txtRendimiento.setFont(fuente);
        cmbOperador.setFont(fuente);
        cmbCombustible.setFont(fuente);
        btnGuardar.setFont(fuente);
        btnLimpiar.setFont(fuente);
        btnVerOperador.setFont(fuente);

        panelFormulario.add(new JLabel("Marca:"));
        panelFormulario.add(txtMarca);

        panelFormulario.add(new JLabel("Modelo del auto:"));
        panelFormulario.add(txtModelo);

        panelFormulario.add(new JLabel("Kilometraje:"));
        panelFormulario.add(txtKilometraje);

        panelFormulario.add(new JLabel("Rendimiento (km/l):"));
        panelFormulario.add(txtRendimiento);

        panelFormulario.add(new JLabel("Persona que lo opera:"));
        panelFormulario.add(cmbOperador);

        panelFormulario.add(new JLabel("Combustible:"));
        panelFormulario.add(cmbCombustible);

        panelFormulario.add(btnGuardar);
        panelFormulario.add(btnLimpiar);

        panelFormulario.add(new JLabel("Consultar operador:"));
        panelFormulario.add(btnVerOperador);

        JTextArea areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        areaResultado.setFont(new Font("Monospaced", Font.PLAIN, 22));
        areaResultado.setBorder(BorderFactory.createTitledBorder("Resultado"));

        ArchivoService archivoService = new ArchivoService();
        Validador validador = new Validador();

        btnGuardar.addActionListener(e -> {
            String marca = txtMarca.getText().trim();
            String modelo = txtModelo.getText().trim();
            String kilometrajeTexto = txtKilometraje.getText().trim();
            String rendimientoTexto = txtRendimiento.getText().trim();
            String operador = cmbOperador.getSelectedItem() != null ? cmbOperador.getSelectedItem().toString() : "";
            String combustible = cmbCombustible.getSelectedItem().toString();

            if (validador.camposVacios(marca, modelo, kilometrajeTexto, rendimientoTexto)) {
                JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.");
                return;
            }

            if (!validador.esTextoValido(marca) || !validador.esTextoValido(modelo)) {
                JOptionPane.showMessageDialog(this, "Marca y modelo deben contener al menos 2 caracteres.");
                return;
            }

            if (cmbOperador.getSelectedIndex() <= 0) {
                JOptionPane.showMessageDialog(this, "Debes seleccionar un operador registrado.");
                return;
            }

            if (!validador.esNumeroValido(kilometrajeTexto) || !validador.esNumeroValido(rendimientoTexto)) {
                JOptionPane.showMessageDialog(this, "Kilometraje y rendimiento deben ser valores numéricos.");
                return;
            }

            double kilometraje = Double.parseDouble(kilometrajeTexto);
            double rendimiento = Double.parseDouble(rendimientoTexto);

            if (!validador.esKilometrajeValido(kilometraje) || !validador.esRendimientoValido(rendimiento)) {
                JOptionPane.showMessageDialog(this, "Verifica que kilometraje sea mayor o igual a 0 y rendimiento mayor a 0.");
                return;
            }

            Vehiculo vehiculo = new Vehiculo(marca, modelo, kilometraje, rendimiento, operador, combustible);

            try {
                archivoService.guardarVehiculo(vehiculo);
                areaResultado.append("Registro almacenado en CSV\n");
                areaResultado.append(vehiculo.mostrarResumen(true) + "\n");
                areaResultado.append("Combustible: " + vehiculo.getCombustible() + "\n");
                areaResultado.append("Costo estimado con $24.50/l: $" +
                        String.format("%.2f", vehiculo.calcularCostoCombustible(24.50)) + "\n");
                areaResultado.append("---------------------------------------------\n");
                
                txtMarca.setText("");
                txtModelo.setText("");
                txtKilometraje.setText("");
                txtRendimiento.setText("");
                cmbOperador.setSelectedIndex(0);
                cmbCombustible.setSelectedIndex(0);
                txtMarca.requestFocus();
                
                JOptionPane.showMessageDialog(this, Constantes.MENSAJE_EXITO);
            } catch (java.io.IOException ex) {
                JOptionPane.showMessageDialog(this, Constantes.MENSAJE_ERROR + "\n" + ex.getMessage());
            }
        });

        btnLimpiar.addActionListener(e -> {
            txtMarca.setText("");
            txtModelo.setText("");
            txtKilometraje.setText("");
            txtRendimiento.setText("");
            cmbOperador.setSelectedIndex(0);
            cmbCombustible.setSelectedIndex(0);
            txtMarca.requestFocus();
        });

        btnVerOperador.addActionListener(e -> {
            String nombreOperador = cmbOperador.getSelectedItem() != null ? cmbOperador.getSelectedItem().toString() : "";

            if (nombreOperador.isEmpty() || nombreOperador.equals("Seleccione un operador")) {
                JOptionPane.showMessageDialog(this, "Debes seleccionar un operador para consultarlo.");
                return;
            }

            Operador op = operadorService.buscarOperadorPorNombre(nombreOperador);

            if (op != null) {
                panelContenido.removeAll();
                panelContenido.add(new VentanaOperador(op), BorderLayout.CENTER);
                panelContenido.revalidate();
                panelContenido.repaint();
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "No se encontró información del operador en el archivo Excel.",
                    "Operador no encontrado",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        panel.add(panelFormulario, BorderLayout.NORTH);
        panel.add(new JScrollPane(areaResultado), BorderLayout.CENTER);

        panelContenido.add(panel, BorderLayout.CENTER);
    }
 
    // ---------------- MAIN ----------------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SistemaTransporteUI().setVisible(true);
        });
    }
}