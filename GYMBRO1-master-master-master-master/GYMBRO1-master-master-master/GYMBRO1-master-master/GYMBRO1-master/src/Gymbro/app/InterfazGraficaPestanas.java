package Gymbro.app;

import Gymbro.logica.*;
import Gymbro.modelo.*;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class InterfazGraficaPestanas extends JFrame {
    private GestorUsuarios gestorUsuarios;
    private GestorMembresias gestorMembresias;
    private GestorRutinas gestorRutinas;
    private Usuario usuarioActivo;

    private JTabbedPane tabbedPane;
    private JLabel labelEstadoUsuario;
    private JButton btnCerrarSesion;

    private static final Color COLOR_PRIMARIO = new Color(0, 102, 204);
    private static final Color COLOR_FONDO = new Color(245, 245, 245);
    private static final Color COLOR_EXITO = new Color(76, 175, 80);
    private static final Color COLOR_ERROR = new Color(244, 67, 54);

    public InterfazGraficaPestanas() {
        initializeGestores();

        setTitle("GYMBRO - Sistema de Gestión de Gimnasio");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setResizable(true);

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(COLOR_FONDO);

        // Panel superior
        JPanel panelSuperior = crearPanelSuperior();
        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);

        // Panel de pestañas
        tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        tabbedPane.setBackground(COLOR_FONDO);
        crearPestanas();
        panelPrincipal.add(tabbedPane, BorderLayout.CENTER);

        // Panel inferior
        JPanel panelInferior = crearPanelInferior();
        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);

        add(panelPrincipal);
        setVisible(true);
    }

    private void initializeGestores() {
        gestorUsuarios = new GestorUsuarios();
        gestorMembresias = new GestorMembresias();
        gestorRutinas = new GestorRutinas();
        usuarioActivo = null;
    }

    private JPanel crearPanelSuperior() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_PRIMARIO);
        panel.setPreferredSize(new Dimension(0, 70));
        panel.setBorder(new EmptyBorder(10, 20, 10, 20));

        JLabel titulo = new JLabel("🏋️ GYMBRO - Sistema de Gestión de Gimnasio");
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(Color.WHITE);
        panel.add(titulo, BorderLayout.WEST);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        panelBotones.setBackground(COLOR_PRIMARIO);

        JButton btnCerrarSesion = new JButton("Cerrar Sesión");
        btnCerrarSesion.setName("btnCerrar");
        btnCerrarSesion.setBackground(COLOR_ERROR);
        btnCerrarSesion.setForeground(Color.WHITE);
        btnCerrarSesion.setFont(new Font("Arial", Font.BOLD, 11));
        btnCerrarSesion.setEnabled(false);
        btnCerrarSesion.addActionListener(e -> cerrarSesion(btnCerrarSesion));
        panelBotones.add(btnCerrarSesion);

        JButton btnSalir = new JButton("Salir");
        btnSalir.setBackground(new Color(100, 100, 100));
        btnSalir.setForeground(Color.WHITE);
        btnSalir.setFont(new Font("Arial", Font.BOLD, 11));
        btnSalir.addActionListener(e -> salirDelSistema());
        panelBotones.add(btnSalir);

        panel.add(panelBotones, BorderLayout.EAST);

        return panel;
    }

    private void crearPestanas() {
        tabbedPane.addTab("Inicio Sesión", new PestanaInicioSesion());
        tabbedPane.addTab("Registro", new PestanaRegistro());
        tabbedPane.addTab("Datos Físicos", new PestanaDatosFisicos());
        tabbedPane.addTab("Objetivos", new PestanaObjetivos());
        tabbedPane.addTab("Nivel Rutina", new PestanaNivelRutina());
        tabbedPane.addTab("Rutinas", new PestanaRutinas());
        tabbedPane.addTab("Coach", new PestanaCoach());
        tabbedPane.addTab("Mejorar Rutina", new PestanaMejorarRutina());
        tabbedPane.addTab("Asistencia", new PestanaAsistencia());
        tabbedPane.addTab("Cumplimiento", new PestanaCumplimiento());
        tabbedPane.addTab("Membresía", new PestanaMembresia());
    }

    private JPanel crearPanelInferior() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(220, 220, 220));
        panel.setBorder(new EmptyBorder(5, 10, 5, 10));

        labelEstadoUsuario = new JLabel("Estado: Sistema listo");
        labelEstadoUsuario.setFont(new Font("Arial", Font.PLAIN, 11));
        panel.add(labelEstadoUsuario, BorderLayout.WEST);

        JLabel labelVersion = new JLabel("GYMBRO v1.0");
        labelVersion.setFont(new Font("Arial", Font.PLAIN, 10));
        labelVersion.setHorizontalAlignment(JLabel.RIGHT);
        panel.add(labelVersion, BorderLayout.EAST);

        return panel;
    }

    private void actualizarEstado(String mensaje) {
        labelEstadoUsuario.setText("Estado: " + mensaje);
    }

    private void cerrarSesion(JButton btnCerrar) {
        try {
            gestorUsuarios.cerrarSesion();
            usuarioActivo = null;
            btnCerrar.setEnabled(false);
            tabbedPane.setSelectedIndex(0);
            actualizarEstado("Sesión cerrada");
            JOptionPane.showMessageDialog(this,
                    "Sesión cerrada correctamente.",
                    "Información",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void salirDelSistema() {
        int resultado = JOptionPane.showConfirmDialog(this,
                "¿Está seguro de que desea salir?",
                "Confirmar Salida",
                JOptionPane.YES_NO_OPTION);
        if (resultado == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    // ============ PESTAÑA: INICIO DE SESIÓN ============
    private class PestanaInicioSesion extends JPanel {
        private JTextField txtEmail;
        private JPasswordField txtContrasena;
        private JButton btnCerrarSesion;

        public PestanaInicioSesion() {
            setBackground(COLOR_FONDO);
            setLayout(new BorderLayout());
            setBorder(new EmptyBorder(40, 40, 40, 40));

            JLabel titulo = new JLabel("Iniciar Sesión");
            titulo.setFont(new Font("Arial", Font.BOLD, 20));
            titulo.setForeground(COLOR_PRIMARIO);
            add(titulo, BorderLayout.NORTH);

            JPanel panelFormulario = new JPanel();
            panelFormulario.setBackground(COLOR_FONDO);
            panelFormulario.setLayout(new BoxLayout(panelFormulario, BoxLayout.Y_AXIS));
            panelFormulario.setMaximumSize(new Dimension(400, 300));
            panelFormulario.setBorder(new EmptyBorder(20, 0, 20, 0));

            // Email
            JPanel panelEmail = new JPanel(new BorderLayout());
            panelEmail.setBackground(COLOR_FONDO);
            panelEmail.setMaximumSize(new Dimension(400, 40));
            JLabel lblEmail = new JLabel("Email:");
            lblEmail.setPreferredSize(new Dimension(100, 30));
            txtEmail = new JTextField();
            panelEmail.add(lblEmail, BorderLayout.WEST);
            panelEmail.add(txtEmail, BorderLayout.CENTER);
            panelFormulario.add(panelEmail);

            panelFormulario.add(Box.createVerticalStrut(15));

            // Contraseña
            JPanel panelContrasena = new JPanel(new BorderLayout());
            panelContrasena.setBackground(COLOR_FONDO);
            panelContrasena.setMaximumSize(new Dimension(400, 40));
            JLabel lblContrasena = new JLabel("Contraseña:");
            lblContrasena.setPreferredSize(new Dimension(100, 30));
            txtContrasena = new JPasswordField();
            panelContrasena.add(lblContrasena, BorderLayout.WEST);
            panelContrasena.add(txtContrasena, BorderLayout.CENTER);
            panelFormulario.add(panelContrasena);

            panelFormulario.add(Box.createVerticalStrut(25));

            // Botones
            JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
            panelBotones.setBackground(COLOR_FONDO);
            panelBotones.setMaximumSize(new Dimension(400, 50));

            JButton btnIniciar = new JButton("Iniciar Sesión");
            btnIniciar.setBackground(COLOR_EXITO);
            btnIniciar.setForeground(Color.WHITE);
            btnIniciar.setFont(new Font("Arial", Font.BOLD, 12));
            btnIniciar.setPreferredSize(new Dimension(130, 40));
            btnIniciar.addActionListener(e -> iniciarSesion());
            panelBotones.add(btnIniciar);

            JButton btnLimpiar = new JButton("Limpiar");
            btnLimpiar.setBackground(new Color(150, 150, 150));
            btnLimpiar.setForeground(Color.WHITE);
            btnLimpiar.setFont(new Font("Arial", Font.BOLD, 12));
            btnLimpiar.setPreferredSize(new Dimension(130, 40));
            btnLimpiar.addActionListener(e -> {
                txtEmail.setText("");
                txtContrasena.setText("");
            });
            panelBotones.add(btnLimpiar);

            panelFormulario.add(panelBotones);

            JPanel panelCentral = new JPanel();
            panelCentral.setBackground(COLOR_FONDO);
            panelCentral.add(panelFormulario);

            add(panelCentral, BorderLayout.CENTER);
        }

        private void iniciarSesion() {
            try {
                String email = txtEmail.getText().trim();
                String contrasena = new String(txtContrasena.getPassword());

                if (email.isEmpty() || contrasena.isEmpty()) {
                    throw new IllegalArgumentException("Email y contraseña son obligatorios.");
                }

                if (!email.contains("@")) {
                    throw new IllegalArgumentException("El email debe contener '@'.");
                }

                gestorUsuarios.iniciarSesion(email, contrasena);
                usuarioActivo = gestorUsuarios.getUsuarioActivo();

                JOptionPane.showMessageDialog(InterfazGraficaPestanas.this,
                        "¡Bienvenido " + usuarioActivo.getNombreDelUsuario() + "!",
                        "Sesión Iniciada",
                        JOptionPane.INFORMATION_MESSAGE);

                txtEmail.setText("");
                txtContrasena.setText("");

                // Habilitar botón cerrar sesión
                for (Component comp : InterfazGraficaPestanas.this.getContentPane().getComponents()) {
                    buscarYHabilitarBoton(comp);
                }

                actualizarEstado("Sesión iniciada: " + usuarioActivo.getNombreDelUsuario());

            } catch (Exception e) {
                JOptionPane.showMessageDialog(InterfazGraficaPestanas.this,
                        "Error: " + e.getMessage(),
                        "Error de Sesión",
                        JOptionPane.ERROR_MESSAGE);
            }
        }

        private void buscarYHabilitarBoton(Component comp) {
            if (comp instanceof JButton && comp.getName() != null && comp.getName().equals("btnCerrar")) {
                ((JButton) comp).setEnabled(true);
            } else if (comp instanceof Container) {
                for (Component child : ((Container) comp).getComponents()) {
                    buscarYHabilitarBoton(child);
                }
            }
        }
    }

    // ============ PESTAÑA: REGISTRO ============
    private class PestanaRegistro extends JPanel {
        private JTextField txtNombre, txtEmail, txtContrasena, txtPeso, txtAltura;
        private JComboBox<String> cmbGenero, cmbCondicion, cmbMembresia, cmbObjetivo;
        private JList<String> listaDias;
        private DefaultListModel<String> modeloDias;
        private JTextField txtTarjeta, txtCodigo;
        private JLabel labelTarjeta, labelCodigo;

        public PestanaRegistro() {
            setBackground(COLOR_FONDO);
            setLayout(new BorderLayout());
            setBorder(new EmptyBorder(20, 20, 20, 20));

            JLabel titulo = new JLabel("Registrar Nuevo Usuario");
            titulo.setFont(new Font("Arial", Font.BOLD, 20));
            titulo.setForeground(COLOR_PRIMARIO);
            add(titulo, BorderLayout.NORTH);

            JPanel panelFormulario = new JPanel();
            panelFormulario.setBackground(COLOR_FONDO);
            panelFormulario.setLayout(new BoxLayout(panelFormulario, BoxLayout.Y_AXIS));
            panelFormulario.setBorder(new EmptyBorder(10, 0, 10, 0));

            // Nombre
            agregarCampoTexto(panelFormulario, "Nombre:", null);
            txtNombre = (JTextField) obtenerUltimoTextField(panelFormulario);

            panelFormulario.add(Box.createVerticalStrut(10));

            // Email
            agregarCampoTexto(panelFormulario, "Email:", null);
            txtEmail = (JTextField) obtenerUltimoTextField(panelFormulario);

            panelFormulario.add(Box.createVerticalStrut(10));

            // Contraseña
            JPanel panelContrasena = new JPanel(new BorderLayout());
            panelContrasena.setBackground(COLOR_FONDO);
            JLabel lblContrasena = new JLabel("Contraseña:");
            lblContrasena.setPreferredSize(new Dimension(100, 30));
            txtContrasena = new JPasswordField();
            panelContrasena.add(lblContrasena, BorderLayout.WEST);
            panelContrasena.add(txtContrasena, BorderLayout.CENTER);
            panelFormulario.add(panelContrasena);

            panelFormulario.add(Box.createVerticalStrut(10));

            // Peso
            agregarCampoTexto(panelFormulario, "Peso (kg):", null);
            txtPeso = (JTextField) obtenerUltimoTextField(panelFormulario);

            panelFormulario.add(Box.createVerticalStrut(10));

            // Altura
            agregarCampoTexto(panelFormulario, "Altura (cm):", null);
            txtAltura = (JTextField) obtenerUltimoTextField(panelFormulario);

            panelFormulario.add(Box.createVerticalStrut(10));

            // Género
            agregarComboBox(panelFormulario, "Género:", new String[]{"MASCULINO", "FEMENINO", "OTRO"});
            cmbGenero = (JComboBox<String>) obtenerUltimoComboBox(panelFormulario);

            panelFormulario.add(Box.createVerticalStrut(10));

            // Condición Especial
            agregarComboBox(panelFormulario, "Condición Especial:",
                new String[]{"NINGUNA", "ESPALDA", "RESPIRATORIA", "RODILLA", "HOMBRO", "CODO", "CADERA"});
            cmbCondicion = (JComboBox<String>) obtenerUltimoComboBox(panelFormulario);

            panelFormulario.add(Box.createVerticalStrut(10));

            // Objetivo
            agregarComboBox(panelFormulario, "Objetivo:", obtenerObjetivosString());
            cmbObjetivo = (JComboBox<String>) obtenerUltimoComboBox(panelFormulario);

            panelFormulario.add(Box.createVerticalStrut(10));

            // Membresía
            agregarComboBox(panelFormulario, "Membresía:", new String[]{"GRATIS", "PREMIUM"});
            cmbMembresia = (JComboBox<String>) obtenerUltimoComboBox(panelFormulario);
            cmbMembresia.addActionListener(e -> actualizarCamposPago());

            panelFormulario.add(Box.createVerticalStrut(10));

            // Tarjeta
            JPanel panelTarjeta = new JPanel(new BorderLayout());
            panelTarjeta.setBackground(COLOR_FONDO);
            labelTarjeta = new JLabel("Tarjeta:");
            labelTarjeta.setPreferredSize(new Dimension(100, 30));
            txtTarjeta = new JTextField();
            panelTarjeta.add(labelTarjeta, BorderLayout.WEST);
            panelTarjeta.add(txtTarjeta, BorderLayout.CENTER);
            panelTarjeta.setVisible(false);
            panelFormulario.add(panelTarjeta);

            panelFormulario.add(Box.createVerticalStrut(10));

            // Código
            JPanel panelCodigo = new JPanel(new BorderLayout());
            panelCodigo.setBackground(COLOR_FONDO);
            labelCodigo = new JLabel("Código:");
            labelCodigo.setPreferredSize(new Dimension(100, 30));
            txtCodigo = new JTextField();
            panelCodigo.add(labelCodigo, BorderLayout.WEST);
            panelCodigo.add(txtCodigo, BorderLayout.CENTER);
            panelCodigo.setVisible(false);
            panelFormulario.add(panelCodigo);

            panelFormulario.add(Box.createVerticalStrut(10));

            // Días de entrenamiento
            JLabel lblDias = new JLabel("Días de Entrenamiento:");
            panelFormulario.add(lblDias);

            modeloDias = new DefaultListModel<>();
            String[] dias = {"LUNES", "MARTES", "MIERCOLES", "JUEVES", "VIERNES", "SABADO", "DOMINGO"};
            for (String dia : dias) {
                modeloDias.addElement(dia);
            }
            listaDias = new JList<>(modeloDias);
            listaDias.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
            listaDias.setPreferredSize(new Dimension(0, 100));
            panelFormulario.add(new JScrollPane(listaDias));

            panelFormulario.add(Box.createVerticalStrut(20));

            // Botones
            JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
            panelBotones.setBackground(COLOR_FONDO);

            JButton btnRegistrar = new JButton("Registrar");
            btnRegistrar.setBackground(COLOR_EXITO);
            btnRegistrar.setForeground(Color.WHITE);
            btnRegistrar.setFont(new Font("Arial", Font.BOLD, 12));
            btnRegistrar.setPreferredSize(new Dimension(120, 40));
            btnRegistrar.addActionListener(e -> registrarUsuario());
            panelBotones.add(btnRegistrar);

            JButton btnLimpiar = new JButton("Limpiar");
            btnLimpiar.setBackground(new Color(150, 150, 150));
            btnLimpiar.setForeground(Color.WHITE);
            btnLimpiar.setFont(new Font("Arial", Font.BOLD, 12));
            btnLimpiar.setPreferredSize(new Dimension(120, 40));
            btnLimpiar.addActionListener(e -> limpiarFormulario());
            panelBotones.add(btnLimpiar);

            panelFormulario.add(panelBotones);

            JScrollPane scrollPane = new JScrollPane(panelFormulario);
            scrollPane.setBackground(COLOR_FONDO);
            add(scrollPane, BorderLayout.CENTER);
        }

        private void actualizarCamposPago() {
            boolean isPremium = cmbMembresia.getSelectedItem().equals("PREMIUM");
            labelTarjeta.getParent().setVisible(isPremium);
            labelCodigo.getParent().setVisible(isPremium);
        }

        private void registrarUsuario() {
            try {
                String nombre = txtNombre.getText().trim();
                String email = txtEmail.getText().trim();
                String contrasena = txtContrasena.getText();
                String pesoStr = txtPeso.getText().trim();
                String alturaStr = txtAltura.getText().trim();
                String genero = (String) cmbGenero.getSelectedItem();
                String condicion = (String) cmbCondicion.getSelectedItem();
                String objetivo = (String) cmbObjetivo.getSelectedItem();
                String tipoMembresia = (String) cmbMembresia.getSelectedItem();

                if (nombre.isEmpty() || email.isEmpty() || contrasena.isEmpty() ||
                    pesoStr.isEmpty() || alturaStr.isEmpty()) {
                    throw new IllegalArgumentException("Todos los campos son obligatorios.");
                }

                if (!email.contains("@")) {
                    throw new IllegalArgumentException("El email debe contener '@'.");
                }

                double peso = Double.parseDouble(pesoStr);
                double altura = Double.parseDouble(alturaStr);

                if (peso <= 0 || altura <= 0) {
                    throw new IllegalArgumentException("Peso y altura deben ser mayores a 0.");
                }

                DatosFisicos datosFisicos = new DatosFisicos(peso, altura, genero, condicion);

                Membresia membresia;
                if (tipoMembresia.equals("PREMIUM")) {
                    String tarjeta = txtTarjeta.getText().trim();
                    String codigo = txtCodigo.getText().trim();

                    if (tarjeta.isEmpty() || codigo.isEmpty()) {
                        throw new IllegalArgumentException("Tarjeta y código son obligatorios para Premium.");
                    }

                    if (!soloNumeros(tarjeta) || !soloNumeros(codigo)) {
                        throw new IllegalArgumentException("Tarjeta y código deben contener solo números.");
                    }

                    membresia = gestorMembresias.seleccionarMembresia("PREMIUM", tarjeta, codigo);
                } else {
                    membresia = gestorMembresias.crearMembresiaBasica();
                }

                ObjetivoUsuario objetivoEnum = ObjetivoUsuario.valueOf(objetivo);
                Usuario usuario = new Usuario(nombre, email, contrasena, datosFisicos, membresia, objetivoEnum);

                int[] indicesDias = listaDias.getSelectedIndices();
                if (indicesDias.length == 0) {
                    throw new IllegalArgumentException("Debe seleccionar al menos un día de entrenamiento.");
                }

                for (int indice : indicesDias) {
                    usuario.agregarDiaDeEntrenamientoSeleccionado(modeloDias.getElementAt(indice));
                }

                gestorUsuarios.registrarUsuario(usuario);

                JOptionPane.showMessageDialog(InterfazGraficaPestanas.this,
                        "Usuario registrado correctamente.",
                        "Registro Exitoso",
                        JOptionPane.INFORMATION_MESSAGE);

                limpiarFormulario();
                actualizarEstado("Nuevo usuario registrado");

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(InterfazGraficaPestanas.this,
                        "Ingrese valores numéricos válidos en peso y altura.",
                        "Error de Formato",
                        JOptionPane.ERROR_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(InterfazGraficaPestanas.this,
                        "Error: " + e.getMessage(),
                        "Error de Registro",
                        JOptionPane.ERROR_MESSAGE);
            }
        }

        private void limpiarFormulario() {
            txtNombre.setText("");
            txtEmail.setText("");
            txtContrasena.setText("");
            txtPeso.setText("");
            txtAltura.setText("");
            txtTarjeta.setText("");
            txtCodigo.setText("");
            cmbGenero.setSelectedIndex(0);
            cmbCondicion.setSelectedIndex(0);
            cmbMembresia.setSelectedIndex(0);
            listaDias.clearSelection();
        }

        private boolean soloNumeros(String texto) {
            for (char c : texto.toCharArray()) {
                if (!Character.isDigit(c)) {
                    return false;
                }
            }
            return true;
        }
    }

    // ============ PESTAÑA: DATOS FÍSICOS ============
    private class PestanaDatosFisicos extends JPanel {
        private JTextField txtPeso, txtAltura;
        private JComboBox<String> cmbGenero, cmbCondicion;

        public PestanaDatosFisicos() {
            setBackground(COLOR_FONDO);
            setLayout(new BorderLayout());
            setBorder(new EmptyBorder(20, 20, 20, 20));

            JLabel titulo = new JLabel("Editar Datos Físicos");
            titulo.setFont(new Font("Arial", Font.BOLD, 20));
            titulo.setForeground(COLOR_PRIMARIO);
            add(titulo, BorderLayout.NORTH);

            JPanel panelFormulario = new JPanel();
            panelFormulario.setBackground(COLOR_FONDO);
            panelFormulario.setLayout(new BoxLayout(panelFormulario, BoxLayout.Y_AXIS));
            panelFormulario.setBorder(new EmptyBorder(10, 0, 10, 0));

            agregarCampoTexto(panelFormulario, "Peso (kg):", null);
            txtPeso = (JTextField) obtenerUltimoTextField(panelFormulario);

            panelFormulario.add(Box.createVerticalStrut(10));

            agregarCampoTexto(panelFormulario, "Altura (cm):", null);
            txtAltura = (JTextField) obtenerUltimoTextField(panelFormulario);

            panelFormulario.add(Box.createVerticalStrut(10));

            agregarComboBox(panelFormulario, "Género:", new String[]{"MASCULINO", "FEMENINO", "OTRO"});
            cmbGenero = (JComboBox<String>) obtenerUltimoComboBox(panelFormulario);

            panelFormulario.add(Box.createVerticalStrut(10));

            agregarComboBox(panelFormulario, "Condición Especial:",
                new String[]{"NINGUNA", "ESPALDA", "RESPIRATORIA", "RODILLA", "HOMBRO", "CODO", "CADERA"});
            cmbCondicion = (JComboBox<String>) obtenerUltimoComboBox(panelFormulario);

            panelFormulario.add(Box.createVerticalStrut(20));

            JButton btnGuardar = new JButton("Guardar Cambios");
            btnGuardar.setBackground(COLOR_EXITO);
            btnGuardar.setForeground(Color.WHITE);
            btnGuardar.setFont(new Font("Arial", Font.BOLD, 12));
            btnGuardar.setAlignmentX(Component.CENTER_ALIGNMENT);
            btnGuardar.addActionListener(e -> guardarDatos());
            panelFormulario.add(btnGuardar);

            JPanel panelCentral = new JPanel();
            panelCentral.setBackground(COLOR_FONDO);
            panelCentral.add(panelFormulario);

            JScrollPane scrollPane = new JScrollPane(panelCentral);
            scrollPane.setBackground(COLOR_FONDO);
            add(scrollPane, BorderLayout.CENTER);

            cargarDatos();
        }

        private void cargarDatos() {
            try {
                if (gestorUsuarios.haySesionActiva()) {
                    Usuario usuario = gestorUsuarios.getUsuarioActivo();
                    DatosFisicos datos = usuario.getDatosFisicos();
                    txtPeso.setText(String.valueOf(datos.getPeso()));
                    txtAltura.setText(String.valueOf(datos.getAltura()));
                    cmbGenero.setSelectedItem(datos.getGenero());
                    cmbCondicion.setSelectedItem(datos.getCondicionEspecial());
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Inicie sesión primero.", "Información", JOptionPane.INFORMATION_MESSAGE);
            }
        }

        private void guardarDatos() {
            try {
                if (!gestorUsuarios.haySesionActiva()) {
                    JOptionPane.showMessageDialog(this, "Inicie sesión primero.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                double peso = Double.parseDouble(txtPeso.getText().trim());
                double altura = Double.parseDouble(txtAltura.getText().trim());
                String genero = (String) cmbGenero.getSelectedItem();
                String condicion = (String) cmbCondicion.getSelectedItem();

                Usuario usuario = gestorUsuarios.getUsuarioActivo();
                DatosFisicos nuevosDatos = new DatosFisicos(peso, altura, genero, condicion);
                usuario.setDatosFisicos(nuevosDatos);

                JOptionPane.showMessageDialog(this, "Datos físicos actualizados.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                actualizarEstado("Datos físicos actualizados");
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Ingrese valores numéricos válidos.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // ============ PESTAÑA: OBJETIVOS ============
    private class PestanaObjetivos extends JPanel {
        private JComboBox<ObjetivoUsuario> cmbObjetivo;

        public PestanaObjetivos() {
            setBackground(COLOR_FONDO);
            setLayout(new BorderLayout());
            setBorder(new EmptyBorder(40, 40, 40, 40));

            JLabel titulo = new JLabel("Seleccionar Objetivo");
            titulo.setFont(new Font("Arial", Font.BOLD, 20));
            titulo.setForeground(COLOR_PRIMARIO);
            add(titulo, BorderLayout.NORTH);

            JPanel panelFormulario = new JPanel();
            panelFormulario.setBackground(COLOR_FONDO);
            panelFormulario.setLayout(new BoxLayout(panelFormulario, BoxLayout.Y_AXIS));
            panelFormulario.setMaximumSize(new Dimension(400, 200));
            panelFormulario.setBorder(new EmptyBorder(20, 0, 20, 0));

            JPanel panelObjetivo = new JPanel(new BorderLayout());
            panelObjetivo.setBackground(COLOR_FONDO);
            panelObjetivo.setMaximumSize(new Dimension(400, 40));
            JLabel lblObjetivo = new JLabel("Objetivo:");
            lblObjetivo.setPreferredSize(new Dimension(120, 30));
            cmbObjetivo = new JComboBox<>(ObjetivoUsuario.values());
            panelObjetivo.add(lblObjetivo, BorderLayout.WEST);
            panelObjetivo.add(cmbObjetivo, BorderLayout.CENTER);
            panelFormulario.add(panelObjetivo);

            panelFormulario.add(Box.createVerticalStrut(25));

            JButton btnGuardar = new JButton("Guardar Objetivo");
            btnGuardar.setBackground(COLOR_EXITO);
            btnGuardar.setForeground(Color.WHITE);
            btnGuardar.setFont(new Font("Arial", Font.BOLD, 12));
            btnGuardar.setAlignmentX(Component.CENTER_ALIGNMENT);
            btnGuardar.addActionListener(e -> guardarObjetivo());
            panelFormulario.add(btnGuardar);

            JPanel panelCentral = new JPanel();
            panelCentral.setBackground(COLOR_FONDO);
            panelCentral.add(panelFormulario);

            add(panelCentral, BorderLayout.CENTER);

            cargarObjetivo();
        }

        private void cargarObjetivo() {
            try {
                if (gestorUsuarios.haySesionActiva()) {
                    Usuario usuario = gestorUsuarios.getUsuarioActivo();
                    cmbObjetivo.setSelectedItem(usuario.getObjetivoActual());
                }
            } catch (Exception e) {
                // Silent
            }
        }

        private void guardarObjetivo() {
            try {
                if (!gestorUsuarios.haySesionActiva()) {
                    JOptionPane.showMessageDialog(this, "Inicie sesión primero.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Usuario usuario = gestorUsuarios.getUsuarioActivo();
                ObjetivoUsuario nuevoObjetivo = (ObjetivoUsuario) cmbObjetivo.getSelectedItem();
                usuario.setObjetivoActual(nuevoObjetivo);

                JOptionPane.showMessageDialog(this, "Objetivo actualizado.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                actualizarEstado("Objetivo actualizado");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // ============ PESTAÑA: NIVEL DE RUTINA ============
    private class PestanaNivelRutina extends JPanel {
        private JComboBox<String> cmbNivel;

        public PestanaNivelRutina() {
            setBackground(COLOR_FONDO);
            setLayout(new BorderLayout());
            setBorder(new EmptyBorder(40, 40, 40, 40));

            JLabel titulo = new JLabel("Seleccionar Nivel de Rutina");
            titulo.setFont(new Font("Arial", Font.BOLD, 20));
            titulo.setForeground(COLOR_PRIMARIO);
            add(titulo, BorderLayout.NORTH);

            JPanel panelFormulario = new JPanel();
            panelFormulario.setBackground(COLOR_FONDO);
            panelFormulario.setLayout(new BoxLayout(panelFormulario, BoxLayout.Y_AXIS));
            panelFormulario.setMaximumSize(new Dimension(400, 250));
            panelFormulario.setBorder(new EmptyBorder(20, 0, 20, 0));

            JPanel panelNivel = new JPanel(new BorderLayout());
            panelNivel.setBackground(COLOR_FONDO);
            panelNivel.setMaximumSize(new Dimension(400, 40));
            JLabel lblNivel = new JLabel("Nivel:");
            lblNivel.setPreferredSize(new Dimension(120, 30));
            cmbNivel = new JComboBox<>(new String[]{"FACIL", "MEDIO", "DIFICIL"});
            panelNivel.add(lblNivel, BorderLayout.WEST);
            panelNivel.add(cmbNivel, BorderLayout.CENTER);
            panelFormulario.add(panelNivel);

            panelFormulario.add(Box.createVerticalStrut(15));

            JTextArea areaInfo = new JTextArea(
                    "Seleccione el nivel de dificultad para tu rutina:\n\n" +
                    "FÁCIL: Ideal para principiantes. Ejercicios básicos con poca intensidad.\n\n" +
                    "MEDIO: Para usuarios con experiencia. Ejercicios intermedios.\n\n" +
                    "DIFÍCIL: Para usuarios avanzados. Ejercicios intensos y complejos."
            );
            areaInfo.setEditable(false);
            areaInfo.setLineWrap(true);
            areaInfo.setWrapStyleWord(true);
            areaInfo.setBackground(new Color(240, 240, 240));
            panelFormulario.add(new JScrollPane(areaInfo));

            panelFormulario.add(Box.createVerticalStrut(20));

            JButton btnAplicar = new JButton("Aplicar Nivel");
            btnAplicar.setBackground(COLOR_EXITO);
            btnAplicar.setForeground(Color.WHITE);
            btnAplicar.setFont(new Font("Arial", Font.BOLD, 12));
            btnAplicar.setAlignmentX(Component.CENTER_ALIGNMENT);
            btnAplicar.addActionListener(e -> aplicarNivel());
            panelFormulario.add(btnAplicar);

            JPanel panelCentral = new JPanel();
            panelCentral.setBackground(COLOR_FONDO);
            panelCentral.add(panelFormulario);

            JScrollPane scrollPane = new JScrollPane(panelCentral);
            scrollPane.setBackground(COLOR_FONDO);
            add(scrollPane, BorderLayout.CENTER);
        }

        private void aplicarNivel() {
            try {
                if (!gestorUsuarios.haySesionActiva()) {
                    JOptionPane.showMessageDialog(this, "Inicie sesión primero.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String nivel = (String) cmbNivel.getSelectedItem();
                Usuario usuario = gestorUsuarios.getUsuarioActivo();

                gestorRutinas.generarRutinaGenerica(usuario, nivel);

                JOptionPane.showMessageDialog(this, "Rutina generada en nivel: " + nivel, "Éxito", JOptionPane.INFORMATION_MESSAGE);
                actualizarEstado("Rutina generada - Nivel: " + nivel);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // ============ PESTAÑA: RUTINAS ============
    private class PestanaRutinas extends JPanel {
        public PestanaRutinas() {
            setBackground(COLOR_FONDO);
            setLayout(new BorderLayout());
            setBorder(new EmptyBorder(20, 20, 20, 20));

            JLabel titulo = new JLabel("Gestión de Rutinas");
            titulo.setFont(new Font("Arial", Font.BOLD, 20));
            titulo.setForeground(COLOR_PRIMARIO);
            add(titulo, BorderLayout.NORTH);

            JPanel panelOpciones = new JPanel();
            panelOpciones.setBackground(COLOR_FONDO);
            panelOpciones.setLayout(new BoxLayout(panelOpciones, BoxLayout.Y_AXIS));
            panelOpciones.setBorder(new EmptyBorder(20, 0, 20, 0));

            JButton btnVerRutina = new JButton("Ver Rutina del Día");
            btnVerRutina.setAlignmentX(Component.CENTER_ALIGNMENT);
            btnVerRutina.setBackground(COLOR_PRIMARIO);
            btnVerRutina.setForeground(Color.WHITE);
            btnVerRutina.setPreferredSize(new Dimension(250, 40));
            btnVerRutina.addActionListener(e -> verRutinaDia());
            panelOpciones.add(btnVerRutina);

            panelOpciones.add(Box.createVerticalStrut(15));

            JButton btnGenerarRutina = new JButton("Generar Rutina Genérica");
            btnGenerarRutina.setAlignmentX(Component.CENTER_ALIGNMENT);
            btnGenerarRutina.setBackground(COLOR_PRIMARIO);
            btnGenerarRutina.setForeground(Color.WHITE);
            btnGenerarRutina.setPreferredSize(new Dimension(250, 40));
            btnGenerarRutina.addActionListener(e -> generarRutina());
            panelOpciones.add(btnGenerarRutina);

            panelOpciones.add(Box.createVerticalStrut(15));

            JButton btnCrearManual = new JButton("Crear Rutina Manual");
            btnCrearManual.setAlignmentX(Component.CENTER_ALIGNMENT);
            btnCrearManual.setBackground(COLOR_PRIMARIO);
            btnCrearManual.setForeground(Color.WHITE);
            btnCrearManual.setPreferredSize(new Dimension(250, 40));
            btnCrearManual.addActionListener(e -> crearRutinaManual());
            panelOpciones.add(btnCrearManual);

            panelOpciones.add(Box.createVerticalGlue());

            JPanel panelCentral = new JPanel();
            panelCentral.setBackground(COLOR_FONDO);
            panelCentral.add(panelOpciones);

            add(panelCentral, BorderLayout.CENTER);
        }

        private void verRutinaDia() {
            try {
                if (!gestorUsuarios.haySesionActiva()) {
                    JOptionPane.showMessageDialog(this, "Inicie sesión primero.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Usuario usuario = gestorUsuarios.getUsuarioActivo();
                if (usuario.getRutinaActual() == null) {
                    JOptionPane.showMessageDialog(this, "No tiene rutina generada.", "Información", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    String mensaje = gestorRutinas.verRutinaDelDia(usuario);
                    JOptionPane.showMessageDialog(this, mensaje, "Rutina del Día", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        private void generarRutina() {
            try {
                if (!gestorUsuarios.haySesionActiva()) {
                    JOptionPane.showMessageDialog(this, "Inicie sesión primero.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Usuario usuario = gestorUsuarios.getUsuarioActivo();
                String[] niveles = {"FACIL", "MEDIO", "DIFICIL"};
                String nivel = (String) JOptionPane.showInputDialog(this,
                        "Seleccione el nivel de dificultad:",
                        "Generar Rutina",
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        niveles,
                        niveles[0]);

                if (nivel != null) {
                    gestorRutinas.generarRutinaGenerica(usuario, nivel);
                    JOptionPane.showMessageDialog(this, "Rutina generada en nivel: " + nivel, "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    actualizarEstado("Rutina generada");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        private void crearRutinaManual() {
            try {
                if (!gestorUsuarios.haySesionActiva()) {
                    JOptionPane.showMessageDialog(this, "Inicie sesión primero.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Usuario usuario = gestorUsuarios.getUsuarioActivo();
                if (!usuario.tieneRutinaActiva()) {
                    JOptionPane.showMessageDialog(this, "Primero debe generar una rutina base.", "Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // Panel para ingresar datos del ejercicio
                JPanel panelEj = new JPanel(new GridLayout(0,2,5,5));
                JTextField txtNombre = new JTextField();
                JComboBox<String> cmbTipo = new JComboBox<>(new String[]{"MAQUINA","FUERZA","CARDIO","MOVILIDAD"});
                JTextField txtSeries = new JTextField();
                JTextField txtReps = new JTextField();
                JComboBox<String> cmbNivel = new JComboBox<>(new String[]{"FACIL","MEDIO","DIFICIL"});
                JComboBox<String> cmbEspecializacion = new JComboBox<>(new String[]{"PECHO","ESPALDA","PIERNA","HOMBRO","BRAZO","ABDOMEN","CARDIO","GENERAL"});
                JComboBox<String> cmbPrioridad = new JComboBox<>(new String[]{"ALTA","MEDIA","BAJA"});
                JComboBox<String> cmbRestriccion = new JComboBox<>(new String[]{"NINGUNA","ESPALDA","RESPIRATORIA","RODILLA","HOMBRO","CODO","CADERA"});

                panelEj.add(new JLabel("Nombre:")); panelEj.add(txtNombre);
                panelEj.add(new JLabel("Tipo:")); panelEj.add(cmbTipo);
                panelEj.add(new JLabel("Series:")); panelEj.add(txtSeries);
                panelEj.add(new JLabel("Repeticiones:")); panelEj.add(txtReps);
                panelEj.add(new JLabel("Nivel:")); panelEj.add(cmbNivel);
                panelEj.add(new JLabel("Especialización:")); panelEj.add(cmbEspecializacion);
                panelEj.add(new JLabel("Prioridad:")); panelEj.add(cmbPrioridad);
                panelEj.add(new JLabel("Restricción:")); panelEj.add(cmbRestriccion);

                int result = JOptionPane.showConfirmDialog(this, panelEj, "Crear Ejercicio Manual", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
                if (result == JOptionPane.OK_OPTION) {
                    String nombre = txtNombre.getText().trim();
                    String tipo = (String) cmbTipo.getSelectedItem();
                    int series = Integer.parseInt(txtSeries.getText().trim());
                    int reps = Integer.parseInt(txtReps.getText().trim());
                    String nivel = (String) cmbNivel.getSelectedItem();
                    String especializacion = (String) cmbEspecializacion.getSelectedItem();
                    String prioridad = (String) cmbPrioridad.getSelectedItem();
                    String restriccion = (String) cmbRestriccion.getSelectedItem();

                    if (nombre.isEmpty()) {
                        throw new IllegalArgumentException("El nombre del ejercicio es obligatorio.");
                    }

                    Ejercicio ejercicio = new Ejercicio(nombre, tipo, series, reps, nivel, especializacion, prioridad, restriccion);
                    gestorRutinas.agregarEjercicioManual(usuario, ejercicio);

                    JOptionPane.showMessageDialog(this, "Ejercicio agregado: " + nombre, "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    actualizarEstado("Ejercicio agregado a rutina");
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Series y repeticiones deben ser números.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // ============ PESTAÑA: COACH ============
    private class PestanaCoach extends JPanel {
        public PestanaCoach() {
            setBackground(COLOR_FONDO);
            setLayout(new BorderLayout());
            setBorder(new EmptyBorder(20, 20, 20, 20));

            JLabel titulo = new JLabel("⭐ COACH - PREMIUM EXCLUSIVO ⭐");
            titulo.setFont(new Font("Arial", Font.BOLD, 20));
            titulo.setForeground(COLOR_PRIMARIO);
            add(titulo, BorderLayout.NORTH);

            JPanel panelOpciones = new JPanel();
            panelOpciones.setBackground(COLOR_FONDO);
            panelOpciones.setLayout(new BoxLayout(panelOpciones, BoxLayout.Y_AXIS));
            panelOpciones.setBorder(new EmptyBorder(20, 0, 20, 0));

            JTextArea areaInfo = new JTextArea(
                    "Esta sección es exclusiva para usuarios PREMIUM.\n\n" +
                    "Acceso a rutinas especializadas diseñadas por nuestros coaches profesionales.\n\n" +
                    "Características:\n" +
                    "• Rutinas personalizadas\n" +
                    "• Revisión y feedback de expertos\n" +
                    "• Ajustes según tu progreso"
            );
            areaInfo.setEditable(false);
            areaInfo.setLineWrap(true);
            areaInfo.setWrapStyleWord(true);
            areaInfo.setBackground(new Color(240, 240, 240));
            panelOpciones.add(new JScrollPane(areaInfo));

            panelOpciones.add(Box.createVerticalStrut(20));

            JButton btnGenerarCoach = new JButton("Generar Rutina con Coach");
            btnGenerarCoach.setAlignmentX(Component.CENTER_ALIGNMENT);
            btnGenerarCoach.setBackground(COLOR_PRIMARIO);
            btnGenerarCoach.setForeground(Color.WHITE);
            btnGenerarCoach.setPreferredSize(new Dimension(250, 40));
            btnGenerarCoach.addActionListener(e -> generarConCoach());
            panelOpciones.add(btnGenerarCoach);

            panelOpciones.add(Box.createVerticalStrut(15));

            JButton btnRevisarCoach = new JButton("Revisar Rutina con Coach");
            btnRevisarCoach.setAlignmentX(Component.CENTER_ALIGNMENT);
            btnRevisarCoach.setBackground(COLOR_PRIMARIO);
            btnRevisarCoach.setForeground(Color.WHITE);
            btnRevisarCoach.setPreferredSize(new Dimension(250, 40));
            btnRevisarCoach.addActionListener(e -> revisarConCoach());
            panelOpciones.add(btnRevisarCoach);

            panelOpciones.add(Box.createVerticalGlue());

            JPanel panelCentral = new JPanel();
            panelCentral.setBackground(COLOR_FONDO);
            panelCentral.add(panelOpciones);

            add(panelCentral, BorderLayout.CENTER);
        }

        private void generarConCoach() {
            try {
                if (!gestorUsuarios.haySesionActiva()) {
                    JOptionPane.showMessageDialog(this, "Inicie sesión primero.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Usuario usuario = gestorUsuarios.getUsuarioActivo();
                if (!usuario.getMembresia().esPremium()) {
                    JOptionPane.showMessageDialog(this, "Solo usuarios PREMIUM pueden acceder a esta función.", "Acceso Denegado", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String[] niveles = {"FACIL", "MEDIO", "DIFICIL"};
                String nivel = (String) JOptionPane.showInputDialog(this,
                        "Seleccione el nivel:",
                        "Generar con Coach",
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        niveles,
                        niveles[0]);

                if (nivel != null) {
                    gestorRutinas.generarRutinaConCoach(usuario, nivel);
                    JOptionPane.showMessageDialog(this, "Rutina con Coach generada.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    actualizarEstado("Rutina con Coach generada");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        private void revisarConCoach() {
            try {
                if (!gestorUsuarios.haySesionActiva()) {
                    JOptionPane.showMessageDialog(this, "Inicie sesión primero.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Usuario usuario = gestorUsuarios.getUsuarioActivo();
                if (!usuario.getMembresia().esPremium()) {
                    JOptionPane.showMessageDialog(this, "Solo usuarios PREMIUM pueden acceder a esta función.", "Acceso Denegado", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                gestorRutinas.revisarRutinaConCoach(usuario);
                JOptionPane.showMessageDialog(this, "Rutina revisada por el Coach.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                actualizarEstado("Rutina revisada por Coach");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // ============ PESTAÑA: MEJORAR RUTINA ============
    private class PestanaMejorarRutina extends JPanel {
        private JTextField txtNombreEjercicio, txtSeries, txtRepeticiones;
        private JComboBox<String> cmbTipo, cmbNivel, cmbEspecializacion, cmbPrioridad, cmbRestriccion;

        public PestanaMejorarRutina() {
            setBackground(COLOR_FONDO);
            setLayout(new BorderLayout());
            setBorder(new EmptyBorder(20, 20, 20, 20));

            JLabel titulo = new JLabel("Mejorar Rutina - Agregar Ejercicios");
            titulo.setFont(new Font("Arial", Font.BOLD, 20));
            titulo.setForeground(COLOR_PRIMARIO);
            add(titulo, BorderLayout.NORTH);

            JPanel panelFormulario = new JPanel();
            panelFormulario.setBackground(COLOR_FONDO);
            panelFormulario.setLayout(new BoxLayout(panelFormulario, BoxLayout.Y_AXIS));
            panelFormulario.setBorder(new EmptyBorder(10, 0, 10, 0));

            agregarCampoTexto(panelFormulario, "Nombre Ejercicio:", null);
            txtNombreEjercicio = (JTextField) obtenerUltimoTextField(panelFormulario);

            panelFormulario.add(Box.createVerticalStrut(10));

            agregarComboBox(panelFormulario, "Tipo:", new String[]{"FUERZA", "CARDIO", "MAQUINA", "MOVILIDAD"});
            cmbTipo = (JComboBox<String>) obtenerUltimoComboBox(panelFormulario);

            panelFormulario.add(Box.createVerticalStrut(10));

            agregarCampoTexto(panelFormulario, "Series:", null);
            txtSeries = (JTextField) obtenerUltimoTextField(panelFormulario);

            panelFormulario.add(Box.createVerticalStrut(10));

            agregarCampoTexto(panelFormulario, "Repeticiones:", null);
            txtRepeticiones = (JTextField) obtenerUltimoTextField(panelFormulario);

            panelFormulario.add(Box.createVerticalStrut(10));

            agregarComboBox(panelFormulario, "Nivel:", new String[]{"FACIL", "MEDIO", "DIFICIL"});
            cmbNivel = (JComboBox<String>) obtenerUltimoComboBox(panelFormulario);

            panelFormulario.add(Box.createVerticalStrut(10));

            agregarComboBox(panelFormulario, "Especialización:",
                new String[]{"PECHO", "ESPALDA", "PIERNA", "HOMBRO", "BRAZO", "ABDOMEN", "CARDIO", "GENERAL"});
            cmbEspecializacion = (JComboBox<String>) obtenerUltimoComboBox(panelFormulario);

            panelFormulario.add(Box.createVerticalStrut(10));

            agregarComboBox(panelFormulario, "Prioridad:", new String[]{"ALTA", "MEDIA", "BAJA"});
            cmbPrioridad = (JComboBox<String>) obtenerUltimoComboBox(panelFormulario);

            panelFormulario.add(Box.createVerticalStrut(10));

            agregarComboBox(panelFormulario, "Restricción:",
                new String[]{"NINGUNA", "ESPALDA", "RESPIRATORIA", "RODILLA", "HOMBRO", "CODO", "CADERA"});
            cmbRestriccion = (JComboBox<String>) obtenerUltimoComboBox(panelFormulario);

            panelFormulario.add(Box.createVerticalStrut(20));

            JButton btnAgregar = new JButton("Agregar Ejercicio");
            btnAgregar.setBackground(COLOR_EXITO);
            btnAgregar.setForeground(Color.WHITE);
            btnAgregar.setFont(new Font("Arial", Font.BOLD, 12));
            btnAgregar.setAlignmentX(Component.CENTER_ALIGNMENT);
            btnAgregar.addActionListener(e -> agregarEjercicio());
            panelFormulario.add(btnAgregar);

            JScrollPane scrollPane = new JScrollPane(panelFormulario);
            scrollPane.setBackground(COLOR_FONDO);
            add(scrollPane, BorderLayout.CENTER);
        }

        private void agregarEjercicio() {
            try {
                if (!gestorUsuarios.haySesionActiva()) {
                    JOptionPane.showMessageDialog(this, "Inicie sesión primero.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Usuario usuario = gestorUsuarios.getUsuarioActivo();

                if (!usuario.tieneRutinaActiva()) {
                    JOptionPane.showMessageDialog(this, "Primero debe generar una rutina base.", "Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String nombre = txtNombreEjercicio.getText().trim();
                String tipo = (String) cmbTipo.getSelectedItem();
                int series = Integer.parseInt(txtSeries.getText().trim());
                int reps = Integer.parseInt(txtRepeticiones.getText().trim());
                String nivel = (String) cmbNivel.getSelectedItem();
                String especializacion = (String) cmbEspecializacion.getSelectedItem();
                String prioridad = (String) cmbPrioridad.getSelectedItem();
                String restriccion = (String) cmbRestriccion.getSelectedItem();

                if (nombre.isEmpty()) {
                    throw new IllegalArgumentException("El nombre del ejercicio es obligatorio.");
                }

                Ejercicio ejercicio = new Ejercicio(nombre, tipo, series, reps, nivel, especializacion, prioridad, restriccion);
                gestorRutinas.agregarEjercicioManual(usuario, ejercicio);

                JOptionPane.showMessageDialog(this, "Ejercicio agregado: " + nombre, "Éxito", JOptionPane.INFORMATION_MESSAGE);
                limpiarFormulario();
                actualizarEstado("Ejercicio agregado a rutina");
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Series y repeticiones deben ser números.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        private void limpiarFormulario() {
            txtNombreEjercicio.setText("");
            txtSeries.setText("");
            txtRepeticiones.setText("");
        }
    }

    // ============ PESTAÑA: ASISTENCIA ============
    private class PestanaAsistencia extends JPanel {
        private JComboBox<String> cmbDia;

        public PestanaAsistencia() {
            setBackground(COLOR_FONDO);
            setLayout(new BorderLayout());
            setBorder(new EmptyBorder(40, 40, 40, 40));

            JLabel titulo = new JLabel("Registrar Asistencia");
            titulo.setFont(new Font("Arial", Font.BOLD, 20));
            titulo.setForeground(COLOR_PRIMARIO);
            add(titulo, BorderLayout.NORTH);

            JPanel panelFormulario = new JPanel();
            panelFormulario.setBackground(COLOR_FONDO);
            panelFormulario.setLayout(new BoxLayout(panelFormulario, BoxLayout.Y_AXIS));
            panelFormulario.setMaximumSize(new Dimension(400, 200));
            panelFormulario.setBorder(new EmptyBorder(20, 0, 20, 0));

            JPanel panelDia = new JPanel(new BorderLayout());
            panelDia.setBackground(COLOR_FONDO);
            panelDia.setMaximumSize(new Dimension(400, 40));
            JLabel lblDia = new JLabel("Día:");
            lblDia.setPreferredSize(new Dimension(120, 30));
            cmbDia = new JComboBox<>(new String[]{"LUNES", "MARTES", "MIERCOLES", "JUEVES", "VIERNES", "SABADO", "DOMINGO"});
            panelDia.add(lblDia, BorderLayout.WEST);
            panelDia.add(cmbDia, BorderLayout.CENTER);
            panelFormulario.add(panelDia);

            panelFormulario.add(Box.createVerticalStrut(25));

            JButton btnRegistrar = new JButton("Registrar Asistencia");
            btnRegistrar.setBackground(COLOR_EXITO);
            btnRegistrar.setForeground(Color.WHITE);
            btnRegistrar.setFont(new Font("Arial", Font.BOLD, 12));
            btnRegistrar.setAlignmentX(Component.CENTER_ALIGNMENT);
            btnRegistrar.addActionListener(e -> registrarAsistencia());
            panelFormulario.add(btnRegistrar);

            panelFormulario.add(Box.createVerticalStrut(15));

            JButton btnVerDias = new JButton("Ver Mis Días de Entrenamiento");
            btnVerDias.setBackground(COLOR_PRIMARIO);
            btnVerDias.setForeground(Color.WHITE);
            btnVerDias.setFont(new Font("Arial", Font.BOLD, 12));
            btnVerDias.setAlignmentX(Component.CENTER_ALIGNMENT);
            btnVerDias.addActionListener(e -> verDiasEntrenamiento());
            panelFormulario.add(btnVerDias);

            panelFormulario.add(Box.createVerticalStrut(15));

            JButton btnVerAsistenciaResumen = new JButton("Ver Resumen de Asistencia");
            btnVerAsistenciaResumen.setBackground(COLOR_PRIMARIO);
            btnVerAsistenciaResumen.setForeground(Color.WHITE);
            btnVerAsistenciaResumen.setFont(new Font("Arial", Font.BOLD, 12));
            btnVerAsistenciaResumen.setAlignmentX(Component.CENTER_ALIGNMENT);
            btnVerAsistenciaResumen.addActionListener(e -> {
                try {
                    if (!gestorUsuarios.haySesionActiva()) {
                        JOptionPane.showMessageDialog(this, "Inicie sesión primero.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    Usuario usuario = gestorUsuarios.getUsuarioActivo();
                    String resumen = gestorRutinas.verAsistencia(usuario);
                    JOptionPane.showMessageDialog(this, resumen, "Resumen de Asistencia", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            });
            panelFormulario.add(btnVerAsistenciaResumen);

            JPanel panelCentral = new JPanel();
            panelCentral.setBackground(COLOR_FONDO);
            panelCentral.add(panelFormulario);

            add(panelCentral, BorderLayout.CENTER);
        }

        private void registrarAsistencia() {
            try {
                if (!gestorUsuarios.haySesionActiva()) {
                    JOptionPane.showMessageDialog(this, "Inicie sesión primero.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Usuario usuario = gestorUsuarios.getUsuarioActivo();
                String dia = (String) cmbDia.getSelectedItem();

                gestorRutinas.registrarAsistencia(usuario, dia);

                JOptionPane.showMessageDialog(this, "Asistencia registrada para: " + dia, "Éxito", JOptionPane.INFORMATION_MESSAGE);
                actualizarEstado("Asistencia registrada: " + dia);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        private void verDiasEntrenamiento() {
            try {
                if (!gestorUsuarios.haySesionActiva()) {
                    JOptionPane.showMessageDialog(this, "Inicie sesión primero.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Usuario usuario = gestorUsuarios.getUsuarioActivo();
                String dias = usuario.getDiasDeEntrenamientoSeleccionados().toString();

                JOptionPane.showMessageDialog(this, "Días de entrenamiento:\n" + dias, "Información", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // ============ PESTAÑA: CUMPLIMIENTO ============
    private class PestanaCumplimiento extends JPanel {
        public PestanaCumplimiento() {
            setBackground(COLOR_FONDO);
            setLayout(new BorderLayout());
            setBorder(new EmptyBorder(40, 40, 40, 40));

            JLabel titulo = new JLabel("Registrar Cumplimiento");
            titulo.setFont(new Font("Arial", Font.BOLD, 20));
            titulo.setForeground(COLOR_PRIMARIO);
            add(titulo, BorderLayout.NORTH);

            JPanel panelFormulario = new JPanel();
            panelFormulario.setBackground(COLOR_FONDO);
            panelFormulario.setLayout(new BoxLayout(panelFormulario, BoxLayout.Y_AXIS));
            panelFormulario.setMaximumSize(new Dimension(400, 250));
            panelFormulario.setBorder(new EmptyBorder(20, 0, 20, 0));

            JLabel lblInfo = new JLabel("¿Completaste tu rutina hoy?");
            lblInfo.setFont(new Font("Arial", Font.PLAIN, 14));
            panelFormulario.add(lblInfo);

            panelFormulario.add(Box.createVerticalStrut(20));

            JButton btnCumplio = new JButton("✓ SÍ, CUMPLÍ MI RUTINA");
            btnCumplio.setBackground(COLOR_EXITO);
            btnCumplio.setForeground(Color.WHITE);
            btnCumplio.setFont(new Font("Arial", Font.BOLD, 12));
            btnCumplio.setAlignmentX(Component.CENTER_ALIGNMENT);
            btnCumplio.setPreferredSize(new Dimension(250, 50));
            btnCumplio.addActionListener(e -> registrarCumplimiento(true));
            panelFormulario.add(btnCumplio);

            panelFormulario.add(Box.createVerticalStrut(15));

            JButton btnNoCumplio = new JButton("✗ NO, NO CUMPLÍ");
            btnNoCumplio.setBackground(COLOR_ERROR);
            btnNoCumplio.setForeground(Color.WHITE);
            btnNoCumplio.setFont(new Font("Arial", Font.BOLD, 12));
            btnNoCumplio.setAlignmentX(Component.CENTER_ALIGNMENT);
            btnNoCumplio.setPreferredSize(new Dimension(250, 50));
            btnNoCumplio.addActionListener(e -> registrarCumplimiento(false));
            panelFormulario.add(btnNoCumplio);

            panelFormulario.add(Box.createVerticalStrut(15));

            JButton btnVerRegistro = new JButton("Ver Registro de Cumplimiento");
            btnVerRegistro.setBackground(COLOR_PRIMARIO);
            btnVerRegistro.setForeground(Color.WHITE);
            btnVerRegistro.setFont(new Font("Arial", Font.BOLD, 12));
            btnVerRegistro.setAlignmentX(Component.CENTER_ALIGNMENT);
            btnVerRegistro.setPreferredSize(new Dimension(250, 40));
            btnVerRegistro.addActionListener(e -> verRegistroCumplimiento());
            panelFormulario.add(btnVerRegistro);

            panelFormulario.add(Box.createVerticalGlue());

            JPanel panelCentral = new JPanel();
            panelCentral.setBackground(COLOR_FONDO);
            panelCentral.add(panelFormulario);

            add(panelCentral, BorderLayout.CENTER);
        }

        private void registrarCumplimiento(boolean cumplio) {
            try {
                if (!gestorUsuarios.haySesionActiva()) {
                    JOptionPane.showMessageDialog(this, "Inicie sesión primero.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Usuario usuario = gestorUsuarios.getUsuarioActivo();
                gestorRutinas.registrarCumplimiento(usuario, cumplio);

                String mensaje = cumplio ? "¡Excelente! Cumpliste tu rutina." : "Recuerda mantener la consistencia.";
                JOptionPane.showMessageDialog(this, mensaje, "Cumplimiento Registrado", JOptionPane.INFORMATION_MESSAGE);
                actualizarEstado("Cumplimiento registrado");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        private void verRegistroCumplimiento() {
            try {
                if (!gestorUsuarios.haySesionActiva()) {
                    JOptionPane.showMessageDialog(this, "Inicie sesión primero.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Usuario usuario = gestorUsuarios.getUsuarioActivo();
                String resumen = gestorRutinas.verAsistencia(usuario);
                JOptionPane.showMessageDialog(this, resumen, "Registro de Cumplimiento", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // ============ PESTAÑA: MEMBRESÍA ============
    private class PestanaMembresia extends JPanel {
        private JComboBox<String> cmbMembresia;
        private JTextField txtTarjeta, txtCodigo;
        private JLabel labelTarjeta, labelCodigo;

        public PestanaMembresia() {
            setBackground(COLOR_FONDO);
            setLayout(new BorderLayout());
            setBorder(new EmptyBorder(40, 40, 40, 40));

            JLabel titulo = new JLabel("Gestionar Membresía");
            titulo.setFont(new Font("Arial", Font.BOLD, 20));
            titulo.setForeground(COLOR_PRIMARIO);
            add(titulo, BorderLayout.NORTH);

            JPanel panelFormulario = new JPanel();
            panelFormulario.setBackground(COLOR_FONDO);
            panelFormulario.setLayout(new BoxLayout(panelFormulario, BoxLayout.Y_AXIS));
            panelFormulario.setMaximumSize(new Dimension(400, 300));
            panelFormulario.setBorder(new EmptyBorder(20, 0, 20, 0));

            JPanel panelMembresia = new JPanel(new BorderLayout());
            panelMembresia.setBackground(COLOR_FONDO);
            panelMembresia.setMaximumSize(new Dimension(400, 40));
            JLabel lblMembresia = new JLabel("Membresía:");
            lblMembresia.setPreferredSize(new Dimension(120, 30));
            cmbMembresia = new JComboBox<>(new String[]{"GRATIS", "PREMIUM"});
            cmbMembresia.addActionListener(e -> actualizarCamposPago());
            panelMembresia.add(lblMembresia, BorderLayout.WEST);
            panelMembresia.add(cmbMembresia, BorderLayout.CENTER);
            panelFormulario.add(panelMembresia);

            panelFormulario.add(Box.createVerticalStrut(10));

            JPanel panelTarjeta = new JPanel(new BorderLayout());
            panelTarjeta.setBackground(COLOR_FONDO);
            panelTarjeta.setMaximumSize(new Dimension(400, 40));
            labelTarjeta = new JLabel("Tarjeta:");
            labelTarjeta.setPreferredSize(new Dimension(120, 30));
            txtTarjeta = new JTextField();
            panelTarjeta.add(labelTarjeta, BorderLayout.WEST);
            panelTarjeta.add(txtTarjeta, BorderLayout.CENTER);
            panelTarjeta.setVisible(false);
            panelFormulario.add(panelTarjeta);

            panelFormulario.add(Box.createVerticalStrut(10));

            JPanel panelCodigo = new JPanel(new BorderLayout());
            panelCodigo.setBackground(COLOR_FONDO);
            panelCodigo.setMaximumSize(new Dimension(400, 40));
            labelCodigo = new JLabel("Código:");
            labelCodigo.setPreferredSize(new Dimension(120, 30));
            txtCodigo = new JTextField();
            panelCodigo.add(labelCodigo, BorderLayout.WEST);
            panelCodigo.add(txtCodigo, BorderLayout.CENTER);
            panelCodigo.setVisible(false);
            panelFormulario.add(panelCodigo);

            panelFormulario.add(Box.createVerticalStrut(25));

            JButton btnActualizar = new JButton("Actualizar Membresía");
            btnActualizar.setBackground(COLOR_EXITO);
            btnActualizar.setForeground(Color.WHITE);
            btnActualizar.setFont(new Font("Arial", Font.BOLD, 12));
            btnActualizar.setAlignmentX(Component.CENTER_ALIGNMENT);
            btnActualizar.addActionListener(e -> cambiarMembresia());
            panelFormulario.add(btnActualizar);

            JPanel panelCentral = new JPanel();
            panelCentral.setBackground(COLOR_FONDO);
            panelCentral.add(panelFormulario);

            add(panelCentral, BorderLayout.CENTER);

            cargarMembresia();
        }

        private void actualizarCamposPago() {
            boolean isPremium = cmbMembresia.getSelectedItem().equals("PREMIUM");
            labelTarjeta.getParent().setVisible(isPremium);
            labelCodigo.getParent().setVisible(isPremium);
        }

        private void cargarMembresia() {
            try {
                if (gestorUsuarios.haySesionActiva()) {
                    Usuario usuario = gestorUsuarios.getUsuarioActivo();
                    cmbMembresia.setSelectedItem(usuario.getMembresia().getTipoDeMembresia());
                    actualizarCamposPago();
                }
            } catch (Exception e) {
                // Silent
            }
        }

        private void cambiarMembresia() {
            try {
                if (!gestorUsuarios.haySesionActiva()) {
                    JOptionPane.showMessageDialog(this, "Inicie sesión primero.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String tipo = (String) cmbMembresia.getSelectedItem();
                Usuario usuario = gestorUsuarios.getUsuarioActivo();

                Membresia nuevaMembresia;
                if (tipo.equals("PREMIUM")) {
                    String tarjeta = txtTarjeta.getText().trim();
                    String codigo = txtCodigo.getText().trim();

                    if (tarjeta.isEmpty() || codigo.isEmpty()) {
                        throw new IllegalArgumentException("Tarjeta y código son obligatorios.");
                    }

                    if (!soloNumeros(tarjeta) || !soloNumeros(codigo)) {
                        throw new IllegalArgumentException("Tarjeta y código deben ser números.");
                    }

                    nuevaMembresia = gestorMembresias.seleccionarMembresia("PREMIUM", tarjeta, codigo);
                } else {
                    nuevaMembresia = gestorMembresias.crearMembresiaBasica();
                }

                usuario.setMembresia(nuevaMembresia);

                JOptionPane.showMessageDialog(this, "Membresía actualizada a " + tipo, "Éxito", JOptionPane.INFORMATION_MESSAGE);
                actualizarEstado("Membresía actualizada");
                cargarMembresia();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        private boolean soloNumeros(String texto) {
            for (char c : texto.toCharArray()) {
                if (!Character.isDigit(c)) {
                    return false;
                }
            }
            return true;
        }
    }

    // ============ MÉTODOS AUXILIARES ============

    private void agregarCampoTexto(JPanel panel, String etiqueta, JTextField campo) {
        JPanel panelCampo = new JPanel(new BorderLayout());
        panelCampo.setBackground(COLOR_FONDO);
        JLabel lbl = new JLabel(etiqueta);
        lbl.setPreferredSize(new Dimension(120, 30));
        JTextField txt = new JTextField();
        panelCampo.add(lbl, BorderLayout.WEST);
        panelCampo.add(txt, BorderLayout.CENTER);
        panel.add(panelCampo);
    }

    private void agregarComboBox(JPanel panel, String etiqueta, String[] opciones) {
        JPanel panelCmb = new JPanel(new BorderLayout());
        panelCmb.setBackground(COLOR_FONDO);
        JLabel lbl = new JLabel(etiqueta);
        lbl.setPreferredSize(new Dimension(120, 30));
        JComboBox<String> cmb = new JComboBox<>(opciones);
        panelCmb.add(lbl, BorderLayout.WEST);
        panelCmb.add(cmb, BorderLayout.CENTER);
        panel.add(panelCmb);
    }

    private Component obtenerUltimoTextField(JPanel panel) {
        for (int i = panel.getComponentCount() - 1; i >= 0; i--) {
            Component comp = panel.getComponent(i);
            if (comp instanceof JPanel) {
                JPanel p = (JPanel) comp;
                for (int j = p.getComponentCount() - 1; j >= 0; j--) {
                    if (p.getComponent(j) instanceof JTextField) {
                        return p.getComponent(j);
                    }
                }
            }
        }
        return null;
    }

    private Component obtenerUltimoComboBox(JPanel panel) {
        for (int i = panel.getComponentCount() - 1; i >= 0; i--) {
            Component comp = panel.getComponent(i);
            if (comp instanceof JPanel) {
                JPanel p = (JPanel) comp;
                for (int j = p.getComponentCount() - 1; j >= 0; j--) {
                    if (p.getComponent(j) instanceof JComboBox) {
                        return p.getComponent(j);
                    }
                }
            }
        }
        return null;
    }

    private String[] obtenerObjetivosString() {
        ObjetivoUsuario[] objetivos = ObjetivoUsuario.values();
        String[] result = new String[objetivos.length];
        for (int i = 0; i < objetivos.length; i++) {
            result[i] = objetivos[i].toString();
        }
        return result;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new InterfazGraficaPestanas();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,
                        "Error: " + e.getMessage(),
                        "Error Fatal",
                        JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            }
        });
    }
}
