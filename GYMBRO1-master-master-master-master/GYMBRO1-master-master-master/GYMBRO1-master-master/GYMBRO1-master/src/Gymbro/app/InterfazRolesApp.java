package Gymbro.app;

import Gymbro.modelo.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.DateTimeException;
import java.time.LocalDate;

public class InterfazRolesApp extends JFrame {
    private final AppState appState;

    public InterfazRolesApp() {
        appState = new AppState();
        setTitle("GYMBRO");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(560, 360);
        setLocationRelativeTo(null);
        setResizable(false);
        setContentPane(crearPanelPrincipal());
        setVisible(true);
    }

    private JPanel crearPanelPrincipal() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel titulo = new JLabel("¿Eres usuario o coach?", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        panel.add(titulo, BorderLayout.NORTH);

        JPanel botones = new JPanel(new GridLayout(0, 1, 10, 10));
        JButton btnUsuario = new JButton("Usuario");
        JButton btnCoach = new JButton("Coach");
        JButton btnDemo = new JButton("Ver cuentas de prueba");

        btnUsuario.addActionListener(e -> new LoginUsuarioDialog(this, appState).setVisible(true));
        btnCoach.addActionListener(e -> new LoginCoachDialog(this, appState).setVisible(true));
        btnDemo.addActionListener(e -> mostrarDemo());

        botones.add(btnUsuario);
        botones.add(btnCoach);
        botones.add(btnDemo);
        panel.add(botones, BorderLayout.CENTER);

        JLabel pie = new JLabel("Cuentas con validación real de correo gmail.com o hotmail.com", SwingConstants.CENTER);
        panel.add(pie, BorderLayout.SOUTH);
        return panel;
    }

    private void mostrarDemo() {
        JTextArea area = new JTextArea(appState.resumenCuentasDemo());
        area.setEditable(false);
        area.setRows(12);
        area.setColumns(32);
        JOptionPane.showMessageDialog(this, new JScrollPane(area), "Cuentas de prueba", JOptionPane.INFORMATION_MESSAGE);
    }

    private void volverAlInicio() {
        setVisible(true);
        toFront();
    }

    private void abrirDashboardUsuario(Usuario usuario) {
        setVisible(false);
        new DashboardUsuarioFrame(this, appState, usuario).setVisible(true);
    }

    private void abrirDashboardCoach(Coach coach) {
        setVisible(false);
        new DashboardCoachFrame(this, appState, coach).setVisible(true);
    }

    private static boolean soloNumeros(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            return false;
        }
        for (char c : texto.trim().toCharArray()) {
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }

    private class LoginUsuarioDialog extends JDialog {
        private final JTextField txtEmail = new JTextField();
        private final JPasswordField txtContrasena = new JPasswordField();

        LoginUsuarioDialog(JFrame owner, AppState state) {
            super(owner, "Inicio de sesión de usuario", true);
            setSize(420, 250);
            setLocationRelativeTo(owner);
            setLayout(new BorderLayout(10, 10));

            JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
            form.setBorder(new EmptyBorder(15, 15, 15, 15));
            form.add(new JLabel("Correo:"));
            form.add(txtEmail);
            form.add(new JLabel("Contraseña:"));
            form.add(txtContrasena);
            add(form, BorderLayout.CENTER);

            JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            JButton btnLogin = new JButton("Entrar");
            JButton btnRegistro = new JButton("Registrarse");
            JButton btnVolver = new JButton("Volver");
            btnLogin.addActionListener(e -> iniciarSesion());
            btnRegistro.addActionListener(e -> new RegistroUsuarioDialog(owner, state).setVisible(true));
            btnVolver.addActionListener(e -> dispose());
            botones.add(btnRegistro);
            botones.add(btnVolver);
            botones.add(btnLogin);
            add(botones, BorderLayout.SOUTH);
        }

        private void iniciarSesion() {
            try {
                appState.getGestorUsuarios().iniciarSesion(txtEmail.getText(), new String(txtContrasena.getPassword()));
                Usuario usuario = appState.getGestorUsuarios().getUsuarioActivo();
                dispose();
                abrirDashboardUsuario(usuario);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private class RegistroUsuarioDialog extends JDialog {
        private final JTextField txtNombre = new JTextField();
        private final JTextField txtEmail = new JTextField();
        private final JPasswordField txtContrasena = new JPasswordField();
        private final JTextField txtPeso = new JTextField();
        private final JTextField txtAltura = new JTextField();
        private final JComboBox<String> cmbGenero = new JComboBox<>(new String[]{"MASCULINO", "FEMENINO", "OTRO"});
        private final JComboBox<String> cmbCondicion = new JComboBox<>(new String[]{"NINGUNA", "ESPALDA", "RESPIRATORIA", "RODILLA", "HOMBRO", "CODO", "CADERA"});
        private final JComboBox<ObjetivoUsuario> cmbObjetivo = new JComboBox<>(ObjetivoUsuario.values());
        private final JComboBox<String> cmbMembresia = new JComboBox<>(new String[]{"GRATIS", "PREMIUM"});
        private final JTextField txtTarjeta = new JTextField();
        private final JTextField txtCodigo = new JTextField();
        private final JList<String> listaDias;
        private final JPanel panelPago = new JPanel(new GridLayout(0, 2, 8, 8));

        RegistroUsuarioDialog(JFrame owner, AppState state) {
            super(owner, "Registro de usuario", true);
            setSize(520, 620);
            setLocationRelativeTo(owner);
            setLayout(new BorderLayout(10, 10));

            JPanel form = new JPanel();
            form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
            form.setBorder(new EmptyBorder(15, 15, 15, 15));

            form.add(campo(form, "Nombre:", txtNombre));
            form.add(campo(form, "Correo:", txtEmail));
            form.add(campo(form, "Contraseña:", txtContrasena));
            form.add(campo(form, "Peso (kg):", txtPeso));
            form.add(campo(form, "Altura (cm):", txtAltura));
            form.add(campo(form, "Género:", cmbGenero));
            form.add(campo(form, "Condición:", cmbCondicion));
            form.add(campo(form, "Objetivo:", cmbObjetivo));

            JPanel membresia = new JPanel(new GridLayout(0, 2, 8, 8));
            membresia.add(new JLabel("Membresía:"));
            membresia.add(cmbMembresia);
            form.add(membresia);

            panelPago.add(new JLabel("Tarjeta:"));
            panelPago.add(txtTarjeta);
            panelPago.add(new JLabel("Código:"));
            panelPago.add(txtCodigo);
            panelPago.setVisible(false);
            form.add(panelPago);

            String[] dias = {"LUNES", "MARTES", "MIERCOLES", "JUEVES", "VIERNES", "SABADO", "DOMINGO"};
            listaDias = new JList<>(dias);
            listaDias.setVisibleRowCount(4);
            listaDias.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
            JPanel diasPanel = new JPanel(new BorderLayout());
            diasPanel.add(new JLabel("Días de entrenamiento:"), BorderLayout.NORTH);
            diasPanel.add(new JScrollPane(listaDias), BorderLayout.CENTER);
            form.add(diasPanel);

            cmbMembresia.addActionListener(e -> {
                panelPago.setVisible("PREMIUM".equals(cmbMembresia.getSelectedItem()));
                panelPago.revalidate();
                panelPago.repaint();
            });

            add(new JScrollPane(form), BorderLayout.CENTER);

            JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            JButton btnGuardar = new JButton("Registrar");
            JButton btnCancelar = new JButton("Cancelar");
            btnGuardar.addActionListener(e -> registrar(state));
            btnCancelar.addActionListener(e -> dispose());
            botones.add(btnCancelar);
            botones.add(btnGuardar);
            add(botones, BorderLayout.SOUTH);
        }

        private void registrar(AppState state) {
            try {
                String nombre = txtNombre.getText().trim();
                String email = txtEmail.getText().trim();
                String contrasena = new String(txtContrasena.getPassword()).trim();
                String pesoTexto = txtPeso.getText().trim();
                String alturaTexto = txtAltura.getText().trim();
                if (nombre.isEmpty() || email.isEmpty() || contrasena.isEmpty() || pesoTexto.isEmpty() || alturaTexto.isEmpty()) {
                    throw new IllegalArgumentException("Completa todos los campos.");
                }
                if (!soloNumeros(pesoTexto) || !soloNumeros(alturaTexto)) {
                    throw new IllegalArgumentException("Peso y altura deben ser numéricos.");
                }

                double peso = Double.parseDouble(pesoTexto);
                double altura = Double.parseDouble(alturaTexto);
                Membresia membresia = "PREMIUM".equals(cmbMembresia.getSelectedItem())
                        ? state.getGestorMembresias().seleccionarMembresia("PREMIUM", txtTarjeta.getText(), txtCodigo.getText())
                        : state.getGestorMembresias().crearMembresiaBasica();

                Usuario usuario = new Usuario(
                        nombre,
                        email,
                        contrasena,
                        new DatosFisicos(peso, altura, (String) cmbGenero.getSelectedItem(), (String) cmbCondicion.getSelectedItem()),
                        membresia,
                        (ObjetivoUsuario) cmbObjetivo.getSelectedItem()
                );

                for (String dia : listaDias.getSelectedValuesList()) {
                    usuario.agregarDiaDeEntrenamientoSeleccionado(dia);
                }
                if (usuario.getDiasDeEntrenamientoSeleccionados().isEmpty()) {
                    throw new IllegalArgumentException("Selecciona al menos un día de entrenamiento.");
                }

                state.getGestorUsuarios().registrarUsuario(usuario);
                dispose();
                JOptionPane.showMessageDialog(InterfazRolesApp.this, "Usuario registrado.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private class LoginCoachDialog extends JDialog {
        private final JTextField txtEmail = new JTextField();
        private final JPasswordField txtContrasena = new JPasswordField();

        LoginCoachDialog(JFrame owner, AppState state) {
            super(owner, "Inicio de sesión de coach", true);
            setSize(420, 250);
            setLocationRelativeTo(owner);
            setLayout(new BorderLayout(10, 10));

            JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
            form.setBorder(new EmptyBorder(15, 15, 15, 15));
            form.add(new JLabel("Correo:"));
            form.add(txtEmail);
            form.add(new JLabel("Contraseña:"));
            form.add(txtContrasena);
            add(form, BorderLayout.CENTER);

            JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            JButton btnLogin = new JButton("Entrar");
            JButton btnRegistro = new JButton("Registrarse");
            JButton btnVolver = new JButton("Volver");
            btnLogin.addActionListener(e -> iniciarSesion());
            btnRegistro.addActionListener(e -> new RegistroCoachDialog(owner, state).setVisible(true));
            btnVolver.addActionListener(e -> dispose());
            botones.add(btnRegistro);
            botones.add(btnVolver);
            botones.add(btnLogin);
            add(botones, BorderLayout.SOUTH);
        }

        private void iniciarSesion() {
            try {
                appState.getGestorCoaches().iniciarSesion(txtEmail.getText(), new String(txtContrasena.getPassword()));
                Coach coach = appState.getGestorCoaches().getCoachActivo();
                dispose();
                abrirDashboardCoach(coach);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private class RegistroCoachDialog extends JDialog {
        private final JTextField txtNombre = new JTextField();
        private final JTextField txtEmail = new JTextField();
        private final JPasswordField txtContrasena = new JPasswordField();

        RegistroCoachDialog(JFrame owner, AppState state) {
            super(owner, "Registro de coach", true);
            setSize(420, 240);
            setLocationRelativeTo(owner);
            setLayout(new BorderLayout(10, 10));

            JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
            form.setBorder(new EmptyBorder(15, 15, 15, 15));
            form.add(new JLabel("Nombre:"));
            form.add(txtNombre);
            form.add(new JLabel("Correo:"));
            form.add(txtEmail);
            form.add(new JLabel("Contraseña:"));
            form.add(txtContrasena);
            add(form, BorderLayout.CENTER);

            JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            JButton btnGuardar = new JButton("Registrar");
            JButton btnCancelar = new JButton("Cancelar");
            btnGuardar.addActionListener(e -> registrar(state));
            btnCancelar.addActionListener(e -> dispose());
            botones.add(btnCancelar);
            botones.add(btnGuardar);
            add(botones, BorderLayout.SOUTH);
        }

        private void registrar(AppState state) {
            try {
                String nombre = txtNombre.getText().trim();
                String email = txtEmail.getText().trim();
                String contrasena = new String(txtContrasena.getPassword()).trim();
                if (nombre.isEmpty() || email.isEmpty() || contrasena.isEmpty()) {
                    throw new IllegalArgumentException("Completa todos los campos.");
                }
                state.getGestorCoaches().registrarCoach(new Coach(nombre, "GENERAL", email, contrasena));
                dispose();
                JOptionPane.showMessageDialog(InterfazRolesApp.this, "Coach registrado.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private abstract class BaseDashboardFrame extends JFrame {
        BaseDashboardFrame(String titulo) {
            setTitle(titulo);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            setSize(920, 680);
            setLocationRelativeTo(InterfazRolesApp.this);
            addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    InterfazRolesApp.this.volverAlInicio();
                }
            });
        }

        protected JPanel encabezado(String titulo, String subtitulo, Runnable onLogout) {
            JPanel panel = new JPanel(new BorderLayout());
            panel.setBorder(new EmptyBorder(12, 12, 12, 12));
            JLabel lbl = new JLabel("<html><b>" + titulo + "</b><br>" + subtitulo + "</html>");
            panel.add(lbl, BorderLayout.WEST);
            JButton btnSalir = new JButton("Cerrar sesión");
            btnSalir.addActionListener(e -> {
                onLogout.run();
                dispose();
            });
            panel.add(btnSalir, BorderLayout.EAST);
            return panel;
        }
    }

    private class DashboardUsuarioFrame extends BaseDashboardFrame {
        private final Usuario usuario;
        private final AppState state;
        private final JTabbedPane tabs = new JTabbedPane();
        private JPanel headerPanel;
        private JTextArea areaRutina;
        private JTextField txtMes;
        private JTextField txtDia;
        private JComboBox<String> cmbDiaSemana;

        DashboardUsuarioFrame(JFrame owner, AppState state, Usuario usuario) {
            super("Usuario - " + usuario.getNombreDelUsuario());
            this.usuario = usuario;
            this.state = state;
            setLayout(new BorderLayout());
            addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    try {
                        if (state.getGestorUsuarios().haySesionActiva()) {
                            state.getGestorUsuarios().cerrarSesion();
                        }
                    } catch (Exception ignored) {
                    }
                    InterfazRolesApp.this.volverAlInicio();
                }
            });
            headerPanel = encabezado("Usuario: " + usuario.getNombreDelUsuario(), usuario.getMembresia().getTipoDeMembresia(), () -> {
                try {
                    if (state.getGestorUsuarios().haySesionActiva()) {
                        state.getGestorUsuarios().cerrarSesion();
                    }
                } catch (Exception ex) {
                    mostrarError(ex);
                }
                InterfazRolesApp.this.volverAlInicio();
            });
            add(headerPanel, BorderLayout.NORTH);
            tabs.addTab("Rutinas", crearTabRutinas(state));
            tabs.addTab("Asistencia", crearTabAsistencia(state));
            tabs.addTab("Premium", crearTabPremium(state));
            add(tabs, BorderLayout.CENTER);
        }

        private JPanel crearTabRutinas(AppState state) {
            JPanel panel = new JPanel(new BorderLayout(10, 10));
            panel.setBorder(new EmptyBorder(15, 15, 15, 15));
            areaRutina = new JTextArea(18, 50);
            areaRutina.setEditable(false);
            panel.add(new JScrollPane(areaRutina), BorderLayout.CENTER);

            JPanel acciones = new JPanel(new FlowLayout(FlowLayout.LEFT));
            JButton btnGenerar = new JButton("Generar rutina genérica");
            JButton btnVer = new JButton("Ver rutina");
            JButton btnAgregar = new JButton("Aumentar ejercicio");
            btnAgregar.setVisible(usuario.getMembresia().esPremium());

            btnGenerar.addActionListener(e -> {
                try {
                    String nivel = pedirNivel();
                    if (nivel == null) {
                        return;
                    }
                    state.getGestorRutinas().generarRutinaGenerica(usuario, nivel);
                    refrescarRutina();
                } catch (Exception ex) {
                    mostrarError(ex);
                }
            });

            btnVer.addActionListener(e -> refrescarRutina());
            btnAgregar.addActionListener(e -> agregarEjercicio(state));
            acciones.add(btnGenerar);
            acciones.add(btnVer);
            acciones.add(btnAgregar);
            panel.add(acciones, BorderLayout.SOUTH);
            refrescarRutina();
            return panel;
        }

        private JPanel crearTabAsistencia(AppState state) {
            JPanel panel = new JPanel(new BorderLayout(10, 10));
            panel.setBorder(new EmptyBorder(15, 15, 15, 15));
            JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
            cmbDiaSemana = new JComboBox<>(new String[]{"LUNES", "MARTES", "MIERCOLES", "JUEVES", "VIERNES", "SABADO", "DOMINGO"});
            txtMes = new JTextField();
            txtDia = new JTextField();
            form.add(new JLabel("Día semana:"));
            form.add(cmbDiaSemana);
            form.add(new JLabel("Mes (1-12):"));
            form.add(txtMes);
            form.add(new JLabel("Día del mes (1-31):"));
            form.add(txtDia);
            panel.add(form, BorderLayout.NORTH);

            JPanel acciones = new JPanel(new FlowLayout(FlowLayout.LEFT));
            JButton btnAsistencia = new JButton("Registrar asistencia");
            JButton btnCumplimiento = new JButton("Registrar cumplimiento");
            JButton btnResumen = new JButton("Ver resumen");

            btnAsistencia.addActionListener(e -> registrarAsistencia(state));
            btnCumplimiento.addActionListener(e -> registrarCumplimiento(state));
            btnResumen.addActionListener(e -> mostrarResumen(state));
            acciones.add(btnAsistencia);
            acciones.add(btnCumplimiento);
            acciones.add(btnResumen);
            panel.add(acciones, BorderLayout.SOUTH);
            return panel;
        }

        private void registrarAsistencia(AppState state) {
            try {
                LocalDate fecha = obtenerFecha();
                LocalDate anterior = usuario.getFechaActualRegistrada();
                String diaSemana = (String) cmbDiaSemana.getSelectedItem();
                state.getGestorRutinas().registrarAsistencia(usuario, diaSemana, fecha.getMonthValue(), fecha.getDayOfMonth());
                refrescarRutina();
                if (anterior != null && anterior.getMonthValue() != fecha.getMonthValue()) {
                    int opcion = JOptionPane.showConfirmDialog(this, "Nuevo mes detectado. ¿Quieres cambiar de objetivo?", "Cambio de objetivo", JOptionPane.YES_NO_OPTION);
                    if (opcion == JOptionPane.YES_OPTION) {
                        cambiarObjetivo(state);
                    }
                }
                JOptionPane.showMessageDialog(this, "Asistencia registrada para " + fecha.getDayOfMonth() + "/" + fecha.getMonthValue(), "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                mostrarError(ex);
            }
        }

        private void registrarCumplimiento(AppState state) {
            try {
                LocalDate fecha = obtenerFecha();
                int opcion = JOptionPane.showConfirmDialog(this, "¿Cumplió la rutina de ese día?", "Cumplimiento", JOptionPane.YES_NO_OPTION);
                state.getGestorRutinas().registrarCumplimiento(usuario, fecha.getMonthValue(), fecha.getDayOfMonth(), opcion == JOptionPane.YES_OPTION);
                JOptionPane.showMessageDialog(this, "Cumplimiento registrado.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                mostrarError(ex);
            }
        }

        private void mostrarResumen(AppState state) {
            try {
                JOptionPane.showMessageDialog(this, state.getGestorRutinas().verAsistencia(usuario), "Resumen de asistencia", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                mostrarError(ex);
            }
        }

        private void refrescarRutina() {
            if (usuario.getRutinaActual() == null) {
                areaRutina.setText("No hay rutina generada.");
                return;
            }
            try {
                areaRutina.setText(state.getGestorRutinas().verRutinaDelDia(usuario));
            } catch (Exception ex) {
                areaRutina.setText(ex.getMessage());
            }
        }

        private void agregarEjercicio(AppState state) {
            try {
                if (!usuario.getMembresia().esPremium()) {
                    throw new IllegalArgumentException("Solo premium puede aumentar ejercicios.");
                }
                JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
                JTextField txtNombre = new JTextField();
                JComboBox<String> cmbTipo = new JComboBox<>(new String[]{"FUERZA", "CARDIO", "MAQUINA", "MOVILIDAD"});
                JTextField txtSeries = new JTextField();
                JTextField txtReps = new JTextField();
                JComboBox<String> cmbNivel = new JComboBox<>(new String[]{"FACIL", "MEDIO", "DIFICIL"});
                JComboBox<String> cmbEsp = new JComboBox<>(new String[]{"PECHO", "ESPALDA", "PIERNA", "HOMBRO", "BRAZO", "ABDOMEN", "CARDIO", "GENERAL"});
                JComboBox<String> cmbPri = new JComboBox<>(new String[]{"ALTA", "MEDIA", "BAJA"});
                JComboBox<String> cmbRes = new JComboBox<>(new String[]{"NINGUNA", "ESPALDA", "RESPIRATORIA", "RODILLA", "HOMBRO", "CODO", "CADERA"});
                form.add(new JLabel("Nombre:")); form.add(txtNombre);
                form.add(new JLabel("Tipo:")); form.add(cmbTipo);
                form.add(new JLabel("Series:")); form.add(txtSeries);
                form.add(new JLabel("Repeticiones:")); form.add(txtReps);
                form.add(new JLabel("Nivel:")); form.add(cmbNivel);
                form.add(new JLabel("Especialización:")); form.add(cmbEsp);
                form.add(new JLabel("Prioridad:")); form.add(cmbPri);
                form.add(new JLabel("Restricción:")); form.add(cmbRes);
                int resultado = JOptionPane.showConfirmDialog(this, form, "Aumentar ejercicio", JOptionPane.OK_CANCEL_OPTION);
                if (resultado != JOptionPane.OK_OPTION) {
                    return;
                }
                Ejercicio ejercicio = new Ejercicio(
                        txtNombre.getText().trim(),
                        (String) cmbTipo.getSelectedItem(),
                        Integer.parseInt(txtSeries.getText().trim()),
                        Integer.parseInt(txtReps.getText().trim()),
                        (String) cmbNivel.getSelectedItem(),
                        (String) cmbEsp.getSelectedItem(),
                        (String) cmbPri.getSelectedItem(),
                        (String) cmbRes.getSelectedItem()
                );
                state.getGestorRutinas().agregarEjercicioManual(usuario, ejercicio);
                refrescarRutina();
            } catch (Exception ex) {
                mostrarError(ex);
            }
        }

        private void cambiarObjetivo(AppState state) {
            ObjetivoUsuario objetivo = (ObjetivoUsuario) JOptionPane.showInputDialog(
                    this,
                    "Elige tu nuevo objetivo:",
                    "Cambio de objetivo",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    ObjetivoUsuario.values(),
                    usuario.getObjetivoActual()
            );
            if (objetivo != null) {
                usuario.setObjetivoActual(objetivo);
            }
        }

        private String pedirNivel() {
            return (String) JOptionPane.showInputDialog(
                    this,
                    "Selecciona el nivel:",
                    "Nivel de rutina",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    new String[]{"FACIL", "MEDIO", "DIFICIL"},
                    "FACIL"
            );
        }

        private LocalDate obtenerFecha() {
            String mesTexto = txtMes.getText().trim();
            String diaTexto = txtDia.getText().trim();
            if (mesTexto.isEmpty() || diaTexto.isEmpty()) {
                throw new IllegalArgumentException("Mes y día no pueden estar vacíos.");
            }
            if (!soloNumeros(mesTexto) || !soloNumeros(diaTexto)) {
                throw new IllegalArgumentException("Mes y día deben ser numéricos.");
            }
            int mes = Integer.parseInt(mesTexto);
            int dia = Integer.parseInt(diaTexto);
            if (mes <= 0 || mes > 12) {
                throw new IllegalArgumentException("El mes debe estar entre 1 y 12.");
            }
            if (dia <= 0 || dia > 31) {
                throw new IllegalArgumentException("El día debe estar entre 1 y 31.");
            }
            try {
                return LocalDate.of(LocalDate.now().getYear(), mes, dia);
            } catch (DateTimeException e) {
                throw new IllegalArgumentException("La fecha ingresada no es valida.");
            }
        }

        private JPanel crearTabPremium(AppState state) {
            JPanel panel = new JPanel(new BorderLayout(10, 10));
            panel.setBorder(new EmptyBorder(15, 15, 15, 15));

            JPanel infoPanelBase = new JPanel(new GridLayout(0, 1, 8, 8));
            String tipoMembresia = usuario.getMembresia().getTipoDeMembresia();
            String estado = tipoMembresia.equals("PREMIUM") ? "✓ PREMIUM" : "GRATIS";
            
            JLabel lblEstado = new JLabel("Estado de membresía: " + estado);
            lblEstado.setFont(new Font("Arial", Font.BOLD, 16));
            infoPanelBase.add(lblEstado);

            String descripcion = tipoMembresia.equals("PREMIUM") ? 
                "Tienes acceso a todas las características premium. Puedes volver a membresía gratis cuando desees." :
                "Membresía actual: GRATIS\n\nCon membresía PREMIUM accedes a:\n- Agregar ejercicios personalizados\n- Acceso a coach especializado\n- Rutinas avanzadas\n- Más opciones de personalización";
            
            JTextArea txtDescripcion = new JTextArea(descripcion);
            txtDescripcion.setEditable(false);
            txtDescripcion.setLineWrap(true);
            txtDescripcion.setWrapStyleWord(true);
            txtDescripcion.setFont(new Font("Arial", Font.PLAIN, 12));
            infoPanelBase.add(new JScrollPane(txtDescripcion));

            panel.add(infoPanelBase, BorderLayout.CENTER);

            JPanel botonesPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
            
            if (tipoMembresia.equals("GRATIS")) {
                JButton btnUpgradePremium = new JButton("Cambiar a PREMIUM");
                btnUpgradePremium.setBackground(new Color(76, 175, 80));
                btnUpgradePremium.setForeground(Color.WHITE);
                btnUpgradePremium.setFont(new Font("Arial", Font.BOLD, 12));
                btnUpgradePremium.setPreferredSize(new Dimension(200, 50));
                
                btnUpgradePremium.addActionListener(e -> cambiarAPremium(state));
                botonesPanel.add(btnUpgradePremium);
            } else {
                JButton btnBackGratis = new JButton("Cambiar a GRATIS");
                btnBackGratis.setBackground(new Color(244, 67, 54));
                btnBackGratis.setForeground(Color.WHITE);
                btnBackGratis.setFont(new Font("Arial", Font.BOLD, 12));
                btnBackGratis.setPreferredSize(new Dimension(200, 50));
                
                btnBackGratis.addActionListener(e -> cambiarAGratis(state));
                botonesPanel.add(btnBackGratis);
            }

            panel.add(botonesPanel, BorderLayout.SOUTH);
            return panel;
        }

        private void cambiarAPremium(AppState state) {
            try {
                JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
                JTextField txtTarjeta = new JTextField();
                JTextField txtCodigo = new JTextField();
                
                form.add(new JLabel("Tarjeta (16 dígitos):"));
                form.add(txtTarjeta);
                form.add(new JLabel("Código de seguridad:"));
                form.add(txtCodigo);
                
                int resultado = JOptionPane.showConfirmDialog(this, form, "Confirmar cambio a PREMIUM", JOptionPane.OK_CANCEL_OPTION);
                
                if (resultado == JOptionPane.OK_OPTION) {
                    if (txtTarjeta.getText().isEmpty() || txtCodigo.getText().isEmpty()) {
                        throw new IllegalArgumentException("Todos los campos son requeridos.");
                    }
                    if (!soloNumeros(txtTarjeta.getText()) || !soloNumeros(txtCodigo.getText())) {
                        throw new IllegalArgumentException("Tarjeta y código deben ser numéricos.");
                    }
                    if (txtTarjeta.getText().length() != 16) {
                        throw new IllegalArgumentException("La tarjeta debe tener exactamente 16 dígitos.");
                    }
                    
                    usuario.getMembresia().setTipoDeMembresia("PREMIUM");
                    usuario.getMembresia().setCosto(9.99);
                    usuario.getMembresia().setAccesoCoach(true);
                    
                    JOptionPane.showMessageDialog(this, 
                        "¡Felicidades! Ahora eres usuario PREMIUM.", 
                        "Éxito", 
                        JOptionPane.INFORMATION_MESSAGE);
                    
                    getContentPane().remove(headerPanel);
                    headerPanel = encabezado("Usuario: " + usuario.getNombreDelUsuario(), usuario.getMembresia().getTipoDeMembresia(), () -> {
                        try {
                            if (state.getGestorUsuarios().haySesionActiva()) {
                                state.getGestorUsuarios().cerrarSesion();
                            }
                        } catch (Exception ex) {
                            mostrarError(ex);
                        }
                        InterfazRolesApp.this.volverAlInicio();
                    });
                    add(headerPanel, BorderLayout.NORTH);
                    
                    tabs.setComponentAt(tabs.indexOfTab("Rutinas"), crearTabRutinas(state));
                    tabs.setComponentAt(tabs.indexOfTab("Premium"), crearTabPremium(state));
                    tabs.setSelectedIndex(tabs.indexOfTab("Rutinas"));
                    
                    validate();
                    repaint();
                }
            } catch (Exception ex) {
                mostrarError(ex);
            }
        }

        private void cambiarAGratis(AppState state) {
            try {
                int opcion = JOptionPane.showConfirmDialog(this, 
                    "¿Estás seguro de que deseas cambiar a membresía GRATIS?\nPerderas acceso a funciones premium.", 
                    "Confirmar cambio a GRATIS", 
                    JOptionPane.YES_NO_OPTION);
                
                if (opcion == JOptionPane.YES_OPTION) {
                    usuario.getMembresia().setTipoDeMembresia("GRATIS");
                    usuario.getMembresia().setCosto(0.0);
                    usuario.getMembresia().setAccesoCoach(false);
                    
                    JOptionPane.showMessageDialog(this, 
                        "Has cambiado a membresía GRATIS.", 
                        "Éxito", 
                        JOptionPane.INFORMATION_MESSAGE);
                    
                    getContentPane().remove(headerPanel);
                    headerPanel = encabezado("Usuario: " + usuario.getNombreDelUsuario(), usuario.getMembresia().getTipoDeMembresia(), () -> {
                        try {
                            if (state.getGestorUsuarios().haySesionActiva()) {
                                state.getGestorUsuarios().cerrarSesion();
                            }
                        } catch (Exception ex) {
                            mostrarError(ex);
                        }
                        InterfazRolesApp.this.volverAlInicio();
                    });
                    add(headerPanel, BorderLayout.NORTH);
                    
                    tabs.setComponentAt(tabs.indexOfTab("Rutinas"), crearTabRutinas(state));
                    tabs.setComponentAt(tabs.indexOfTab("Premium"), crearTabPremium(state));
                    tabs.setSelectedIndex(tabs.indexOfTab("Rutinas"));
                    
                    validate();
                    repaint();
                }
            } catch (Exception ex) {
                mostrarError(ex);
            }
        }

        private void mostrarError(Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private class DashboardCoachFrame extends BaseDashboardFrame {
        private final Coach coach;
        private final AppState state;
        private final JComboBox<Usuario> comboUsuarios;
        private final JTabbedPane tabs = new JTabbedPane();

        DashboardCoachFrame(JFrame owner, AppState state, Coach coach) {
            super("Coach - " + coach.getNombreDelCoach());
            this.coach = coach;
            this.state = state;
            setLayout(new BorderLayout());
            JPanel top = new JPanel(new BorderLayout());
            addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    try {
                        if (state.getGestorCoaches().haySesionActiva()) {
                            state.getGestorCoaches().cerrarSesion();
                        }
                    } catch (Exception ignored) {
                    }
                    InterfazRolesApp.this.volverAlInicio();
                }
            });
            top.add(encabezado("Coach: " + coach.getNombreDelCoach(), coach.getEmail(), () -> {
                try {
                    if (state.getGestorCoaches().haySesionActiva()) {
                        state.getGestorCoaches().cerrarSesion();
                    }
                } catch (Exception ex) {
                    mostrarError(ex);
                }
                InterfazRolesApp.this.volverAlInicio();
            }), BorderLayout.NORTH);

            comboUsuarios = new JComboBox<>(state.getGestorUsuarios().getUsuariosRegistrados().toArray(new Usuario[0]));
            comboUsuarios.addActionListener(e -> reconstruirTabs(state));

            JPanel selector = new JPanel(new FlowLayout(FlowLayout.LEFT));
            selector.setBorder(new EmptyBorder(10, 12, 10, 12));
            selector.add(new JLabel("Usuario:"));
            selector.add(comboUsuarios);
            top.add(selector, BorderLayout.SOUTH);
            add(top, BorderLayout.NORTH);

            reconstruirTabs(state);
            add(tabs, BorderLayout.CENTER);
        }

        private void reconstruirTabs(AppState state) {
            tabs.removeAll();
            Usuario usuario = (Usuario) comboUsuarios.getSelectedItem();
            if (usuario == null) {
                return;
            }
            tabs.addTab("Datos físicos", crearTabDatosFisicos(usuario));
            tabs.addTab("Objetivo", crearTabObjetivo(usuario));
            if (usuario.getMembresia().esPremium()) {
                tabs.addTab("Rutina especializada", crearTabRutinaEspecializada(state, usuario));
                tabs.addTab("Ver rutina", crearTabVerRutina(state, usuario));
            }
            tabs.revalidate();
            tabs.repaint();
        }

        private JPanel crearTabDatosFisicos(Usuario usuario) {
            JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));
            panel.setBorder(new EmptyBorder(15, 15, 15, 15));
            JTextField txtPeso = new JTextField(String.valueOf(usuario.getDatosFisicos().getPeso()));
            JTextField txtAltura = new JTextField(String.valueOf(usuario.getDatosFisicos().getAltura()));
            JComboBox<String> cmbGenero = new JComboBox<>(new String[]{"MASCULINO", "FEMENINO", "OTRO"});
            cmbGenero.setSelectedItem(usuario.getDatosFisicos().getGenero());
            JComboBox<String> cmbCondicion = new JComboBox<>(new String[]{"NINGUNA", "ESPALDA", "RESPIRATORIA", "RODILLA", "HOMBRO", "CODO", "CADERA"});
            cmbCondicion.setSelectedItem(usuario.getDatosFisicos().getCondicionEspecial());
            panel.add(new JLabel("Peso:")); panel.add(txtPeso);
            panel.add(new JLabel("Altura:")); panel.add(txtAltura);
            panel.add(new JLabel("Género:")); panel.add(cmbGenero);
            panel.add(new JLabel("Condición:")); panel.add(cmbCondicion);
            JButton btnGuardar = new JButton("Guardar");
            btnGuardar.addActionListener(e -> {
                try {
                    Usuario seleccionado = (Usuario) comboUsuarios.getSelectedItem();
                    seleccionado.setDatosFisicos(new DatosFisicos(Double.parseDouble(txtPeso.getText().trim()), Double.parseDouble(txtAltura.getText().trim()), (String) cmbGenero.getSelectedItem(), (String) cmbCondicion.getSelectedItem()));
                    JOptionPane.showMessageDialog(this, "Datos físicos actualizados.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    mostrarError(ex);
                }
            });
            panel.add(new JLabel(""));
            panel.add(btnGuardar);
            return panel;
        }

        private JPanel crearTabObjetivo(Usuario usuario) {
            JPanel panel = new JPanel(new BorderLayout(8, 8));
            panel.setBorder(new EmptyBorder(15, 15, 15, 15));
            JComboBox<ObjetivoUsuario> cmb = new JComboBox<>(ObjetivoUsuario.values());
            cmb.setSelectedItem(usuario.getObjetivoActual());
            panel.add(cmb, BorderLayout.CENTER);
            JButton btnGuardar = new JButton("Guardar objetivo");
            btnGuardar.addActionListener(e -> {
                try {
                    usuario.setObjetivoActual((ObjetivoUsuario) cmb.getSelectedItem());
                    JOptionPane.showMessageDialog(this, "Objetivo actualizado.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    mostrarError(ex);
                }
            });
            panel.add(btnGuardar, BorderLayout.SOUTH);
            return panel;
        }

        private JPanel crearTabRutinaEspecializada(AppState state, Usuario usuario) {
            JPanel panel = new JPanel(new BorderLayout(8, 8));
            panel.setBorder(new EmptyBorder(15, 15, 15, 15));
            JComboBox<String> cmb = new JComboBox<>(new String[]{"PIERNA", "BRAZO", "PECHO", "ESPALDA", "HOMBRO", "ABDOMEN", "CARDIO", "GENERAL"});
            JTextArea area = new JTextArea(14, 40);
            area.setEditable(false);
            panel.add(cmb, BorderLayout.NORTH);
            panel.add(new JScrollPane(area), BorderLayout.CENTER);
            JButton btnGenerar = new JButton("Crear rutina especializada");
            btnGenerar.addActionListener(e -> {
                try {
                    state.getGestorRutinas().generarRutinaEspecializada(usuario, (String) cmb.getSelectedItem());
                    area.setText(state.getGestorRutinas().verRutinaDelDia(usuario));
                } catch (Exception ex) {
                    mostrarError(ex);
                }
            });
            panel.add(btnGenerar, BorderLayout.SOUTH);
            return panel;
        }

        private JPanel crearTabVerRutina(AppState state, Usuario usuario) {
            JPanel panel = new JPanel(new BorderLayout(8, 8));
            panel.setBorder(new EmptyBorder(15, 15, 15, 15));
            JTextArea area = new JTextArea(16, 40);
            area.setEditable(false);
            JButton btnVer = new JButton("Ver rutina");
            btnVer.addActionListener(e -> {
                try {
                    area.setText(state.getGestorRutinas().verRutinaDelDia(usuario));
                } catch (Exception ex) {
                    mostrarError(ex);
                }
            });
            panel.add(btnVer, BorderLayout.NORTH);
            panel.add(new JScrollPane(area), BorderLayout.CENTER);
            return panel;
        }
    }

    private JPanel campo(JPanel owner, String texto, JComponent componente) {
        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));
        panel.add(new JLabel(texto));
        panel.add(componente);
        return panel;
    }

    private void mostrarError(Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}
