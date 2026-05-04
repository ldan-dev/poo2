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
import javax.swing.JPasswordField;

/**
 * Universidad de Guanajuato - DICIS
 * Carrera: Licenciatura en Ingeniería de Datos e Inteligencia Artificial
 * * @author Leonardo Daniel Aviña Neri
 * @fecha Apr 30, 2026
 * @uda Programación Orientada A Objetos 2
 * @descripcion: [...]
 * 
 * 
 */


public class VentanaPaciente extends JPanel {

	private final PacienteService pacienteService;
	private final Validador validador;

	private JTextField txtFolio;
	private JTextField txtNombre;
	private JTextField txtEdad;
	private JComboBox<String> cmbSexo;
	private JTextField txtTipoSanguineo;
	private JTextField txtTelefono;
	private JTextField txtDireccion;
	private JTextField txtBuscarFolio;
	private JTextArea areaResultado;

	private static final String[] SEXOS = {"Masculino", "Femenino", "Otro"};

	public VentanaPaciente() {
		this.pacienteService = new PacienteService();
		this.validador = new Validador();
		inicializarComponentes();
		cargarSiguienteFolio();
	}

	private void inicializarComponentes() {
		setLayout(new BorderLayout(18, 18));
		setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		JLabel titulo = new JLabel("Gestión de pacientes", JLabel.CENTER);
		titulo.setFont(new Font("SansSerif", Font.BOLD, 30));
		add(titulo, BorderLayout.NORTH);

		JPanel panelFormulario = new JPanel(new GridLayout(7, 2, 12, 12));
		panelFormulario.setBorder(BorderFactory.createTitledBorder("Datos del paciente"));

		txtFolio = new JTextField();
		txtFolio.setEditable(false);
		txtNombre = new JTextField();
		txtEdad = new JTextField();
		cmbSexo = new JComboBox<>(SEXOS);
		txtTipoSanguineo = new JTextField();
		txtTelefono = new JTextField();
		txtDireccion = new JTextField();
		txtBuscarFolio = new JTextField();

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
		txtFolio.setFont(fuente);
		txtNombre.setFont(fuente);
		txtEdad.setFont(fuente);
		cmbSexo.setFont(fuente);
		txtTipoSanguineo.setFont(fuente);
		txtTelefono.setFont(fuente);
		txtDireccion.setFont(fuente);
		txtBuscarFolio.setFont(fuente);

		panelFormulario.add(new JLabel("Folio:"));
		panelFormulario.add(txtFolio);
		panelFormulario.add(new JLabel("Nombre:"));
		panelFormulario.add(txtNombre);
		panelFormulario.add(new JLabel("Edad:"));
		panelFormulario.add(txtEdad);
		panelFormulario.add(new JLabel("Sexo:"));
		panelFormulario.add(cmbSexo);
		panelFormulario.add(new JLabel("Tipo sanguíneo:"));
		panelFormulario.add(txtTipoSanguineo);
		panelFormulario.add(new JLabel("Teléfono:"));
		panelFormulario.add(txtTelefono);
		panelFormulario.add(new JLabel("Dirección:"));
		panelFormulario.add(txtDireccion);

		JPanel panelAcciones = new JPanel(new GridLayout(2, 3, 10, 10));
		panelAcciones.add(btnRegistrar);
		panelAcciones.add(btnDuplicar);
		panelAcciones.add(btnGuardarExcel);
		panelAcciones.add(btnLimpiar);
		panelAcciones.add(btnBuscar);
		panelAcciones.add(btnListar);

		JPanel panelBusqueda = new JPanel(new GridLayout(1, 2, 10, 10));
		panelBusqueda.setBorder(BorderFactory.createTitledBorder("Buscar registro"));
		panelBusqueda.add(new JLabel("Folio a buscar:"));
		panelBusqueda.add(txtBuscarFolio);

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

		btnRegistrar.addActionListener(e -> registrarPaciente());
		btnDuplicar.addActionListener(e -> duplicarExpediente());
		btnGuardarExcel.addActionListener(e -> guardarExcel());
		btnLimpiar.addActionListener(e -> limpiarCampos());
		btnBuscar.addActionListener(e -> buscarPaciente());
		btnListar.addActionListener(e -> listarPacientes());
	}

	private void registrarPaciente() {
		String nombre = txtNombre.getText().trim();
		String edad = txtEdad.getText().trim();
		String sexo = cmbSexo.getSelectedItem() != null ? cmbSexo.getSelectedItem().toString() : "";
		String tipoSanguineo = txtTipoSanguineo.getText().trim();
		String telefono = txtTelefono.getText().trim();
		String direccion = txtDireccion.getText().trim();

		if (validador.camposVacios(nombre, edad, sexo, tipoSanguineo, telefono, direccion)) {
			mostrarMensaje("Todos los campos son obligatorios.");
			return;
		}

		if (!validador.esTextoValido(nombre) || !validador.esTextoValido(tipoSanguineo)) {
			mostrarMensaje("Nombre y tipo sanguíneo no pueden estar vacíos.");
			return;
		}

		int edadNumerica;
		try {
			edadNumerica = Integer.parseInt(edad);
		} catch (NumberFormatException ex) {
			mostrarMensaje("La edad debe ser numérica.");
			return;
		}

		if (!validador.esNumeroValido(edadNumerica)) {
			mostrarMensaje("La edad debe ser un número mayor a cero.");
			return;
		}

		if (!telefono.matches("[0-9+\\-\\s]{7,}")) {
			mostrarMensaje("El teléfono no tiene un formato válido.");
			return;
		}

		int folio = pacienteService.obtenerSiguienteId();
		Paciente paciente = new Paciente(folio, nombre, edad, sexo, tipoSanguineo, telefono, direccion);

		try {
			pacienteService.guardarPaciente(paciente);
			txtFolio.setText(String.valueOf(folio));
			areaResultado.append(resumenPaciente(paciente));
			areaResultado.append("---------------------------------------------\n");
			mostrarMensaje("Paciente registrado correctamente.");
			limpiarCampos(false);
			cargarSiguienteFolio();
		} catch (IOException ex) {
			mostrarMensaje("Ocurrió un error al guardar el paciente.\n" + ex.getMessage());
		}
	}

	private void duplicarExpediente() {
		Paciente pacienteBase = leerPacienteDesdeFormulario(true);
		if (pacienteBase == null) {
			return;
		}

		int nuevoFolio = pacienteService.obtenerSiguienteId();
		Paciente duplicado = new Paciente(pacienteBase);
		duplicado.setFolio(nuevoFolio);

		try {
			pacienteService.guardarPaciente(duplicado);
			txtFolio.setText(String.valueOf(nuevoFolio));
			areaResultado.append("Expediente duplicado\n");
			areaResultado.append(resumenPaciente(duplicado));
			areaResultado.append("---------------------------------------------\n");
			mostrarMensaje("Expediente duplicado correctamente.");
			cargarSiguienteFolio();
		} catch (IOException ex) {
			mostrarMensaje("Ocurrió un error al duplicar el expediente.\n" + ex.getMessage());
		}
	}

	private void guardarExcel() {
		Paciente paciente = leerPacienteDesdeFormulario(false);
		if (paciente == null) {
			return;
		}

		try {
			if (!pacienteService.actualizarPaciente(paciente)) {
				pacienteService.guardarPaciente(paciente);
			}
			areaResultado.append("Paciente guardado en Excel\n");
			areaResultado.append(resumenPaciente(paciente));
			areaResultado.append("---------------------------------------------\n");
			mostrarMensaje("Paciente guardado en Excel correctamente.");
			cargarSiguienteFolio();
		} catch (IOException ex) {
			mostrarMensaje("Ocurrió un error al guardar en Excel.\n" + ex.getMessage());
		}
	}

	private void buscarPaciente() {
		String folioTexto = txtBuscarFolio.getText().trim();
		if (folioTexto.isEmpty()) {
			mostrarMensaje("Escribe un folio para buscar.");
			return;
		}

		int folio;
		try {
			folio = Integer.parseInt(folioTexto);
		} catch (NumberFormatException ex) {
			mostrarMensaje("El folio debe ser numérico.");
			return;
		}

		Paciente paciente = pacienteService.buscarPacientePorFolio(folio);
		if (paciente == null) {
			mostrarMensaje("No se encontró el paciente.");
			return;
		}

		mostrarEnFormulario(paciente);
	}

	private void listarPacientes() {
		List<String> pacientes = pacienteService.obtenerPacientesRegistrados();
		if (pacientes.isEmpty()) {
			areaResultado.append("No hay pacientes registrados.\n");
			return;
		}

		areaResultado.append("PACIENTES REGISTRADOS\n");
		for (String paciente : pacientes) {
			areaResultado.append(paciente + "\n");
		}
		areaResultado.append("---------------------------------------------\n");
	}

	private Paciente leerPacienteDesdeFormulario(boolean usarFolioActual) {
		String nombre = txtNombre.getText().trim();
		String edad = txtEdad.getText().trim();
		String sexo = cmbSexo.getSelectedItem() != null ? cmbSexo.getSelectedItem().toString() : "";
		String tipoSanguineo = txtTipoSanguineo.getText().trim();
		String telefono = txtTelefono.getText().trim();
		String direccion = txtDireccion.getText().trim();

		if (validador.camposVacios(nombre, edad, sexo, tipoSanguineo, telefono, direccion)) {
			mostrarMensaje("Todos los campos son obligatorios.");
			return null;
		}

		if (!validador.esTextoValido(nombre) || !validador.esTextoValido(tipoSanguineo)) {
			mostrarMensaje("Nombre y tipo sanguíneo no pueden estar vacíos.");
			return null;
		}

		int edadNumerica;
		try {
			edadNumerica = Integer.parseInt(edad);
		} catch (NumberFormatException ex) {
			mostrarMensaje("La edad debe ser numérica.");
			return null;
		}

		if (!validador.esNumeroValido(edadNumerica)) {
			mostrarMensaje("La edad debe ser un número mayor a cero.");
			return null;
		}

		if (!telefono.matches("[0-9+\\-\\s]{7,}")) {
			mostrarMensaje("El teléfono no tiene un formato válido.");
			return null;
		}

		int folio = usarFolioActual ? obtenerFolioActualOError() : pacienteService.obtenerSiguienteId();
		if (folio == -1) {
			return null;
		}

		return new Paciente(folio, nombre, edad, sexo, tipoSanguineo, telefono, direccion);
	}

	private int obtenerFolioActualOError() {
		String folioTexto = txtFolio.getText().trim();
		if (folioTexto.isEmpty()) {
			mostrarMensaje("No hay un folio activo.");
			return -1;
		}

		try {
			return Integer.parseInt(folioTexto);
		} catch (NumberFormatException ex) {
			mostrarMensaje("El folio actual no es válido.");
			return -1;
		}
	}

	private void mostrarEnFormulario(Paciente paciente) {
		txtFolio.setText(String.valueOf(paciente.getFolio()));
		txtNombre.setText(paciente.getNombre());
		txtEdad.setText(paciente.getEdad());
		cmbSexo.setSelectedItem(paciente.getSexo());
		txtTipoSanguineo.setText(paciente.getTipoSanguineo());
		txtTelefono.setText(paciente.getTelefono());
		txtDireccion.setText(paciente.getDireccion());
		txtBuscarFolio.setText(String.valueOf(paciente.getFolio()));

		areaResultado.append("Paciente encontrado\n");
		areaResultado.append(resumenPaciente(paciente));
		areaResultado.append("---------------------------------------------\n");
	}

	private String resumenPaciente(Paciente paciente) {
		return "Folio: " + paciente.getFolio() + "\n"
				+ "Nombre: " + paciente.getNombre() + "\n"
				+ "Edad: " + paciente.getEdad() + "\n"
				+ "Sexo: " + paciente.getSexo() + "\n"
				+ "Tipo sanguíneo: " + paciente.getTipoSanguineo() + "\n"
				+ "Teléfono: " + paciente.getTelefono() + "\n"
				+ "Dirección: " + paciente.getDireccion() + "\n";
	}

	private void limpiarCampos() {
		limpiarCampos(true);
	}

	private void limpiarCampos(boolean limpiarResultado) {
		txtNombre.setText("");
		txtEdad.setText("");
		cmbSexo.setSelectedIndex(0);
		txtTipoSanguineo.setText("");
		txtTelefono.setText("");
		txtDireccion.setText("");
		txtBuscarFolio.setText("");
		if (limpiarResultado) {
			areaResultado.setText("");
		}
		cargarSiguienteFolio();
	}

	private void cargarSiguienteFolio() {
		txtFolio.setText(String.valueOf(pacienteService.obtenerSiguienteId()));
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
