/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.ldan_dev.examen_1;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.IOException;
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

/**
 * Universidad de Guanajuato - DICIS
 * Carrera: Licenciatura en Ingeniería de Datos e Inteligencia Artificial
 * * @author Leonardo Daniel Aviña Neri
 * @fecha Apr 30, 2026
 * @uda Programación Orientada A Objetos 2
 * @descripcion: [...]
 */
public class VentanaConsulta extends JPanel {

	private final ConsultaService consultaService;
	private final UrgenciaService urgenciaService;
	private final Validador validador;

	private JTextField txtId;
	private JComboBox<String> cmbTipoRegistro;
	private JTextField txtFolioPaciente;
	private JTextField txtFolioMedico;
	private JTextField txtFecha;
	private JComboBox<String> cmbTipoUrgencia;
	private JTextField txtBuscarId;
	private JTextArea areaResultado;

	private static final String TIPO_CONSULTA = "Consulta";
	private static final String TIPO_URGENCIA = "Urgencia";

	public VentanaConsulta() {
		this.consultaService = new ConsultaService();
		this.urgenciaService = new UrgenciaService();
		this.validador = new Validador();
		inicializarComponentes();
		cargarSiguienteId();
	}

	private void inicializarComponentes() {
		setLayout(new BorderLayout(18, 18));
		setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		JLabel titulo = new JLabel("Gestión de consultas y urgencias", JLabel.CENTER);
		titulo.setFont(new Font("SansSerif", Font.BOLD, 30));
		add(titulo, BorderLayout.NORTH);

		JPanel panelFormulario = new JPanel(new GridLayout(6, 2, 12, 12));
		panelFormulario.setBorder(BorderFactory.createTitledBorder("Datos del expediente"));

		txtId = new JTextField();
		txtId.setEditable(false);
		cmbTipoRegistro = new JComboBox<>(new String[]{TIPO_CONSULTA, TIPO_URGENCIA});
		txtFolioPaciente = new JTextField();
		txtFolioMedico = new JTextField();
		txtFecha = new JTextField();
		cmbTipoUrgencia = new JComboBox<>(new String[]{"1", "2", "3"});
		txtBuscarId = new JTextField();

		JButton btnRegistrar = new JButton("Registrar");
		JButton btnDuplicar = new JButton("Duplicar expediente");
		JButton btnGuardarExcel = new JButton("Guardar Excel");
		JButton btnLimpiar = new JButton("Limpiar");
		JButton btnBuscar = new JButton("Buscar expediente");
		JButton btnListar = new JButton("Ver todos");

		Font fuente = new Font("SansSerif", Font.PLAIN, 18);
		aplicarFuente(panelFormulario, fuente);
		aplicarFuente(btnRegistrar, fuente);
		aplicarFuente(btnDuplicar, fuente);
		aplicarFuente(btnGuardarExcel, fuente);
		aplicarFuente(btnLimpiar, fuente);
		aplicarFuente(btnBuscar, fuente);
		aplicarFuente(btnListar, fuente);
		txtId.setFont(fuente);
		cmbTipoRegistro.setFont(fuente);
		txtFolioPaciente.setFont(fuente);
		txtFolioMedico.setFont(fuente);
		txtFecha.setFont(fuente);
		cmbTipoUrgencia.setFont(fuente);
		txtBuscarId.setFont(fuente);

		panelFormulario.add(new JLabel("ID:"));
		panelFormulario.add(txtId);
		panelFormulario.add(new JLabel("Tipo de registro:"));
		panelFormulario.add(cmbTipoRegistro);
		panelFormulario.add(new JLabel("Folio paciente:"));
		panelFormulario.add(txtFolioPaciente);
		panelFormulario.add(new JLabel("Folio médico:"));
		panelFormulario.add(txtFolioMedico);
		panelFormulario.add(new JLabel("Fecha (YYYY-MM-DD):"));
		panelFormulario.add(txtFecha);
		panelFormulario.add(new JLabel("Tipo urgencia:"));
		panelFormulario.add(cmbTipoUrgencia);

		JPanel panelAcciones = new JPanel(new GridLayout(2, 3, 10, 10));
		panelAcciones.add(btnRegistrar);
		panelAcciones.add(btnDuplicar);
		panelAcciones.add(btnGuardarExcel);
		panelAcciones.add(btnLimpiar);
		panelAcciones.add(btnBuscar);
		panelAcciones.add(btnListar);

		JPanel panelBusqueda = new JPanel(new GridLayout(1, 2, 10, 10));
		panelBusqueda.setBorder(BorderFactory.createTitledBorder("Buscar registro"));
		panelBusqueda.add(new JLabel("ID a buscar:"));
		panelBusqueda.add(txtBuscarId);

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

		cmbTipoRegistro.addActionListener(e -> actualizarEstadoCampos());
		btnRegistrar.addActionListener(e -> registrarExpediente());
		btnDuplicar.addActionListener(e -> duplicarExpediente());
		btnGuardarExcel.addActionListener(e -> guardarExcel());
		btnLimpiar.addActionListener(e -> limpiarCampos());
		btnBuscar.addActionListener(e -> buscarExpediente());
		btnListar.addActionListener(e -> listarExpedientes());

		actualizarEstadoCampos();
	}

	private void actualizarEstadoCampos() {
		boolean esUrgencia = TIPO_URGENCIA.equals(cmbTipoRegistro.getSelectedItem());
		cmbTipoUrgencia.setEnabled(esUrgencia);
	}

	private void registrarExpediente() {
		String tipoRegistro = obtenerTipoRegistro();
		if (tipoRegistro == null) {
			return;
		}

		try {
			if (TIPO_CONSULTA.equals(tipoRegistro)) {
				Consulta consulta = construirConsulta(true);
				if (consulta == null) {
					return;
				}
				consultaService.guardarConsulta(consulta);
				areaResultado.append(resumenConsulta(consulta));
				areaResultado.append("---------------------------------------------\n");
				mostrarMensaje("Consulta registrada correctamente.");
			} else {
				Urgencia urgencia = construirUrgencia(true);
				if (urgencia == null) {
					return;
				}
				urgenciaService.guardarUrgencia(urgencia);
				areaResultado.append(resumenUrgencia(urgencia));
				areaResultado.append("---------------------------------------------\n");
				mostrarMensaje("Urgencia registrada correctamente.");
			}

			limpiarCampos(false);
			cargarSiguienteId();
		} catch (IOException ex) {
			mostrarMensaje("Ocurrió un error al registrar el expediente.\n" + ex.getMessage());
		}
	}

	private void duplicarExpediente() {
		String tipoRegistro = obtenerTipoRegistro();
		if (tipoRegistro == null) {
			return;
		}

		try {
			if (TIPO_CONSULTA.equals(tipoRegistro)) {
				Consulta base = construirConsulta(false);
				if (base == null) {
					return;
				}

				int nuevoId = consultaService.obtenerSiguienteId();
				Consulta duplicada = new Consulta(base);
				duplicada.setId(nuevoId);
				consultaService.guardarConsulta(duplicada);
				txtId.setText(String.valueOf(nuevoId));
				areaResultado.append("Consulta duplicada\n");
				areaResultado.append(resumenConsulta(duplicada));
				areaResultado.append("---------------------------------------------\n");
				mostrarMensaje("Consulta duplicada correctamente.");
			} else {
				Urgencia base = construirUrgencia(false);
				if (base == null) {
					return;
				}

				int nuevoId = urgenciaService.obtenerSiguienteId();
				Urgencia duplicada = new Urgencia(base);
				duplicada.setId(nuevoId);
				urgenciaService.guardarUrgencia(duplicada);
				txtId.setText(String.valueOf(nuevoId));
				areaResultado.append("Urgencia duplicada\n");
				areaResultado.append(resumenUrgencia(duplicada));
				areaResultado.append("---------------------------------------------\n");
				mostrarMensaje("Urgencia duplicada correctamente.");
			}

			cargarSiguienteId();
		} catch (IOException ex) {
			mostrarMensaje("Ocurrió un error al duplicar el expediente.\n" + ex.getMessage());
		}
	}

	private void guardarExcel() {
		String tipoRegistro = obtenerTipoRegistro();
		if (tipoRegistro == null) {
			return;
		}

		try {
			if (TIPO_CONSULTA.equals(tipoRegistro)) {
				Consulta consulta = construirConsulta(false);
				if (consulta == null) {
					return;
				}

				if (!consultaService.actualizarConsulta(consulta)) {
					consultaService.guardarConsulta(consulta);
				}
				areaResultado.append("Consulta guardada en Excel\n");
				areaResultado.append(resumenConsulta(consulta));
				areaResultado.append("---------------------------------------------\n");
				mostrarMensaje("Consulta guardada en Excel correctamente.");
			} else {
				Urgencia urgencia = construirUrgencia(false);
				if (urgencia == null) {
					return;
				}

				if (!urgenciaService.actualizarUrgencia(urgencia)) {
					urgenciaService.guardarUrgencia(urgencia);
				}
				areaResultado.append("Urgencia guardada en Excel\n");
				areaResultado.append(resumenUrgencia(urgencia));
				areaResultado.append("---------------------------------------------\n");
				mostrarMensaje("Urgencia guardada en Excel correctamente.");
			}

			cargarSiguienteId();
		} catch (IOException ex) {
			mostrarMensaje("Ocurrió un error al guardar en Excel.\n" + ex.getMessage());
		}
	}

	private void buscarExpediente() {
		String idTexto = txtBuscarId.getText().trim();
		if (idTexto.isEmpty()) {
			mostrarMensaje("Escribe un ID para buscar.");
			return;
		}

		int id;
		try {
			id = Integer.parseInt(idTexto);
		} catch (NumberFormatException ex) {
			mostrarMensaje("El ID debe ser numérico.");
			return;
		}

		String tipoRegistro = obtenerTipoRegistro();
		if (tipoRegistro == null) {
			return;
		}

		if (TIPO_CONSULTA.equals(tipoRegistro)) {
			Consulta consulta = consultaService.buscarConsultaPorId(id);
			if (consulta == null) {
				mostrarMensaje("No se encontró la consulta.");
				return;
			}

			mostrarConsultaEnFormulario(consulta);
		} else {
			Urgencia urgencia = urgenciaService.buscarUrgenciaPorId(id);
			if (urgencia == null) {
				mostrarMensaje("No se encontró la urgencia.");
				return;
			}

			mostrarUrgenciaEnFormulario(urgencia);
		}
	}

	private void listarExpedientes() {
		String tipoRegistro = obtenerTipoRegistro();
		if (tipoRegistro == null) {
			return;
		}

		if (TIPO_CONSULTA.equals(tipoRegistro)) {
			List<String> consultas = consultaService.obtenerConsultasRegistradas();
			if (consultas.isEmpty()) {
				areaResultado.append("No hay consultas registradas.\n");
				return;
			}

			areaResultado.append("CONSULTAS REGISTRADAS\n");
			for (String consulta : consultas) {
				areaResultado.append(consulta + "\n");
			}
		} else {
			List<String> urgencias = urgenciaService.obtenerUrgenciasRegistradas();
			if (urgencias.isEmpty()) {
				areaResultado.append("No hay urgencias registradas.\n");
				return;
			}

			areaResultado.append("URGENCIAS REGISTRADAS\n");
			for (String urgencia : urgencias) {
				areaResultado.append(urgencia + "\n");
			}
		}

		areaResultado.append("---------------------------------------------\n");
	}

	private String obtenerTipoRegistro() {
		Object seleccionado = cmbTipoRegistro.getSelectedItem();
		if (seleccionado == null) {
			mostrarMensaje("Selecciona un tipo de registro.");
			return null;
		}
		return seleccionado.toString();
	}

	private Consulta construirConsulta(boolean usarIdActual) {
		String folioPacienteTexto = txtFolioPaciente.getText().trim();
		String folioMedicoTexto = txtFolioMedico.getText().trim();
		String fecha = txtFecha.getText().trim();

		if (validador.camposVacios(folioPacienteTexto, folioMedicoTexto, fecha)) {
			mostrarMensaje("Todos los campos de consulta son obligatorios.");
			return null;
		}

		if (!validador.esNumeroValido(folioPacienteTexto) || !validador.esNumeroValido(folioMedicoTexto)) {
			mostrarMensaje("Los folios deben ser numéricos.");
			return null;
		}

		if (!fecha.matches("\\d{4}-\\d{2}-\\d{2}")) {
			mostrarMensaje("La fecha debe tener formato YYYY-MM-DD.");
			return null;
		}

		int id = usarIdActual ? consultaService.obtenerSiguienteId() : obtenerIdActualOError();
		if (id == -1) {
			return null;
		}

		return new Consulta(id, Integer.parseInt(folioPacienteTexto), Integer.parseInt(folioMedicoTexto), fecha);
	}

	private Urgencia construirUrgencia(boolean usarIdActual) {
		String folioPacienteTexto = txtFolioPaciente.getText().trim();
		String folioMedicoTexto = txtFolioMedico.getText().trim();
		String fecha = txtFecha.getText().trim();
		Object tipoUrgenciaSeleccionado = cmbTipoUrgencia.getSelectedItem();

		if (validador.camposVacios(folioPacienteTexto, folioMedicoTexto, fecha)) {
			mostrarMensaje("Todos los campos de urgencia son obligatorios.");
			return null;
		}

		if (!validador.esNumeroValido(folioPacienteTexto) || !validador.esNumeroValido(folioMedicoTexto)) {
			mostrarMensaje("Los folios deben ser numéricos.");
			return null;
		}

		if (!fecha.matches("\\d{4}-\\d{2}-\\d{2}")) {
			mostrarMensaje("La fecha debe tener formato YYYY-MM-DD.");
			return null;
		}

		if (tipoUrgenciaSeleccionado == null) {
			mostrarMensaje("Selecciona el tipo de urgencia.");
			return null;
		}

		int id = usarIdActual ? urgenciaService.obtenerSiguienteId() : obtenerIdActualOError();
		if (id == -1) {
			return null;
		}

		int tipoUrgencia = Integer.parseInt(tipoUrgenciaSeleccionado.toString());
		return new Urgencia(id, Integer.parseInt(folioPacienteTexto), Integer.parseInt(folioMedicoTexto), tipoUrgencia, fecha);
	}

	private int obtenerIdActualOError() {
		String idTexto = txtId.getText().trim();
		if (idTexto.isEmpty()) {
			mostrarMensaje("No hay un ID activo.");
			return -1;
		}

		try {
			return Integer.parseInt(idTexto);
		} catch (NumberFormatException ex) {
			mostrarMensaje("El ID actual no es válido.");
			return -1;
		}
	}

	private void mostrarConsultaEnFormulario(Consulta consulta) {
		txtId.setText(String.valueOf(consulta.getId()));
		cmbTipoRegistro.setSelectedItem(TIPO_CONSULTA);
		txtFolioPaciente.setText(String.valueOf(consulta.getFolio_paciente()));
		txtFolioMedico.setText(String.valueOf(consulta.getFolio_medico()));
		txtFecha.setText(consulta.getFecha());
		txtBuscarId.setText(String.valueOf(consulta.getId()));

		areaResultado.append("Consulta encontrada\n");
		areaResultado.append(resumenConsulta(consulta));
		areaResultado.append("---------------------------------------------\n");
	}

	private void mostrarUrgenciaEnFormulario(Urgencia urgencia) {
		txtId.setText(String.valueOf(urgencia.getId()));
		cmbTipoRegistro.setSelectedItem(TIPO_URGENCIA);
		txtFolioPaciente.setText(String.valueOf(urgencia.getFolio_paciente()));
		txtFolioMedico.setText(String.valueOf(urgencia.getFolio_medico()));
		txtFecha.setText(urgencia.getFecha());
		cmbTipoUrgencia.setSelectedItem(String.valueOf(urgencia.getTipo_urgencia()));
		txtBuscarId.setText(String.valueOf(urgencia.getId()));

		areaResultado.append("Urgencia encontrada\n");
		areaResultado.append(resumenUrgencia(urgencia));
		areaResultado.append("---------------------------------------------\n");
	}

	private String resumenConsulta(Consulta consulta) {
		return "ID: " + consulta.getId() + "\n"
				+ "Folio paciente: " + consulta.getFolio_paciente() + "\n"
				+ "Folio médico: " + consulta.getFolio_medico() + "\n"
				+ "Fecha: " + consulta.getFecha() + "\n";
	}

	private String resumenUrgencia(Urgencia urgencia) {
		return "ID: " + urgencia.getId() + "\n"
				+ "Folio paciente: " + urgencia.getFolio_paciente() + "\n"
				+ "Folio médico: " + urgencia.getFolio_medico() + "\n"
				+ "Tipo urgencia: " + urgencia.getTipo_urgencia() + "\n"
				+ "Fecha: " + urgencia.getFecha() + "\n";
	}

	private void limpiarCampos() {
		limpiarCampos(true);
	}

	private void limpiarCampos(boolean limpiarResultado) {
		cmbTipoRegistro.setSelectedIndex(0);
		txtFolioPaciente.setText("");
		txtFolioMedico.setText("");
		txtFecha.setText("");
		cmbTipoUrgencia.setSelectedIndex(0);
		txtBuscarId.setText("");
		if (limpiarResultado) {
			areaResultado.setText("");
		}
		cargarSiguienteId();
		actualizarEstadoCampos();
	}

	private void cargarSiguienteId() {
		String tipoRegistro = obtenerTipoRegistroSilencioso();
		if (TIPO_URGENCIA.equals(tipoRegistro)) {
			txtId.setText(String.valueOf(urgenciaService.obtenerSiguienteId()));
		} else {
			txtId.setText(String.valueOf(consultaService.obtenerSiguienteId()));
		}
	}

	private String obtenerTipoRegistroSilencioso() {
		Object seleccionado = cmbTipoRegistro.getSelectedItem();
		return seleccionado != null ? seleccionado.toString() : TIPO_CONSULTA;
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
