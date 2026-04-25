/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.ldan_dev.clase23_03;
 
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
 
public class SistemaTransporteUI extends JFrame {
 
    private final JPanel panelContenido;
    private final ArrayList<Vehiculo> listaVehiculos = new ArrayList<>();
 
    public SistemaTransporteUI() {
        setTitle("Sistema de Transporte");
        setSize(1840, 1550);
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
        JPanel panelFormulario = new JPanel(new GridLayout(9, 2, 10, 10));
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        ArchivoService archivoService = new ArchivoService();
        OperadorService operadorService = new OperadorService();
        Validador validador = new Validador();

        JTextField txtId = new JTextField();
        JTextField txtMarca = new JTextField();
        JTextField txtModelo = new JTextField();
        JTextField txtVersion = new JTextField();
        JTextField txtKilometraje = new JTextField();
        JTextField txtRendimiento = new JTextField();
        JComboBox<String> cmbOperador = ListaOpcionesUtil.crearComboConPlaceholder(
            operadorService.obtenerOperadoresRegistrados(),
            "Seleccione un operador"
        );
        JTextField txtBuscarId = new JTextField();

        JComboBox<String> cmbCombustible = new JComboBox<>(new String[]{
            Constantes.COMBUSTIBLE_GASOLINA,
            Constantes.COMBUSTIBLE_DIESEL,
            Constantes.COMBUSTIBLE_HIBRIDO
        });

        JButton btnGuardar = new JButton("Guardar en Excel");
        JButton btnBuscar = new JButton("Buscar");
        JButton btnVerTodos = new JButton("Ver todos");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnBorrar = new JButton("Borrar por ID");
        JButton btnLimpiar = new JButton("Limpiar");

        Font fuente = new Font("SansSerif", Font.PLAIN, 18);
        Font fuenteTitulo = new Font("SansSerif", Font.BOLD, 20);

        txtId.setEditable(false);
        txtId.setText(String.valueOf(archivoService.obtenerSiguienteIdVehiculo()));

        panelFormulario.setFont(fuente);
        txtId.setFont(fuente);
        txtMarca.setFont(fuente);
        txtModelo.setFont(fuente);
        txtVersion.setFont(fuente);
        txtKilometraje.setFont(fuente);
        txtRendimiento.setFont(fuente);
        cmbOperador.setFont(fuente);
        cmbCombustible.setFont(fuente);
        btnGuardar.setFont(fuente);
        btnBuscar.setFont(fuente);
        btnVerTodos.setFont(fuente);
        btnActualizar.setFont(fuente);
        btnBorrar.setFont(fuente);
        btnLimpiar.setFont(fuente);
        txtBuscarId.setFont(fuente);

        panelFormulario.add(new JLabel("ID:"));
        panelFormulario.add(txtId);

        panelFormulario.add(new JLabel("Marca:"));
        panelFormulario.add(txtMarca);

        panelFormulario.add(new JLabel("Modelo del auto:"));
        panelFormulario.add(txtModelo);

        panelFormulario.add(new JLabel("Versión:"));
        panelFormulario.add(txtVersion);

        panelFormulario.add(new JLabel("Kilometraje:"));
        panelFormulario.add(txtKilometraje);

        panelFormulario.add(new JLabel("Rendimiento (km/l):"));
        panelFormulario.add(txtRendimiento);

        panelFormulario.add(new JLabel("Persona que lo opera:"));
        panelFormulario.add(cmbOperador);

        panelFormulario.add(new JLabel("Combustible:"));
        panelFormulario.add(cmbCombustible);

        JTextArea areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        areaResultado.setFont(new Font("Monospaced", Font.PLAIN, 22));
        areaResultado.setBorder(BorderFactory.createTitledBorder("Resultado"));

        btnGuardar.addActionListener(e -> {
            String marca = txtMarca.getText().trim();
            String modelo = txtModelo.getText().trim();
            String version = txtVersion.getText().trim();
            String kilometrajeTexto = txtKilometraje.getText().trim();
            String rendimientoTexto = txtRendimiento.getText().trim();
            String operador = cmbOperador.getSelectedItem() != null ? cmbOperador.getSelectedItem().toString() : "";
            String combustible = cmbCombustible.getSelectedItem().toString();

            if (validador.camposVacios(marca, modelo, version, kilometrajeTexto, rendimientoTexto)) {
                JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.");
                return;
            }

            if (!validador.esTextoValido(marca) || !validador.esTextoValido(modelo) || !validador.esTextoValido(version)) {
                JOptionPane.showMessageDialog(this, "Marca, modelo y versión no pueden estar vacíos.");
                return;
            }

            if (!ListaOpcionesUtil.seleccionValida(cmbOperador, "Seleccione un operador")) {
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

            Vehiculo vehiculo = new Vehiculo(archivoService.obtenerSiguienteIdVehiculo(), marca, modelo, version, kilometraje, rendimiento, operador, combustible);

            try {
                archivoService.guardarVehiculo(vehiculo);
                areaResultado.append("Registro almacenado\n");
                areaResultado.append(vehiculo.mostrarResumen(true) + "\n");
                areaResultado.append("ID: " + vehiculo.getId() + "\n");
                areaResultado.append("Combustible: " + vehiculo.getCombustible() + "\n");
                areaResultado.append("Costo estimado con $24.50/l: $" +
                        String.format("%.2f", vehiculo.calcularCostoCombustible(24.50)) + "\n");
                areaResultado.append("---------------------------------------------\n");
                
                txtId.setText(String.valueOf(archivoService.obtenerSiguienteIdVehiculo()));
                txtMarca.setText("");
                txtModelo.setText("");
                txtVersion.setText("");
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

        btnBuscar.addActionListener(e -> {
            String idTexto = txtBuscarId.getText().trim();

            if (idTexto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Escribe un ID para buscar.");
                return;
            }

            try {
                Vehiculo vehiculo = archivoService.buscarVehiculoPorId(Integer.parseInt(idTexto));

                if (vehiculo == null) {
                    JOptionPane.showMessageDialog(this, "No se encontró el vehículo.");
                    return;
                }

                txtId.setText(String.valueOf(vehiculo.getId()));
                txtMarca.setText(vehiculo.getMarca());
                txtModelo.setText(vehiculo.getModelo());
                txtVersion.setText(vehiculo.getVersion());
                txtKilometraje.setText(String.valueOf(vehiculo.getKilometraje()));
                txtRendimiento.setText(String.valueOf(vehiculo.getRendimientoKmLitro()));
                ListaOpcionesUtil.seleccionarOAgregar(cmbOperador, vehiculo.getOperador());
                cmbCombustible.setSelectedItem(vehiculo.getCombustible());

                areaResultado.append("Vehículo encontrado\n");
                areaResultado.append(vehiculo.mostrarResumen(true) + "\n");
                areaResultado.append("---------------------------------------------\n");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "El ID debe ser numérico.");
            }
        });

        btnVerTodos.addActionListener(e -> {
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
        });

        btnActualizar.addActionListener(e -> {
            String idTexto = txtId.getText().trim();
            if (idTexto.isEmpty()) {
                idTexto = txtBuscarId.getText().trim();
            }

            if (idTexto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Primero busca un vehículo por ID.");
                return;
            }

            try {
                int id = Integer.parseInt(idTexto);
                String marca = txtMarca.getText().trim();
                String modelo = txtModelo.getText().trim();
                String version = txtVersion.getText().trim();
                String kilometrajeTexto = txtKilometraje.getText().trim();
                String rendimientoTexto = txtRendimiento.getText().trim();
                String operador = cmbOperador.getSelectedItem() != null ? cmbOperador.getSelectedItem().toString() : "";
                String combustible = cmbCombustible.getSelectedItem().toString();

                if (validador.camposVacios(marca, modelo, version, kilometrajeTexto, rendimientoTexto)) {
                    JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.");
                    return;
                }

                if (!validador.esTextoValido(marca) || !validador.esTextoValido(modelo) || !validador.esTextoValido(version)) {
                    JOptionPane.showMessageDialog(this, "Marca, modelo y versión no pueden estar vacíos.");
                    return;
                }

                if (!ListaOpcionesUtil.seleccionValida(cmbOperador, "Seleccione un operador")) {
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

                Vehiculo actualizado = new Vehiculo(id, marca, modelo, version, kilometraje, rendimiento, operador, combustible);

                if (!archivoService.actualizarVehiculo(actualizado)) {
                    JOptionPane.showMessageDialog(this, "No se encontró el vehículo para actualizar.");
                    return;
                }

                areaResultado.append("Vehículo actualizado\n");
                areaResultado.append(actualizado.mostrarResumen(true) + "\n");
                areaResultado.append("---------------------------------------------\n");
                JOptionPane.showMessageDialog(this, "Vehículo actualizado correctamente.");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "El ID debe ser numérico.");
            } catch (java.io.IOException ex) {
                JOptionPane.showMessageDialog(this, Constantes.MENSAJE_ERROR + "\n" + ex.getMessage());
            }
        });

        btnBorrar.addActionListener(e -> {
            String idTexto = txtBuscarId.getText().trim();

            if (idTexto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Escribe o carga un ID para borrar.");
                return;
            }

            try {
                int id = Integer.parseInt(idTexto);
                int confirmacion = JOptionPane.showConfirmDialog(
                    this,
                    "¿Seguro que deseas borrar el vehículo #" + id + "?",
                    "Confirmar borrado",
                    JOptionPane.YES_NO_OPTION
                );

                if (confirmacion != JOptionPane.YES_OPTION) {
                    return;
                }

                if (!archivoService.eliminarVehiculoPorId(id)) {
                    JOptionPane.showMessageDialog(this, "No se encontró el vehículo para borrar.");
                    return;
                }

                JOptionPane.showMessageDialog(this, "Vehículo borrado correctamente.");
                areaResultado.append("Vehículo borrado\n");
                areaResultado.append("ID eliminado: " + id + "\n");
                areaResultado.append("---------------------------------------------\n");
                txtId.setText(String.valueOf(archivoService.obtenerSiguienteIdVehiculo()));
                txtMarca.setText("");
                txtModelo.setText("");
                txtVersion.setText("");
                txtKilometraje.setText("");
                txtRendimiento.setText("");
                txtBuscarId.setText("");
                cmbOperador.setSelectedIndex(0);
                cmbCombustible.setSelectedIndex(0);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "El ID debe ser numérico.");
            } catch (java.io.IOException ex) {
                JOptionPane.showMessageDialog(this, Constantes.MENSAJE_ERROR + "\n" + ex.getMessage());
            }
        });

        btnLimpiar.addActionListener(e -> {
            txtId.setText(String.valueOf(archivoService.obtenerSiguienteIdVehiculo()));
            txtMarca.setText("");
            txtModelo.setText("");
            txtVersion.setText("");
            txtKilometraje.setText("");
            txtRendimiento.setText("");
            cmbOperador.setSelectedIndex(0);
            cmbCombustible.setSelectedIndex(0);
            txtBuscarId.setText("");
            areaResultado.setText("");
            txtMarca.requestFocus();
        });

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        panel.add(panelFormulario, BorderLayout.NORTH);
        panel.add(new JScrollPane(areaResultado), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new GridLayout(2, 3, 10, 10));
        panelBotones.add(btnGuardar);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnVerTodos);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnBorrar);
        panelBotones.add(btnLimpiar);

        JPanel panelInferior = new JPanel(new BorderLayout(10, 10));
        panelInferior.add(panelBotones, BorderLayout.CENTER);

        JPanel panelBuscar = new JPanel(new GridLayout(1, 2, 10, 10));
        panelBuscar.add(new JLabel("ID a buscar o borrar:"));
        panelBuscar.add(txtBuscarId);
        panelInferior.add(panelBuscar, BorderLayout.SOUTH);

        panel.add(panelInferior, BorderLayout.SOUTH);

        panelContenido.add(panel, BorderLayout.CENTER);
    }
 
    // ---------------- MAIN ----------------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SistemaTransporteUI().setVisible(true);
        });
    }
}