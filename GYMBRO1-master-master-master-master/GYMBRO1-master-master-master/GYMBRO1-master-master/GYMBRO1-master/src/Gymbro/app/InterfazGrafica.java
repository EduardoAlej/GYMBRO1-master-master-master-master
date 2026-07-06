package Gymbro.app;

import Gymbro.logica.AjustadorNivelRutina;
import Gymbro.logica.GestorMembresias;
import Gymbro.logica.GestorRutinas;
import Gymbro.logica.GestorUsuarios;
import Gymbro.modelo.*;

import javax.swing.*;
import java.awt.*;

public class InterfazGrafica extends JFrame {
    private GestorUsuarios gestorUsuarios;
    private GestorMembresias gestorMembresias;
    private GestorRutinas gestorRutinas;
    private Usuario usuarioActivo;
    private JTextArea resumenPerfilArea;

    public InterfazGrafica() {
        gestorUsuarios = new GestorUsuarios();
        gestorMembresias = new GestorMembresias();
        gestorRutinas = new GestorRutinas();
        usuarioActivo = null;

        setTitle("GYMBRO - Sistema de Gestión de Rutinas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);
        setResizable(true);

        inicializarInterfaz();
        setVisible(true);
    }

    private void inicializarInterfaz() {
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.PLAIN, 12));

        // Pestaña de Inicio de Sesión
        tabbedPane.addTab("Inicio de Sesion", crearPestanaInicioSesion());

        // Pestaña de Datos Físicos
        tabbedPane.addTab("Datos Fisicos", crearPestanaDatosFisicos());

        // Pestaña de Objetivos
        tabbedPane.addTab("Objetivos", crearPestanaObjetivos());

        // Pestaña de Perfil y Nivel
        tabbedPane.addTab("Perfil y Nivel", crearPestanaPerfilYNivel());

        // Pestaña de Nivel de Rutina
        tabbedPane.addTab("Nivel de Rutina", crearPestanaNivelRutina());

        // Pestaña de Rutinas
        tabbedPane.addTab("Rutinas", crearPestanaRutinas());

        // Pestaña de Coach
        tabbedPane.addTab("Coach", crearPestanaCoach());

        // Pestaña para Mejorar Rutina
        tabbedPane.addTab("Mejorar Rutina", crearPestanaMejorarRutina());

        // Pestaña para Cambiar Membresia
        tabbedPane.addTab("Cambiar Membresia", crearPestanaCambiarMembresia());

        add(tabbedPane);
    }

    private JPanel crearPestanaInicioSesion() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(new Color(240, 240, 240));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Título
        JLabel titulo = new JLabel("Inicio de Sesión / Registro");
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titulo, gbc);

        // Email
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        panel.add(new JLabel("Email:"), gbc);

        JTextField emailField = new JTextField(20);
        gbc.gridx = 1;
        panel.add(emailField, gbc);

        // Contraseña
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Contraseña:"), gbc);

        JPasswordField passwordField = new JPasswordField(20);
        gbc.gridx = 1;
        panel.add(passwordField, gbc);

        // Botones
        JButton btnLogin = new JButton("Iniciar Sesión");
        JButton btnRegister = new JButton("Registrarse");
        JButton btnLogout = new JButton("Cerrar Sesion");

        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(btnLogin, gbc);

        gbc.gridx = 1;
        panel.add(btnRegister, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        panel.add(btnLogout, gbc);

        btnLogin.addActionListener(e -> realizarInicioSesion(emailField.getText(), new String(passwordField.getPassword())));

        btnRegister.addActionListener(e -> {
            try {
                mostrarDialogoRegistro();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnLogout.addActionListener(e -> cerrarSesionActual());

        return panel;
    }

    private JPanel crearPestanaDatosFisicos() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(new Color(240, 240, 240));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Datos Físicos");
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titulo, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        panel.add(new JLabel("Peso (kg):"), gbc);

        JTextField pesoField = new JTextField(15);
        if (usuarioActivo != null && usuarioActivo.getDatosFisicos() != null) {
            pesoField.setText(String.valueOf(usuarioActivo.getDatosFisicos().getPeso()));
        }
        gbc.gridx = 1;
        panel.add(pesoField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Altura (cm):"), gbc);

        JTextField alturaField = new JTextField(15);
        if (usuarioActivo != null && usuarioActivo.getDatosFisicos() != null) {
            alturaField.setText(String.valueOf(usuarioActivo.getDatosFisicos().getAltura()));
        }
        gbc.gridx = 1;
        panel.add(alturaField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(new JLabel("Género:"), gbc);

        String[] generos = {"MASCULINO", "FEMENINO", "OTRO"};
        JComboBox<String> generoBox = new JComboBox<>(generos);
        if (usuarioActivo != null && usuarioActivo.getDatosFisicos() != null) {
            generoBox.setSelectedItem(usuarioActivo.getDatosFisicos().getGenero());
        }
        gbc.gridx = 1;
        panel.add(generoBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(new JLabel("Condición Especial:"), gbc);

        String[] condiciones = {"NINGUNA", "ESPALDA", "RESPIRATORIA", "RODILLA", "HOMBRO", "CODO", "CADERA"};
        JComboBox<String> condicionBox = new JComboBox<>(condiciones);
        if (usuarioActivo != null && usuarioActivo.getDatosFisicos() != null) {
            condicionBox.setSelectedItem(usuarioActivo.getDatosFisicos().getCondicionEspecial());
        }
        gbc.gridx = 1;
        panel.add(condicionBox, gbc);

        JButton btnGuardar = new JButton("Guardar Datos");
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        panel.add(btnGuardar, gbc);

        btnGuardar.addActionListener(e -> {
            try {
                if (usuarioActivo == null) {
                    JOptionPane.showMessageDialog(this, "Por favor, inicia sesión primero.", "Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                double peso = Double.parseDouble(pesoField.getText());
                double altura = Double.parseDouble(alturaField.getText());
                String genero = (String) generoBox.getSelectedItem();
                String condicion = (String) condicionBox.getSelectedItem();

                DatosFisicos datosFisicos = new DatosFisicos(peso, altura, genero, condicion);
                usuarioActivo.setDatosFisicos(datosFisicos);
                actualizarResumenPerfil();
                JOptionPane.showMessageDialog(this, "Datos físicos guardados correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Por favor, ingresa valores válidos.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        return panel;
    }

    private JPanel crearPestanaObjetivos() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(new Color(240, 240, 240));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Objetivos del Usuario");
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titulo, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        panel.add(new JLabel("Selecciona tu objetivo:"), gbc);

        JComboBox<ObjetivoUsuario> objetivoBox = new JComboBox<>(ObjetivoUsuario.values());
        if (usuarioActivo != null && usuarioActivo.getObjetivoActual() != null) {
            objetivoBox.setSelectedItem(usuarioActivo.getObjetivoActual());
        }
        gbc.gridx = 1;
        panel.add(objetivoBox, gbc);

        JButton btnGuardar = new JButton("Guardar Objetivo");
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        panel.add(btnGuardar, gbc);

        btnGuardar.addActionListener(e -> {
            try {
                if (usuarioActivo == null) {
                    JOptionPane.showMessageDialog(this, "Por favor, inicia sesión primero.", "Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                ObjetivoUsuario objetivo = (ObjetivoUsuario) objetivoBox.getSelectedItem();
                usuarioActivo.setObjetivoActual(objetivo);
                actualizarResumenPerfil();
                JOptionPane.showMessageDialog(this, "Objetivo actualizado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        return panel;
    }

    private JPanel crearPestanaPerfilYNivel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 240, 240));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Datos Fisicos y Ajuste de Nivel");
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titulo, gbc);

        resumenPerfilArea = new JTextArea(16, 36);
        resumenPerfilArea.setEditable(false);
        resumenPerfilArea.setLineWrap(true);
        resumenPerfilArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(resumenPerfilArea);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        panel.add(scrollPane, gbc);

        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weighty = 0;
        gbc.gridwidth = 1;

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Nivel de rutina:"), gbc);

        JComboBox<String> nivelBox = new JComboBox<>(new String[]{"FACIL", "MEDIO", "DIFICIL"});
        gbc.gridx = 1;
        panel.add(nivelBox, gbc);

        JButton btnActualizar = new JButton("Actualizar datos");
        JButton btnAjustarNivel = new JButton("Ajustar nivel de rutina");

        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(btnActualizar, gbc);

        gbc.gridx = 1;
        panel.add(btnAjustarNivel, gbc);

        Runnable refrescarResumen = () -> {
            try {
                actualizarResumenPerfil();
            } catch (Exception ex) {
                if (resumenPerfilArea != null) {
                    resumenPerfilArea.setText("Error al cargar los datos: " + ex.getMessage());
                }
            }
        };

        btnActualizar.addActionListener(e -> refrescarResumen.run());

        btnAjustarNivel.addActionListener(e -> {
            try {
                if (usuarioActivo == null) {
                    JOptionPane.showMessageDialog(this, "Por favor, inicia sesión primero.", "Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                if (usuarioActivo.getRutinaActual() == null) {
                    JOptionPane.showMessageDialog(this, "Primero debes generar una rutina para poder ajustar su nivel.", "Aviso", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String nivel = (String) nivelBox.getSelectedItem();
                new AjustadorNivelRutina().ajustarRutinaPorNivel(usuarioActivo.getRutinaActual(), nivel);

                JOptionPane.showMessageDialog(this, "Nivel de rutina ajustado correctamente a: " + nivel, "Éxito", JOptionPane.INFORMATION_MESSAGE);
                refrescarResumen.run();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        refrescarResumen.run();
        return panel;
    }

    private JPanel crearPestanaNivelRutina() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(new Color(240, 240, 240));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Selecciona Nivel de Rutina");
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titulo, gbc);

        String[] niveles = {"FACIL", "MEDIO", "DIFICIL"};
        JComboBox<String> nivelBox = new JComboBox<>(niveles);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        panel.add(new JLabel("Nivel:"), gbc);

        gbc.gridx = 1;
        panel.add(nivelBox, gbc);

        JButton btnGenerar = new JButton("Generar Rutina");
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        panel.add(btnGenerar, gbc);

        btnGenerar.addActionListener(e -> {
            try {
                if (usuarioActivo == null) {
                    JOptionPane.showMessageDialog(this, "Por favor, inicia sesión primero.", "Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                if (usuarioActivo.getDiasDeEntrenamientoSeleccionados().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Por favor, selecciona días de entrenamiento primero.", "Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String nivel = (String) nivelBox.getSelectedItem();
                gestorRutinas.generarRutinaGenerica(usuarioActivo, nivel);

                JOptionPane.showMessageDialog(this, "Rutina generada con nivel: " + nivel, "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        return panel;
    }

    private JPanel crearPestanaRutinas() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(new Color(240, 240, 240));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Gestión de Rutinas");
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titulo, gbc);

        JButton btnVerRutina = new JButton("Ver Rutina del Día");
        JButton btnRegistrarAsistencia = new JButton("Registrar Asistencia");
        JButton btnRegistrarCumplimiento = new JButton("Registrar Cumplimiento");
        JButton btnVerAsistencia = new JButton("Ver Asistencia");

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        panel.add(btnVerRutina, gbc);

        gbc.gridy = 2;
        panel.add(btnRegistrarAsistencia, gbc);

        gbc.gridy = 3;
        panel.add(btnRegistrarCumplimiento, gbc);

        gbc.gridy = 4;
        panel.add(btnVerAsistencia, gbc);

        btnVerRutina.addActionListener(e -> mostrarRutinaDelDia());
        btnRegistrarAsistencia.addActionListener(e -> registrarAsistencia());
        btnRegistrarCumplimiento.addActionListener(e -> registrarCumplimiento());
        btnVerAsistencia.addActionListener(e -> verAsistencia());

        return panel;
    }

    private JPanel crearPestanaCoach() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(new Color(240, 240, 240));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Servicio de Coach");
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titulo, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        panel.add(new JLabel("Nivel de Rutina:"), gbc);

        String[] niveles = {"FACIL", "MEDIO", "DIFICIL"};
        JComboBox<String> nivelBox = new JComboBox<>(niveles);
        gbc.gridx = 1;
        panel.add(nivelBox, gbc);

        JButton btnGenerar = new JButton("Generar Rutina con Coach");
        JButton btnRevisar = new JButton("Revisar Rutina con Coach");

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        panel.add(btnGenerar, gbc);

        gbc.gridy = 3;
        panel.add(btnRevisar, gbc);

        btnGenerar.addActionListener(e -> {
            try {
                if (usuarioActivo == null) {
                    JOptionPane.showMessageDialog(this, "Por favor, inicia sesión primero.", "Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                if (!usuarioActivo.getMembresia().esPremium()) {
                    JOptionPane.showMessageDialog(this, "Necesitas una membresía PREMIUM para acceder al coach.", "Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String nivel = (String) nivelBox.getSelectedItem();
                gestorRutinas.generarRutinaConCoach(usuarioActivo, nivel);

                JOptionPane.showMessageDialog(this, "Rutina generada con coach - Nivel: " + nivel, "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnRevisar.addActionListener(e -> {
            try {
                if (usuarioActivo == null) {
                    JOptionPane.showMessageDialog(this, "Por favor, inicia sesión primero.", "Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                gestorRutinas.revisarRutinaConCoach(usuarioActivo);
                JOptionPane.showMessageDialog(this, "Rutina revisada por el coach correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        return panel;
    }

    private JPanel crearPestanaMejorarRutina() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(new Color(240, 240, 240));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Mejorar Rutina");
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titulo, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        panel.add(new JLabel("Nombre del Ejercicio:"), gbc);

        JTextField nombreField = new JTextField(15);
        gbc.gridx = 1;
        panel.add(nombreField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Tipo de Ejercicio:"), gbc);

        String[] tipos = {"FUERZA", "CARDIO", "MAQUINA", "MOVILIDAD"};
        JComboBox<String> tipoBox = new JComboBox<>(tipos);
        gbc.gridx = 1;
        panel.add(tipoBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(new JLabel("Series:"), gbc);

        JSpinner seriesSpinner = new JSpinner(new SpinnerNumberModel(3, 1, 10, 1));
        gbc.gridx = 1;
        panel.add(seriesSpinner, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(new JLabel("Repeticiones:"), gbc);

        JSpinner repeticionesSpinner = new JSpinner(new SpinnerNumberModel(10, 1, 50, 1));
        gbc.gridx = 1;
        panel.add(repeticionesSpinner, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        panel.add(new JLabel("Nivel:"), gbc);

        JComboBox<String> nivelBox = new JComboBox<>(new String[]{"FACIL", "MEDIO", "DIFICIL"});
        gbc.gridx = 1;
        panel.add(nivelBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 6;
        panel.add(new JLabel("Especialización:"), gbc);

        String[] especializaciones = {"PECHO", "ESPALDA", "PIERNA", "HOMBRO", "BRAZO", "ABDOMEN", "CARDIO", "GENERAL"};
        JComboBox<String> especializacionBox = new JComboBox<>(especializaciones);
        gbc.gridx = 1;
        panel.add(especializacionBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 7;
        panel.add(new JLabel("Prioridad:"), gbc);

        JComboBox<String> prioridadBox = new JComboBox<>(new String[]{"ALTA", "MEDIA", "BAJA"});
        gbc.gridx = 1;
        panel.add(prioridadBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 8;
        panel.add(new JLabel("Restricción:"), gbc);

        String[] restricciones = {"NINGUNA", "ESPALDA", "RESPIRATORIA", "RODILLA", "HOMBRO", "CODO", "CADERA"};
        JComboBox<String> restriccionBox = new JComboBox<>(restricciones);
        gbc.gridx = 1;
        panel.add(restriccionBox, gbc);

        JButton btnAgregar = new JButton("Agregar Ejercicio");
        gbc.gridx = 0;
        gbc.gridy = 9;
        gbc.gridwidth = 2;
        panel.add(btnAgregar, gbc);

        btnAgregar.addActionListener(e -> {
            try {
                if (usuarioActivo == null) {
                    JOptionPane.showMessageDialog(this, "Por favor, inicia sesión primero.", "Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String nombre = nombreField.getText().trim();
                if (nombre.isEmpty()) {
                    throw new Exception("El nombre del ejercicio no puede estar vacío.");
                }

                Ejercicio ejercicio = new Ejercicio(
                        nombre,
                        (String) tipoBox.getSelectedItem(),
                        (int) seriesSpinner.getValue(),
                        (int) repeticionesSpinner.getValue(),
                        (String) nivelBox.getSelectedItem(),
                        (String) especializacionBox.getSelectedItem(),
                        (String) prioridadBox.getSelectedItem(),
                        (String) restriccionBox.getSelectedItem()
                );

                gestorRutinas.agregarEjercicioManual(usuarioActivo, ejercicio);
                JOptionPane.showMessageDialog(this, "Ejercicio agregado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);

                nombreField.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        return panel;
    }

    private JPanel crearPestanaCambiarMembresia() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(new Color(240, 240, 240));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Cambiar Membresia");
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titulo, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        panel.add(new JLabel("Tipo de Membresia:"), gbc);

        JComboBox<String> tipoBox = new JComboBox<>(new String[]{"GRATIS", "PREMIUM"});
        gbc.gridx = 1;
        panel.add(tipoBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Numero de tarjeta:"), gbc);

        JTextField tarjetaField = new JTextField(16);
        gbc.gridx = 1;
        panel.add(tarjetaField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(new JLabel("Codigo de seguridad:"), gbc);

        JTextField codigoField = new JTextField(3);
        gbc.gridx = 1;
        panel.add(codigoField, gbc);

        JButton btnCambiar = new JButton("Actualizar Membresia");
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        panel.add(btnCambiar, gbc);

        Runnable actualizarCamposPremium = () -> {
            boolean esPremium = "PREMIUM".equals(tipoBox.getSelectedItem());
            tarjetaField.setEnabled(esPremium);
            codigoField.setEnabled(esPremium);
            if (!esPremium) {
                tarjetaField.setText("");
                codigoField.setText("");
            }
        };

        tipoBox.addActionListener(e -> actualizarCamposPremium.run());
        actualizarCamposPremium.run();

        btnCambiar.addActionListener(e -> {
            try {
                if (usuarioActivo == null) {
                    JOptionPane.showMessageDialog(this, "Por favor, inicia sesion primero.", "Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String tipo = (String) tipoBox.getSelectedItem();
                Membresia nuevaMembresia;
                if ("PREMIUM".equals(tipo)) {
                    String tarjeta = tarjetaField.getText().trim();
                    String codigo = codigoField.getText().trim();
                    nuevaMembresia = gestorMembresias.seleccionarMembresia("PREMIUM", tarjeta, codigo);
                } else {
                    nuevaMembresia = gestorMembresias.crearMembresiaBasica();
                }

                usuarioActivo.setMembresia(nuevaMembresia);
                actualizarResumenPerfil();
                JOptionPane.showMessageDialog(this, "Membresia actualizada correctamente.", "Exito", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        return panel;
    }

    private void realizarInicioSesion(String email, String password) {
        try {
            if (email.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor completa todos los campos.", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            gestorUsuarios.iniciarSesion(email, password);
            usuarioActivo = gestorUsuarios.getUsuarioActivo();
            actualizarResumenPerfil();
            JOptionPane.showMessageDialog(this, "¡Bienvenido, " + usuarioActivo.getNombreDelUsuario() + "!", "Sesión Iniciada", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String construirResumenPerfilActual() throws Exception {
        if (usuarioActivo == null) {
            return "No hay una sesión activa.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("USUARIO ACTIVO\n");
        sb.append("Nombre: ").append(usuarioActivo.getNombreDelUsuario()).append("\n");
        sb.append("Email: ").append(usuarioActivo.getEmail()).append("\n");
        sb.append("\nDATOS FISICOS\n");

        if (usuarioActivo.getDatosFisicos() != null) {
            sb.append(usuarioActivo.getDatosFisicos().toString()).append("\n");
        } else {
            sb.append("No hay datos fisicos registrados.\n");
        }

        sb.append("\nOBJETIVO ACTUAL\n");
        sb.append(usuarioActivo.getObjetivoActual() != null ? usuarioActivo.getObjetivoActual() : "Sin objetivo asignado").append("\n");

        sb.append("\nMEMBRESIA\n");
        sb.append(usuarioActivo.getMembresia() != null ? usuarioActivo.getMembresia().toString() : "Sin membresia asignada").append("\n");

        sb.append("\nRUTINA ACTUAL\n");
        if (usuarioActivo.getRutinaActual() != null) {
            sb.append("Tipo: ").append(usuarioActivo.getRutinaActual().getTipoDeRutina()).append("\n");
            sb.append("Version: ").append(usuarioActivo.getRutinaActual().getVersionDeRutina()).append("\n");
            sb.append("Ejercicios: ").append(usuarioActivo.getRutinaActual().getEjerciciosDelDia().size()).append("\n");
            if (!usuarioActivo.getRutinaActual().getEjerciciosDelDia().isEmpty()) {
                sb.append("Nivel aplicado: ")
                        .append(usuarioActivo.getRutinaActual().getEjerciciosDelDia().get(0).getNivelDelEjercicio())
                        .append("\n");
            }
        } else {
            sb.append("No hay rutina activa.\n");
        }

        return sb.toString();
    }

    private void cerrarSesionActual() {
        try {
            if (usuarioActivo == null) {
                JOptionPane.showMessageDialog(this, "No hay una sesion activa.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            gestorUsuarios.cerrarSesion();
            usuarioActivo = null;
            actualizarResumenPerfil();
            JOptionPane.showMessageDialog(this, "Sesion cerrada correctamente.", "Sesion", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void mostrarDialogoRegistro() throws Exception {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Campos
        JTextField nombreField = new JTextField(15);
        JTextField emailField = new JTextField(15);
        JPasswordField passwordField = new JPasswordField(15);

        String[] tiposMembresia = {"GRATIS", "PREMIUM"};
        JComboBox<String> membresiaBox = new JComboBox<>(tiposMembresia);
        JTextField tarjetaField = new JTextField(16);
        JTextField codigoField = new JTextField(3);

        // Agregando campos al panel
        gbc.gridy = 0;
        panel.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 1;
        panel.add(nombreField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        panel.add(emailField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Contraseña:"), gbc);
        gbc.gridx = 1;
        panel.add(passwordField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(new JLabel("Tipo de Membresía:"), gbc);
        gbc.gridx = 1;
        panel.add(membresiaBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(new JLabel("Numero de tarjeta:"), gbc);
        gbc.gridx = 1;
        panel.add(tarjetaField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        panel.add(new JLabel("Codigo de seguridad:"), gbc);
        gbc.gridx = 1;
        panel.add(codigoField, gbc);

        Runnable actualizarCamposPremium = () -> {
            boolean esPremium = "PREMIUM".equals(membresiaBox.getSelectedItem());
            tarjetaField.setEnabled(esPremium);
            codigoField.setEnabled(esPremium);
            if (!esPremium) {
                tarjetaField.setText("");
                codigoField.setText("");
            }
        };

        membresiaBox.addActionListener(e -> actualizarCamposPremium.run());
        actualizarCamposPremium.run();

        int result = JOptionPane.showConfirmDialog(this, panel, "Registro de Nuevo Usuario", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            String nombre = nombreField.getText().trim();
            String email = emailField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();
            String tipoMembresia = (String) membresiaBox.getSelectedItem();

            if (nombre.isEmpty() || email.isEmpty() || password.isEmpty()) {
                throw new Exception("Por favor completa todos los campos requeridos.");
            }

            if (!email.contains("@")) {
                throw new Exception("El email debe contener '@'.");
            }

            DatosFisicos datosFisicos = new DatosFisicos(70.0, 170.0, "OTRO", "NINGUNA");
            ObjetivoUsuario objetivo = ObjetivoUsuario.MANTENIMIENTO;

            Membresia membresia;
            if ("GRATIS".equals(tipoMembresia)) {
                membresia = gestorMembresias.crearMembresiaBasica();
            } else {
                String tarjeta = tarjetaField.getText().trim();
                String codigo = codigoField.getText().trim();
                membresia = gestorMembresias.seleccionarMembresia("PREMIUM", tarjeta, codigo);
            }

            Usuario nuevoUsuario = new Usuario(nombre, email, password, datosFisicos, membresia, objetivo);

            String diasSeleccionados = JOptionPane.showInputDialog(this,
                    "Selecciona los días de entrenamiento separados por comas (ej: LUNES,MARTES,VIERNES):", "LUNES,MARTES,MIERCOLES,JUEVES,VIERNES");

            if (diasSeleccionados != null && !diasSeleccionados.isEmpty()) {
                String[] dias = diasSeleccionados.split(",");
                for (String dia : dias) {
                    nuevoUsuario.agregarDiaDeEntrenamientoSeleccionado(dia.trim());
                }
            }

            gestorUsuarios.registrarUsuario(nuevoUsuario);
            usuarioActivo = nuevoUsuario;
            actualizarResumenPerfil();
            JOptionPane.showMessageDialog(this, "¡Usuario registrado correctamente! Bienvenido, " + nombre + "!", "Registro Exitoso", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void mostrarRutinaDelDia() {
        try {
            if (usuarioActivo == null) {
                JOptionPane.showMessageDialog(this, "Por favor, inicia sesión primero.", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String rutina = gestorRutinas.verRutinaDelDia(usuarioActivo);
            JOptionPane.showMessageDialog(this, rutina, "Rutina del Día", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void registrarAsistencia() {
        try {
            if (usuarioActivo == null) {
                JOptionPane.showMessageDialog(this, "Por favor, inicia sesión primero.", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String[] dias = {"LUNES", "MARTES", "MIERCOLES", "JUEVES", "VIERNES", "SABADO", "DOMINGO"};
            String dia = (String) JOptionPane.showInputDialog(this, "Selecciona el día:", "Registro de Asistencia", JOptionPane.QUESTION_MESSAGE, null, dias, dias[0]);

            if (dia != null) {
                gestorRutinas.registrarAsistencia(usuarioActivo, dia);
                JOptionPane.showMessageDialog(this, "Asistencia registrada para: " + dia, "Éxito", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void registrarCumplimiento() {
        try {
            if (usuarioActivo == null) {
                JOptionPane.showMessageDialog(this, "Por favor, inicia sesión primero.", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String[] opciones = {"CUMPLIO", "NO CUMPLIO"};
            String opcion = (String) JOptionPane.showInputDialog(this, "¿Cumpliste con la rutina?", "Registro de Cumplimiento", JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

            if (opcion != null) {
                boolean cumplio = opcion.equals("CUMPLIO");
                gestorRutinas.registrarCumplimiento(usuarioActivo, cumplio);
                JOptionPane.showMessageDialog(this, "Cumplimiento registrado.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void verAsistencia() {
        try {
            if (usuarioActivo == null) {
                JOptionPane.showMessageDialog(this, "Por favor, inicia sesión primero.", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String asistencia = gestorRutinas.verAsistencia(usuarioActivo);
            JOptionPane.showMessageDialog(this, asistencia, "Resumen de Asistencia", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizarResumenPerfil() {
        if (resumenPerfilArea == null) {
            return;
        }

        try {
            resumenPerfilArea.setText(construirResumenPerfilActual());
            resumenPerfilArea.setCaretPosition(0);
        } catch (Exception ex) {
            resumenPerfilArea.setText("Error al cargar los datos: " + ex.getMessage());
        }
    }
}

