package com.ldan_dev.clase23_03;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.filechooser.FileNameExtensionFilter;

public class VentanaOperador extends JPanel {

    private final OperadorService operadorService;
    private final Validador validador;

    // Campo de foto
    private JLabel lblFoto;
    private String rutaFotoSeleccionada;

    // Campos de texto - Columna Izquierda
    private JTextField txtId;
    private JTextField txtApellidoP;
    private JTextField txtEdad;
    private JTextField txtTelefono;
    private JTextField txtDireccion;
    private JTextField txtRfc;
    private JTextField txtNacionalidad;

    // Campos de texto - Columna Derecha
    private JTextField txtNombre;
    private JTextField txtApellidoM;
    private JTextField txtSexo;
    private JTextField txtCorreo;
    private JTextField txtCurp;
    private JTextField txtNss;
    private JTextField txtSalario;
    private JTextField txtAntiguedad;

    // ComboBox
    private JComboBox<String> comboLicencia;
    private JComboBox<String> comboTurno;
    private JComboBox<String> comboContrato;
    private JComboBox<String> comboEstado;
    private JComboBox<String> comboRol;

    // Campos de usuario
    private JTextField txtUsuario;
    private JPasswordField txtPassword;

    // Tabla
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    public VentanaOperador() {
        this.operadorService = new OperadorService();
        this.validador = new Validador();
        setLayout(new BorderLayout());
        construirInterfaz();
        cargarDatos();
        txtId.setText(operadorService.obtenerSiguienteId());
    }

    private void construirInterfaz() {
        // Panel superior con foto y formulario
        JPanel panelSuperior = new JPanel(new BorderLayout(10, 10));
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel de foto (izquierda)
        JPanel panelFoto = crearPanelFoto();
        panelSuperior.add(panelFoto, BorderLayout.WEST);

        // Panel del formulario (centro y derecha)
        JPanel panelFormulario = crearPanelFormulario();
        panelSuperior.add(panelFormulario, BorderLayout.CENTER);

        // Panel de tabla (abajo)
        JPanel panelTabla = crearPanelTabla();

        // Panel de botones (abajo del todo)
        JPanel panelBotones = crearPanelBotones();

        // Agregar todo al panel principal
        add(panelSuperior, BorderLayout.NORTH);
        add(panelTabla, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    private JPanel crearPanelFoto() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Perfil"));
        panel.setPreferredSize(new Dimension(200, 320));

        lblFoto = new JLabel("Sin Foto", SwingConstants.CENTER);
        lblFoto.setPreferredSize(new Dimension(180, 240));
        lblFoto.setBackground(Color.LIGHT_GRAY);
        lblFoto.setOpaque(true);
        lblFoto.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        JButton btnSubirFoto = new JButton("Subir Foto");
        btnSubirFoto.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnSubirFoto.addActionListener(e -> seleccionarFoto());

        panel.add(lblFoto, BorderLayout.CENTER);
        panel.add(btnSubirFoto, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel crearPanelFormulario() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        JPanel panelFormulario = new JPanel(new GridLayout(11, 4, 10, 10));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Datos del Operador"));

        // Inicializar campos
        txtId = new JTextField();
        txtId.setEditable(false);
        txtApellidoP = new JTextField();
        Validador.soloLetras(txtApellidoP);
        txtEdad = new JTextField();
        Validador.soloNumeros(txtEdad);
        txtTelefono = new JTextField();
        Validador.soloNumeros(txtTelefono);
        txtDireccion = new JTextField();
        txtRfc = new JTextField();
        Validador.soloAlfanumerico(txtRfc);
        txtNacionalidad = new JTextField();
        Validador.soloLetras(txtNacionalidad);

        txtNombre = new JTextField();
        Validador.soloLetras(txtNombre);
        txtApellidoM = new JTextField();
        Validador.soloLetras(txtApellidoM);

        // Combo para Sexo
        txtSexo = new JTextField();
        txtCorreo = new JTextField();
        txtCurp = new JTextField();
        Validador.soloAlfanumerico(txtCurp);
        txtNss = new JTextField();
        Validador.soloNumeros(txtNss);
        txtSalario = new JTextField();
        Validador.soloDecimales(txtSalario);
        txtAntiguedad = new JTextField();
        Validador.soloNumeros(txtAntiguedad);

        // ComboBox
        comboLicencia = new JComboBox<>(new String[]{"A", "B", "C", "D", "E"});
        comboTurno = new JComboBox<>(new String[]{"Matutino", "Vespertino", "Nocturno"});
        comboContrato = new JComboBox<>(new String[]{"Permanente", "Temporal", "Contratista"});
        comboEstado = new JComboBox<>(new String[]{"Activo", "Inactivo", "Suspendido"});
        comboRol = new JComboBox<>(new String[]{"Administrador", "Usuario", "Supervisor"});

        txtUsuario = new JTextField();
        Validador.soloAlfanumerico(txtUsuario);
        txtPassword = new JPasswordField();

        // Fila 1: ID, Nombre
        panelFormulario.add(new JLabel("ID:"));
        panelFormulario.add(txtId);
        panelFormulario.add(new JLabel("Nombre:"));
        panelFormulario.add(txtNombre);

        // Fila 2: Ap. P, Ap. M
        panelFormulario.add(new JLabel("Ap. P:"));
        panelFormulario.add(txtApellidoP);
        panelFormulario.add(new JLabel("Ap. M:"));
        panelFormulario.add(txtApellidoM);

        // Fila 3: Edad, Sexo
        panelFormulario.add(new JLabel("Edad:"));
        panelFormulario.add(txtEdad);
        panelFormulario.add(new JLabel("Sexo:"));
        panelFormulario.add(txtSexo);

        // Fila 4: Tel, Correo
        panelFormulario.add(new JLabel("Tel:"));
        panelFormulario.add(txtTelefono);
        panelFormulario.add(new JLabel("Correo:"));
        panelFormulario.add(txtCorreo);

        // Fila 5: Dir, CURP
        panelFormulario.add(new JLabel("Dir:"));
        panelFormulario.add(txtDireccion);
        panelFormulario.add(new JLabel("CURP:"));
        panelFormulario.add(txtCurp);

        // Fila 6: RFC, NSS
        panelFormulario.add(new JLabel("RFC:"));
        panelFormulario.add(txtRfc);
        panelFormulario.add(new JLabel("NSS:"));
        panelFormulario.add(txtNss);

        // Fila 7: Nac, Salario
        panelFormulario.add(new JLabel("Nac:"));
        panelFormulario.add(txtNacionalidad);
        panelFormulario.add(new JLabel("Salario:"));
        panelFormulario.add(txtSalario);

        // Fila 8: Licencia, Antig
        panelFormulario.add(new JLabel("Licencia:"));
        panelFormulario.add(comboLicencia);
        panelFormulario.add(new JLabel("Antig:"));
        panelFormulario.add(txtAntiguedad);

        // Fila 9: Turno, Contrato
        panelFormulario.add(new JLabel("Turno:"));
        panelFormulario.add(comboTurno);
        panelFormulario.add(new JLabel("Contrato:"));
        panelFormulario.add(comboContrato);

        // Fila 10: Estado, User
        panelFormulario.add(new JLabel("Estado:"));
        panelFormulario.add(comboEstado);
        panelFormulario.add(new JLabel("User:"));
        panelFormulario.add(txtUsuario);

        // Fila 11: Pass, Rol
        panelFormulario.add(new JLabel("Pass:"));
        panelFormulario.add(txtPassword);
        panelFormulario.add(new JLabel("Rol:"));
        panelFormulario.add(comboRol);

        panelPrincipal.add(panelFormulario, BorderLayout.CENTER);
        return panelPrincipal;
    }

    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Usuarios Registrados"));

        String[] columnas = {"ID", "Nombre", "Edad", "Teléfono", "Licencia", "Salario", "Rol"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tabla = new JTable(modeloTabla);
        tabla.setPreferredScrollableViewportSize(new Dimension(1000, 400));
        tabla.setRowHeight(30);
        tabla.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 16));
        tabla.setFont(new Font("SansSerif", Font.PLAIN, 15));
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                cargarRegistroSeleccionado();
            }
        });

        JScrollPane scrollPane = new JScrollPane(tabla);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        JButton btnAgregar = new JButton("Agregar");
        btnAgregar.setPreferredSize(new Dimension(180, 60));
        btnAgregar.setFont(new Font("SansSerif", Font.BOLD, 16));
        btnAgregar.addActionListener(e -> guardarOperador());

        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.setPreferredSize(new Dimension(180, 60));
        btnActualizar.setFont(new Font("SansSerif", Font.BOLD, 16));
        btnActualizar.addActionListener(e -> actualizarOperador());

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setPreferredSize(new Dimension(180, 60));
        btnEliminar.setFont(new Font("SansSerif", Font.BOLD, 16));
        btnEliminar.addActionListener(e -> eliminarOperador());

        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setPreferredSize(new Dimension(180, 60));
        btnLimpiar.setFont(new Font("SansSerif", Font.BOLD, 16));
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        panel.add(btnAgregar);
        panel.add(btnActualizar);
        panel.add(btnEliminar);
        panel.add(btnLimpiar);

        return panel;
    }

    private void seleccionarFoto() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("Imágenes", "jpg", "jpeg", "png", "gif", "bmp"));

        int resultado = chooser.showOpenDialog(this);
        if (resultado == JFileChooser.APPROVE_OPTION) {
            try {
                File fotoOrigen = chooser.getSelectedFile();
                File carpetaDestino = new File("operadores");
                if (!carpetaDestino.exists()) {
                    carpetaDestino.mkdirs();
                }
                
                String nombreArchivo = System.currentTimeMillis() + "_" + fotoOrigen.getName();
                File fotoDestino = new File(carpetaDestino, nombreArchivo);
                
                Files.copy(fotoOrigen.toPath(), fotoDestino.toPath(), StandardCopyOption.REPLACE_EXISTING);
                rutaFotoSeleccionada = fotoDestino.getAbsolutePath();
                
                cargarVistaPrevia(rutaFotoSeleccionada);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error al copiar la imagen: " + ex.getMessage());
            }
        }
    }

    private void cargarVistaPrevia(String rutaFoto) {
        try {
            ImageIcon icono = new ImageIcon(rutaFoto);
            Image imagen = icono.getImage().getScaledInstance(180, 240, Image.SCALE_SMOOTH);
            lblFoto.setIcon(new ImageIcon(imagen));
            lblFoto.setText("");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar la imagen.");
        }
    }

    private void guardarOperador() {
        if (!validarCampos()) {
            return;
        }

        try {
            String id = operadorService.obtenerSiguienteId();
            String nombre = txtNombre.getText().trim();
            String apellidoP = txtApellidoP.getText().trim();
            String apellidoM = txtApellidoM.getText().trim();
            int edad = Integer.parseInt(txtEdad.getText().trim());
            String sexo = txtSexo.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String correo = txtCorreo.getText().trim();
            String direccion = txtDireccion.getText().trim();
            String curp = txtCurp.getText().trim();
            String rfc = txtRfc.getText().trim();
            String nss = txtNss.getText().trim();
            String nacionalidad = txtNacionalidad.getText().trim();
            double salario = Double.parseDouble(txtSalario.getText().trim());
            String licencia = (String) comboLicencia.getSelectedItem();
            int antiguedad = Integer.parseInt(txtAntiguedad.getText().trim());
            String turno = (String) comboTurno.getSelectedItem();
            String contrato = (String) comboContrato.getSelectedItem();
            String estado = (String) comboEstado.getSelectedItem();
            String usuario = txtUsuario.getText().trim();
            String password = new String(txtPassword.getPassword());
            String rol = (String) comboRol.getSelectedItem();

            Operador operador = new Operador(id, nombre, apellidoP, apellidoM, edad, sexo, 
                    telefono, correo, direccion, curp, rfc, nss, nacionalidad, salario, 
                    licencia, antiguedad, turno, contrato, estado, usuario, password, rol, 
                    rutaFotoSeleccionada);

            operadorService.guardarOperador(operador);

            // Agregar fila a la tabla
            modeloTabla.addRow(new Object[]{id, nombre, edad, telefono, licencia, salario, rol});

            JOptionPane.showMessageDialog(this, "Operador guardado exitosamente.");
            limpiarFormulario();
            txtId.setText(operadorService.obtenerSiguienteId());
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + ex.getMessage());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Error: Verifique que Edad, Salario y Antiguedad sean números.");
        }
    }

    private void actualizarOperador() {
        if (txtId.getText().trim().isEmpty() || txtId.getText().trim().equals("0")) {
            JOptionPane.showMessageDialog(this, "Seleccione un operador para actualizar.");
            return;
        }

        if (!validarCampos()) {
            return;
        }

        try {
            String id = txtId.getText().trim();
            String nombre = txtNombre.getText().trim();
            String apellidoP = txtApellidoP.getText().trim();
            String apellidoM = txtApellidoM.getText().trim();
            int edad = Integer.parseInt(txtEdad.getText().trim());
            String sexo = txtSexo.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String correo = txtCorreo.getText().trim();
            String direccion = txtDireccion.getText().trim();
            String curp = txtCurp.getText().trim();
            String rfc = txtRfc.getText().trim();
            String nss = txtNss.getText().trim();
            String nacionalidad = txtNacionalidad.getText().trim();
            double salario = Double.parseDouble(txtSalario.getText().trim());
            String licencia = (String) comboLicencia.getSelectedItem();
            int antiguedad = Integer.parseInt(txtAntiguedad.getText().trim());
            String turno = (String) comboTurno.getSelectedItem();
            String contrato = (String) comboContrato.getSelectedItem();
            String estado = (String) comboEstado.getSelectedItem();
            String usuario = txtUsuario.getText().trim();
            String password = new String(txtPassword.getPassword());
            String rol = (String) comboRol.getSelectedItem();
            
            // Si no se seleccionó una nueva foto, mantener la anterior
            String rutaFoto = rutaFotoSeleccionada;
            if (rutaFoto == null) {
                Operador operadorActual = operadorService.buscarOperadorPorId(id);
                if (operadorActual != null) {
                    rutaFoto = operadorActual.getRutaFoto();
                }
            }

            Operador operador = new Operador(id, nombre, apellidoP, apellidoM, edad, sexo, 
                    telefono, correo, direccion, curp, rfc, nss, nacionalidad, salario, 
                    licencia, antiguedad, turno, contrato, estado, usuario, password, rol, 
                    rutaFoto);

            if (operadorService.actualizarOperador(operador)) {
                JOptionPane.showMessageDialog(this, "Operador actualizado exitosamente.");
                cargarDatos();
                limpiarFormulario();
                txtId.setText(operadorService.obtenerSiguienteId());
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró el operador.");
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error al actualizar: " + ex.getMessage());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Error: Verifique que Edad, Salario y Antiguedad sean números.");
        }
    }

    private void eliminarOperador() {
        if (txtId.getText().trim().isEmpty() || txtId.getText().trim().equals("0")) {
            JOptionPane.showMessageDialog(this, "Seleccione un operador para eliminar.");
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(this, 
            "¿Está seguro de que desea eliminar este operador?", 
            "Confirmar eliminación", 
            JOptionPane.YES_NO_OPTION);

        if (respuesta == JOptionPane.YES_OPTION) {
            try {
                String id = txtId.getText().trim();
                if (operadorService.eliminarOperadorPorId(id)) {
                    JOptionPane.showMessageDialog(this, "Operador eliminado exitosamente.");
                    cargarDatos();
                    limpiarFormulario();
                    txtId.setText(operadorService.obtenerSiguienteId());
                } else {
                    JOptionPane.showMessageDialog(this, "No se encontró el operador.");
                }
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error al eliminar: " + ex.getMessage());
            }
        }
    }

    private void limpiarFormulario() {
        txtId.setText(obtenerProximoId());
        txtNombre.setText("");
        txtApellidoP.setText("");
        txtApellidoM.setText("");
        txtEdad.setText("");
        txtSexo.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtDireccion.setText("");
        txtCurp.setText("");
        txtRfc.setText("");
        txtNss.setText("");
        txtNacionalidad.setText("");
        txtSalario.setText("");
        txtAntiguedad.setText("");
        txtUsuario.setText("");
        txtPassword.setText("");
        comboLicencia.setSelectedIndex(0);
        comboTurno.setSelectedIndex(0);
        comboContrato.setSelectedIndex(0);
        comboEstado.setSelectedIndex(0);
        comboRol.setSelectedIndex(0);
        lblFoto.setIcon(null);
        lblFoto.setText("Sin Foto");
        rutaFotoSeleccionada = null;
        tabla.clearSelection();
    }

    private void cargarDatos() {
        modeloTabla.setRowCount(0); // Limpiar tabla
        for (Operador op : operadorService.obtenerTodosLosOperadores()) {
            modeloTabla.addRow(new Object[]{
                op.getId(), 
                op.getNombre(), 
                op.getEdad(), 
                op.getTelefono(), 
                op.getLicencia(), 
                op.getSalario(), 
                op.getRol()
            });
        }
    }

    private void cargarRegistroSeleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) {
            String id = (String) modeloTabla.getValueAt(fila, 0);
            Operador operador = operadorService.buscarOperadorPorId(id);
            if (operador != null) {
                txtId.setText(operador.getId());
                txtNombre.setText(operador.getNombre());
                txtApellidoP.setText(operador.getApellidoP());
                txtApellidoM.setText(operador.getApellidoM());
                txtEdad.setText(String.valueOf(operador.getEdad()));
                txtSexo.setText(operador.getSexo());
                txtTelefono.setText(operador.getTelefono());
                txtCorreo.setText(operador.getCorreo());
                txtDireccion.setText(operador.getDireccion());
                txtCurp.setText(operador.getCurp());
                txtRfc.setText(operador.getRfc());
                txtNss.setText(operador.getNss());
                txtNacionalidad.setText(operador.getNacionalidad());
                txtSalario.setText(String.valueOf(operador.getSalario()));
                comboLicencia.setSelectedItem(operador.getLicencia());
                txtAntiguedad.setText(String.valueOf(operador.getAntiguedad()));
                comboTurno.setSelectedItem(operador.getTurno());
                comboContrato.setSelectedItem(operador.getContrato());
                comboEstado.setSelectedItem(operador.getEstado());
                txtUsuario.setText(operador.getUsuario());
                txtPassword.setText(operador.getPassword());
                comboRol.setSelectedItem(operador.getRol());
                
                // Cargar foto desde la ruta guardada
                String rutaFoto = operador.getRutaFoto();
                if (rutaFoto != null && !rutaFoto.isEmpty()) {
                    cargarVistaPrevia(rutaFoto);
                    rutaFotoSeleccionada = null; // No se está cambiando la foto
                } else {
                    lblFoto.setIcon(null);
                    lblFoto.setText("Sin Foto");
                    rutaFotoSeleccionada = null;
                }
            }
        }
    }

    private boolean validarCampos() {
        if (validador.camposVacios(
                txtNombre.getText(),
                txtApellidoP.getText(),
                txtApellidoM.getText(),
                txtEdad.getText(),
                txtTelefono.getText(),
                txtCorreo.getText(),
                txtDireccion.getText(),
                txtCurp.getText(),
                txtRfc.getText(),
                txtNss.getText(),
                txtNacionalidad.getText(),
                txtSalario.getText(),
                txtAntiguedad.getText(),
                txtUsuario.getText(),
                new String(txtPassword.getPassword()))) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.");
            return false;
        }

        try {
            Integer.parseInt(txtEdad.getText().trim());
            Integer.parseInt(txtAntiguedad.getText().trim());
            Double.parseDouble(txtSalario.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Edad, Antiguedad y Salario deben ser numéricos válidos.");
            return false;
        }

        return true;
    }

    private String obtenerProximoId() {
        return operadorService.obtenerSiguienteId();
    }
}
