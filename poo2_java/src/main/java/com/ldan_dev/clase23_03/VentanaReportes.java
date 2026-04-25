package com.ldan_dev.clase23_03;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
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

public class VentanaReportes extends JPanel {

    private final ReporteService reporteService;
    private final ArchivoService archivoService;
    private final OperadorService operadorService;
    private final Validador validador;

    private JTextField txtId;
    private JTextField txtFecha;
    private JComboBox<String> cmbUnidad;
    private JComboBox<String> cmbOperador;
    private JComboBox<String> cmbTipoReporte;
    private JTextField txtLugar;
    private JTextField txtDescripcion;
    private JComboBox<String> cmbEstado;
    private JTextField txtObservaciones;
    private JTextField txtBuscarId;
    private JTextArea areaResultado;

    private static final String PLACEHOLDER_UNIDAD = "Seleccione una unidad";
    private static final String PLACEHOLDER_OPERADOR = "Seleccione un operador";

    public VentanaReportes() {
        this.reporteService = new ReporteService();
        this.archivoService = new ArchivoService();
        this.operadorService = new OperadorService();
        this.validador = new Validador();
        inicializarComponentes();
        cargarListas();
        cargarSiguienteId();
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout(18, 18));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titulo = new JLabel("Reportes de incidentes", JLabel.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 30));
        add(titulo, BorderLayout.NORTH);

        JPanel panelFormulario = new JPanel(new GridLayout(9, 2, 12, 12));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Datos del reporte"));

        txtId = new JTextField();
        txtId.setEditable(false);
        txtFecha = new JTextField(LocalDate.now().toString());
        cmbUnidad = new JComboBox<>();
        cmbOperador = new JComboBox<>();
        cmbTipoReporte = new JComboBox<>(new String[]{"Accidente", "Robo", "Avería", "Otro"});
        txtLugar = new JTextField();
        txtDescripcion = new JTextField();
        cmbEstado = new JComboBox<>(new String[]{"Reportado", "En proceso", "Resuelto"});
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
        cmbUnidad.setFont(fuente);
        cmbOperador.setFont(fuente);
        cmbTipoReporte.setFont(fuente);
        txtLugar.setFont(fuente);
        txtDescripcion.setFont(fuente);
        cmbEstado.setFont(fuente);
        txtObservaciones.setFont(fuente);
        txtBuscarId.setFont(fuente);

        panelFormulario.add(new JLabel("ID:"));
        panelFormulario.add(txtId);
        panelFormulario.add(new JLabel("Fecha (YYYY-MM-DD):"));
        panelFormulario.add(txtFecha);
        panelFormulario.add(new JLabel("Unidad:"));
        panelFormulario.add(cmbUnidad);
        panelFormulario.add(new JLabel("Operador:"));
        panelFormulario.add(cmbOperador);
        panelFormulario.add(new JLabel("Tipo de reporte:"));
        panelFormulario.add(cmbTipoReporte);
        panelFormulario.add(new JLabel("Lugar:"));
        panelFormulario.add(txtLugar);
        panelFormulario.add(new JLabel("Descripción:"));
        panelFormulario.add(txtDescripcion);
        panelFormulario.add(new JLabel("Estado:"));
        panelFormulario.add(cmbEstado);
        panelFormulario.add(new JLabel("Observaciones:"));
        panelFormulario.add(txtObservaciones);

        JPanel panelAcciones = new JPanel(new GridLayout(2, 3, 10, 10));
        panelAcciones.add(btnGuardar);
        panelAcciones.add(btnBuscar);
        panelAcciones.add(btnVerTodos);
        panelAcciones.add(btnActualizar);
        panelAcciones.add(btnBorrar);
        panelAcciones.add(btnLimpiar);

        JPanel panelBusqueda = new JPanel(new GridLayout(1, 3, 10, 10));
        panelBusqueda.setBorder(BorderFactory.createTitledBorder("Buscar o borrar"));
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

        btnGuardar.addActionListener(e -> guardarReporte());
        btnBuscar.addActionListener(e -> buscarReporte());
        btnVerTodos.addActionListener(e -> verTodos());
        btnActualizar.addActionListener(e -> actualizarReporte());
        btnBorrar.addActionListener(e -> borrarReporte());
        btnLimpiar.addActionListener(e -> limpiarCampos());
    }

    private void cargarListas() {
        cargarCombo(cmbUnidad, archivoService.obtenerVehiculosRegistrados(), PLACEHOLDER_UNIDAD);
        cargarCombo(cmbOperador, operadorService.obtenerOperadoresRegistrados(), PLACEHOLDER_OPERADOR);
    }

    private void cargarCombo(JComboBox<String> combo, List<String> opciones, String placeholder) {
        combo.removeAllItems();
        combo.addItem(placeholder);
        if (opciones != null) {
            for (String opcion : opciones) {
                if (opcion != null && !opcion.trim().isEmpty()) {
                    combo.addItem(opcion.trim());
                }
            }
        }
        combo.setSelectedIndex(0);
    }

    private void guardarReporte() {
        ReporteIncidente reporte = leerReporteDesdeFormulario();
        if (reporte == null) {
            return;
        }

        try {
            reporteService.guardarReporte(reporte);
            areaResultado.append(resumenReporte(reporte));
            areaResultado.append("---------------------------------------------\n");
            mostrarMensaje(Constantes.MENSAJE_REPORTE_EXITO);
            limpiarCampos(false);
            cargarSiguienteId();
        } catch (IOException ex) {
            mostrarMensaje(Constantes.MENSAJE_REPORTE_ERROR + "\n" + ex.getMessage());
        }
    }

    private void buscarReporte() {
        Integer id = obtenerIdBusqueda();
        if (id == null) {
            return;
        }

        ReporteIncidente reporte = reporteService.buscarReportePorId(id);
        if (reporte == null) {
            mostrarMensaje(Constantes.MENSAJE_REPORTE_NO_ENCONTRADO);
            return;
        }

        mostrarEnFormulario(reporte);
    }

    private void verTodos() {
        List<ReporteIncidente> reportes = reporteService.obtenerTodosLosReportes();
        if (reportes.isEmpty()) {
            areaResultado.setText("No hay reportes registrados.\n");
            return;
        }

        StringBuilder builder = new StringBuilder();
        builder.append("REPORTES REGISTRADOS\n");
        builder.append("=============================================\n");
        for (ReporteIncidente reporte : reportes) {
            builder.append(resumenReporte(reporte));
            builder.append("---------------------------------------------\n");
        }
        areaResultado.setText(builder.toString());
        areaResultado.setCaretPosition(0);
    }

    private void actualizarReporte() {
        Integer id = obtenerIdActivo();
        if (id == null) {
            mostrarMensaje("Primero busca un reporte o selecciona uno cargado.");
            return;
        }

        ReporteIncidente existente = reporteService.buscarReportePorId(id);
        if (existente == null) {
            mostrarMensaje(Constantes.MENSAJE_REPORTE_NO_ENCONTRADO);
            return;
        }

        ReporteIncidente reporte = leerReporteDesdeFormulario();
        if (reporte == null) {
            return;
        }

        try {
            boolean actualizado = reporteService.actualizarReporte(reporte);
            if (!actualizado) {
                mostrarMensaje(Constantes.MENSAJE_REPORTE_NO_ENCONTRADO);
                return;
            }

            areaResultado.append("Reporte actualizado\n");
            areaResultado.append(resumenReporte(reporte));
            areaResultado.append("---------------------------------------------\n");
            mostrarMensaje(Constantes.MENSAJE_REPORTE_ACTUALIZADO);
            cargarSiguienteId();
        } catch (IOException ex) {
            mostrarMensaje(Constantes.MENSAJE_REPORTE_ERROR + "\n" + ex.getMessage());
        }
    }

    private void borrarReporte() {
        Integer id = obtenerIdBusqueda();
        if (id == null) {
            id = obtenerIdActivo();
        }

        if (id == null) {
            mostrarMensaje("Escribe o carga un ID para borrar.");
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(this, "¿Seguro que deseas borrar el reporte #" + id + "?", "Confirmar borrado", JOptionPane.YES_NO_OPTION);
        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            boolean eliminado = reporteService.eliminarReportePorId(id);
            if (!eliminado) {
                mostrarMensaje(Constantes.MENSAJE_REPORTE_NO_ENCONTRADO);
                return;
            }

            mostrarMensaje(Constantes.MENSAJE_REPORTE_ELIMINADO);
            limpiarCampos();
        } catch (IOException ex) {
            mostrarMensaje(Constantes.MENSAJE_REPORTE_ERROR + "\n" + ex.getMessage());
        }
    }

    private ReporteIncidente leerReporteDesdeFormulario() {
        String fecha = txtFecha.getText().trim();
        String lugar = txtLugar.getText().trim();
        String descripcion = txtDescripcion.getText().trim();
        String observaciones = txtObservaciones.getText().trim();
        String unidad = cmbUnidad.getSelectedItem() != null ? cmbUnidad.getSelectedItem().toString() : "";
        String operador = cmbOperador.getSelectedItem() != null ? cmbOperador.getSelectedItem().toString() : "";
        String tipoReporte = cmbTipoReporte.getSelectedItem().toString();
        String estado = cmbEstado.getSelectedItem().toString();

        if (validador.camposVacios(fecha, lugar, descripcion, tipoReporte, estado)) {
            mostrarMensaje("Fecha, lugar, descripción, tipo y estado son obligatorios.");
            return null;
        }

        try {
            LocalDate.parse(fecha);
        } catch (DateTimeParseException ex) {
            mostrarMensaje("La fecha debe tener formato YYYY-MM-DD.");
            return null;
        }

        if (!ListaOpcionesUtil.seleccionValida(cmbUnidad, PLACEHOLDER_UNIDAD) || !ListaOpcionesUtil.seleccionValida(cmbOperador, PLACEHOLDER_OPERADOR)) {
            mostrarMensaje("Debes seleccionar una unidad y un operador registrados.");
            return null;
        }

        if (!validador.esTextoValido(lugar) || !validador.esTextoValido(descripcion)) {
            mostrarMensaje("Lugar y descripción no pueden estar vacíos.");
            return null;
        }

        int id = reporteService.obtenerSiguienteId();
        txtId.setText(String.valueOf(id));
        return new ReporteIncidente(id, fecha, unidad, operador, tipoReporte, lugar, descripcion, estado, observaciones);
    }

    private void mostrarEnFormulario(ReporteIncidente reporte) {
        txtId.setText(String.valueOf(reporte.getId()));
        txtFecha.setText(reporte.getFecha());
        ListaOpcionesUtil.seleccionarOAgregar(cmbUnidad, reporte.getUnidad());
        ListaOpcionesUtil.seleccionarOAgregar(cmbOperador, reporte.getOperador());
        cmbTipoReporte.setSelectedItem(reporte.getTipoReporte());
        txtLugar.setText(reporte.getLugar());
        txtDescripcion.setText(reporte.getDescripcion());
        cmbEstado.setSelectedItem(reporte.getEstado());
        txtObservaciones.setText(reporte.getObservaciones());
        txtBuscarId.setText(String.valueOf(reporte.getId()));

        areaResultado.append("Reporte encontrado\n");
        areaResultado.append(resumenReporte(reporte));
        areaResultado.append("---------------------------------------------\n");
    }

    private String resumenReporte(ReporteIncidente reporte) {
        return "ID: " + reporte.getId() + "\n"
                + "Fecha: " + reporte.getFecha() + "\n"
                + "Unidad: " + reporte.getUnidad() + "\n"
                + "Operador: " + reporte.getOperador() + "\n"
                + "Tipo: " + reporte.getTipoReporte() + "\n"
                + "Lugar: " + reporte.getLugar() + "\n"
                + "Descripción: " + reporte.getDescripcion() + "\n"
                + "Estado: " + reporte.getEstado() + "\n"
                + "Observaciones: " + (reporte.getObservaciones() != null ? reporte.getObservaciones() : "") + "\n";
    }

    private void limpiarCampos() {
        limpiarCampos(true);
    }

    private void limpiarCampos(boolean limpiarResultado) {
        txtFecha.setEditable(true);
        txtLugar.setEditable(true);
        txtDescripcion.setEditable(true);
        txtObservaciones.setEditable(true);
        cmbUnidad.setEnabled(true);
        cmbOperador.setEnabled(true);
        cmbTipoReporte.setEnabled(true);
        cmbEstado.setEnabled(true);
        txtFecha.setText(LocalDate.now().toString());
        cmbUnidad.setSelectedIndex(0);
        cmbOperador.setSelectedIndex(0);
        cmbTipoReporte.setSelectedIndex(0);
        txtLugar.setText("");
        txtDescripcion.setText("");
        cmbEstado.setSelectedIndex(0);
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
        txtId.setText(String.valueOf(reporteService.obtenerSiguienteId()));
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

    private void aplicarFuente(java.awt.Component componente, Font fuente) {
        if (componente instanceof javax.swing.JComponent jComponent) {
            jComponent.setFont(fuente);
        }
    }

    private void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }
}
