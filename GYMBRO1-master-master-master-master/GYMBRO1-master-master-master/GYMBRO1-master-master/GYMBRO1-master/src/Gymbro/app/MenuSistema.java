package Gymbro.app;

import Gymbro.logica.GestorMembresias;
import Gymbro.logica.GestorRutinas;
import Gymbro.logica.GestorUsuarios;
import Gymbro.modelo.*;

import javax.swing.*;

public class MenuSistema {

    private GestorUsuarios gestorUsuarios;
    private GestorMembresias gestorMembresias;
    private GestorRutinas gestorRutinas;

    public MenuSistema() {
        gestorUsuarios = new GestorUsuarios();
        gestorMembresias = new GestorMembresias();
        gestorRutinas = new GestorRutinas();
    }

    public void iniciar() {
        boolean salir = false;

        while (!salir) {
            try {
                String opcion = pedirOpcionLista(
                        "MENU PRINCIPAL",
                        "Seleccione una opcion:",
                        new String[]{"REGISTRAR USUARIO", "INICIAR SESION", "SALIR"}
                );

                if (opcion == null || opcion.equals("SALIR")) {
                    salir = true;
                    continue;
                }

                switch (opcion) {
                    case "REGISTRAR USUARIO":
                        registrarUsuario();
                        break;
                    case "INICIAR SESION":
                        iniciarSesion();
                        break;
                    default:
                        throw new Exception("La opcion seleccionada no es valida.");
                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                        null,
                        e.getMessage(),
                        "Aviso",
                        JOptionPane.WARNING_MESSAGE
                );
            }
        }
    }

    private void registrarUsuario() {
        try {
            String nombre = pedirTexto("Ingrese el nombre del usuario:");
            if (nombre == null) return;

            if (!soloLetrasYEspacios(nombre)) {
                throw new Exception("El nombre del usuario solo debe contener letras.");
            }

            String email = pedirTexto("Ingrese el email:");
            if (email == null) return;

            if (!email.contains("@")) {
                throw new Exception("El email debe contener @.");
            }

            String contrasena = pedirTexto("Ingrese la contrasena:");
            if (contrasena == null) return;

            String genero = pedirOpcionLista(
                    "Genero",
                    "Seleccione el genero:",
                    new String[]{"MASCULINO", "FEMENINO", "OTRO"}
            );
            if (genero == null) return;

            double peso = pedirDouble("Ingrese el peso en kg:");
            double altura = pedirDouble("Ingrese la altura en cm:");

            String condicionEspecial = pedirOpcionLista(
                    "Condicion especial",
                    "Seleccione la condicion especial:",
                    new String[]{"NINGUNA", "ESPALDA", "RESPIRATORIA", "RODILLA", "HOMBRO", "CODO", "CADERA"}
            );
            if (condicionEspecial == null) return;

            ObjetivoUsuario objetivo = pedirObjetivo();
            if (objetivo == null) return;

            Membresia membresia = crearMembresiaDesdeRegistro();
            if (membresia == null) return;

            DatosFisicos datosFisicos = new DatosFisicos(peso, altura, genero, condicionEspecial);
            Usuario usuario = new Usuario(nombre, email, contrasena, datosFisicos, membresia, objetivo);

            seleccionarDiasDeEntrenamiento(usuario);
            gestorUsuarios.registrarUsuario(usuario);

            JOptionPane.showMessageDialog(
                    null,
                    "Usuario registrado correctamente.",
                    "Registro exitoso",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage(),
                    "Error en registro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void iniciarSesion() {
        try {
            String email = pedirTexto("Ingrese el email:");
            if (email == null) return;

            if (!email.contains("@")) {
                throw new Exception("El email debe contener @.");
            }

            String contrasena = pedirTexto("Ingrese la contrasena:");
            if (contrasena == null) return;

            gestorUsuarios.iniciarSesion(email, contrasena);

            JOptionPane.showMessageDialog(
                    null,
                    "Sesion iniciada correctamente.",
                    "Sesion",
                    JOptionPane.INFORMATION_MESSAGE
            );

            menuUsuario();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage(),
                    "Error de inicio de sesion",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void menuUsuario() {
        boolean volver = false;

        while (!volver) {
            try {
                Usuario usuarioActivo = gestorUsuarios.getUsuarioActivo();

                String opcion = pedirOpcionLista(
                        "MENU USUARIO",
                        "Usuario activo: " + usuarioActivo.getNombreDelUsuario() + "\nSeleccione una opcion:",
                        new String[]{
                                "VER DATOS DEL USUARIO",
                                "REGISTRAR DIA ACTUAL",
                                "VER DIAS DE ENTRENAMIENTO",
                                "GENERAR RUTINA GENERICA",
                                "CREAR RUTINA MANUAL",
                                "GENERAR RUTINA CON COACH",
                                "REVISAR RUTINA CON COACH",
                                "VER RUTINA DEL DIA",
                                "REGISTRAR CUMPLIMIENTO",
                                "VER ASISTENCIA",
                                "CAMBIAR MEMBRESIA",
                                "CERRAR SESION"
                        }
                );

                if (opcion == null || opcion.equals("CERRAR SESION")) {
                    gestorUsuarios.cerrarSesion();
                    volver = true;
                    JOptionPane.showMessageDialog(null, "Sesion cerrada correctamente.");
                    continue;
                }

                switch (opcion) {
                    case "VER DATOS DEL USUARIO":
                        mostrarDatosUsuario(usuarioActivo);
                        break;
                    case "REGISTRAR DIA ACTUAL":
                        registrarDiaActual(usuarioActivo);
                        break;
                    case "VER DIAS DE ENTRENAMIENTO":
                        verDiasDeEntrenamiento(usuarioActivo);
                        break;
                    case "GENERAR RUTINA GENERICA":
                        generarRutinaGenerica(usuarioActivo);
                        break;
                    case "CREAR RUTINA MANUAL":
                        crearRutinaManual(usuarioActivo);
                        break;
                    case "GENERAR RUTINA CON COACH":
                        generarRutinaConCoach(usuarioActivo);
                        break;
                    case "REVISAR RUTINA CON COACH":
                        revisarRutinaConCoach(usuarioActivo);
                        break;
                    case "VER RUTINA DEL DIA":
                        verRutinaDelDia(usuarioActivo);
                        break;
                    case "REGISTRAR CUMPLIMIENTO":
                        registrarCumplimiento(usuarioActivo);
                        break;
                    case "VER ASISTENCIA":
                        verAsistencia(usuarioActivo);
                        break;
                    case "CAMBIAR MEMBRESIA":
                        cambiarMembresia(usuarioActivo);
                        break;
                    default:
                        throw new Exception("La opcion seleccionada no es valida.");
                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                        null,
                        e.getMessage(),
                        "Aviso",
                        JOptionPane.WARNING_MESSAGE
                );
            }
        }
    }

    private void mostrarDatosUsuario(Usuario usuario) {
        JOptionPane.showMessageDialog(
                null,
                usuario.toString() + "\n\n" + usuario.getDatosFisicos().toString(),
                "Datos del usuario",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void registrarDiaActual(Usuario usuario) throws Exception {
        String dia = pedirOpcionLista(
                "Dia actual",
                "Seleccione el dia que va a registrar hoy:",
                new String[]{"LUNES", "MARTES", "MIERCOLES", "JUEVES", "VIERNES", "SABADO", "DOMINGO"}
        );

        if (dia == null) return;

        gestorRutinas.registrarAsistencia(usuario, dia);

        JOptionPane.showMessageDialog(
                null,
                "Se registro la asistencia del dia: " + dia,
                "Asistencia",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void verDiasDeEntrenamiento(Usuario usuario) {
        JOptionPane.showMessageDialog(
                null,
                "Dias de entrenamiento seleccionados:\n" + usuario.getDiasDeEntrenamientoSeleccionados(),
                "Dias de entrenamiento",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void generarRutinaGenerica(Usuario usuario) throws Exception {
        String nivel = pedirOpcionLista(
                "Nivel",
                "Seleccione el nivel de la rutina:",
                new String[]{"FACIL", "MEDIO", "DIFICIL"}
        );

        if (nivel == null) return;

        gestorRutinas.generarRutinaGenerica(usuario, nivel);

        JOptionPane.showMessageDialog(
                null,
                "La rutina generica se genero correctamente.",
                "Rutina",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void crearRutinaManual(Usuario usuario) throws Exception {
        if (!usuario.tieneRutinaActiva()) {
            throw new Exception("Primero debe generar una rutina base.");
        }

        String nombreDelEjercicio = pedirTexto("Ingrese el nombre del ejercicio:");
        if (nombreDelEjercicio == null) return;

        String tipoDeEjercicio = pedirOpcionLista(
                "Tipo de ejercicio",
                "Seleccione el tipo de ejercicio:",
                new String[]{"FUERZA", "CARDIO", "MAQUINA", "MOVILIDAD"}
        );
        if (tipoDeEjercicio == null) return;

        int series = pedirEntero("Ingrese la cantidad de series:");
        int repeticiones = pedirEntero("Ingrese la cantidad de repeticiones:");

        String nivelDelEjercicio = pedirOpcionLista(
                "Nivel del ejercicio",
                "Seleccione el nivel del ejercicio:",
                new String[]{"FACIL", "MEDIO", "DIFICIL"}
        );
        if (nivelDelEjercicio == null) return;

        String especializacion = pedirOpcionLista(
                "Especializacion",
                "Seleccione la especializacion:",
                new String[]{"PECHO", "ESPALDA", "PIERNA", "HOMBRO", "BRAZO", "ABDOMEN", "CARDIO", "GENERAL"}
        );
        if (especializacion == null) return;

        String prioridad = pedirOpcionLista(
                "Prioridad",
                "Seleccione la prioridad:",
                new String[]{"ALTA", "MEDIA", "BAJA"}
        );
        if (prioridad == null) return;

        String restriccion = pedirOpcionLista(
                "Restriccion",
                "Seleccione la restriccion:",
                new String[]{"NINGUNA", "ESPALDA", "RESPIRATORIA", "RODILLA", "HOMBRO", "CODO", "CADERA"}
        );
        if (restriccion == null) return;

        Ejercicio ejercicio = new Ejercicio(
                nombreDelEjercicio,
                tipoDeEjercicio,
                series,
                repeticiones,
                nivelDelEjercicio,
                especializacion,
                prioridad,
                restriccion
        );

        gestorRutinas.agregarEjercicioManual(usuario, ejercicio);

        JOptionPane.showMessageDialog(
                null,
                "El ejercicio se agrego correctamente a la rutina manual.",
                "Rutina manual",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void generarRutinaConCoach(Usuario usuario) throws Exception {
        String nivel = pedirOpcionLista(
                "Nivel con coach",
                "Seleccione el nivel para la rutina con coach:",
                new String[]{"FACIL", "MEDIO", "DIFICIL"}
        );

        if (nivel == null) return;

        gestorRutinas.generarRutinaConCoach(usuario, nivel);

        JOptionPane.showMessageDialog(
                null,
                "La rutina con coach se genero correctamente.",
                "Coach",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void revisarRutinaConCoach(Usuario usuario) throws Exception {
        gestorRutinas.revisarRutinaConCoach(usuario);

        JOptionPane.showMessageDialog(
                null,
                "La rutina fue revisada por el coach.",
                "Coach",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void verRutinaDelDia(Usuario usuario) throws Exception {
        String mensaje = gestorRutinas.verRutinaDelDia(usuario);

        JOptionPane.showMessageDialog(
                null,
                mensaje,
                "Rutina del dia",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void registrarCumplimiento(Usuario usuario) throws Exception {
        String opcion = pedirOpcionLista(
                "Cumplimiento",
                "Seleccione el resultado del dia:",
                new String[]{"CUMPLIO", "NO CUMPLIO"}
        );

        if (opcion == null) return;

        boolean cumplio = opcion.equals("CUMPLIO");
        gestorRutinas.registrarCumplimiento(usuario, cumplio);

        JOptionPane.showMessageDialog(
                null,
                "El cumplimiento del dia se registro correctamente.",
                "Cumplimiento",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void verAsistencia(Usuario usuario) throws Exception {
        String resumen = gestorRutinas.verAsistencia(usuario);

        JOptionPane.showMessageDialog(
                null,
                resumen,
                "Asistencia",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void cambiarMembresia(Usuario usuario) throws Exception {
        Membresia nuevaMembresia = crearMembresiaDesdeRegistro();
        if (nuevaMembresia == null) return;

        usuario.setMembresia(nuevaMembresia);

        JOptionPane.showMessageDialog(
                null,
                "La membresia fue actualizada correctamente.",
                "Membresia",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void seleccionarDiasDeEntrenamiento(Usuario usuario) throws Exception {
        String[] diasDisponibles = {"LUNES", "MARTES", "MIERCOLES", "JUEVES", "VIERNES", "SABADO", "DOMINGO"};

        Object[] diasSeleccionados = (Object[]) JOptionPane.showInputDialog(
                null,
                "Seleccione los dias de entrenamiento (use Ctrl para seleccionar multiples):",
                "Dias de entrenamiento",
                JOptionPane.QUESTION_MESSAGE,
                null,
                diasDisponibles,
                diasDisponibles[0]
        );

        if (diasSeleccionados != null && diasSeleccionados.length > 0) {
            for (Object dia : diasSeleccionados) {
                usuario.agregarDiaDeEntrenamientoSeleccionado(dia.toString());
            }

            JOptionPane.showMessageDialog(
                    null,
                    "Dias de entrenamiento seleccionados correctamente.",
                    "Confirmación",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } else {
            throw new Exception("Debe seleccionar al menos un dia de entrenamiento.");
        }
    }

    private String pedirTexto(String mensaje) {
        String texto = JOptionPane.showInputDialog(null, mensaje);

        if (texto == null) {
            return null;
        }

        texto = texto.trim();

        if (texto.isEmpty()) {
            throw new IllegalArgumentException("No puede dejar el campo vacio.");
        }

        return texto;
    }

    private int pedirEntero(String mensaje) {
        String texto = JOptionPane.showInputDialog(null, mensaje);

        if (texto == null) {
            throw new IllegalArgumentException("Operacion cancelada por el usuario.");
        }

        if (!soloNumeros(texto.trim())) {
            throw new IllegalArgumentException("Debe ingresar solo numeros.");
        }

        return Integer.parseInt(texto.trim());
    }

    private double pedirDouble(String mensaje) {
        String texto = JOptionPane.showInputDialog(null, mensaje);

        if (texto == null) {
            throw new IllegalArgumentException("Operacion cancelada por el usuario.");
        }

        try {
            return Double.parseDouble(texto.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Debe ingresar un numero valido.");
        }
    }

    private String pedirOpcionLista(String titulo, String mensaje, String[] opciones) {
        Object seleccion = JOptionPane.showInputDialog(
                null,
                mensaje,
                titulo,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]
        );

        if (seleccion == null) {
            return null;
        }

        return seleccion.toString();
    }

    private ObjetivoUsuario pedirObjetivo() {
        Object seleccion = JOptionPane.showInputDialog(
                null,
                "Seleccione el objetivo actual:",
                "Objetivo",
                JOptionPane.QUESTION_MESSAGE,
                null,
                ObjetivoUsuario.values(),
                ObjetivoUsuario.values()[0]
        );

        if (seleccion == null) {
            return null;
        }

        return (ObjetivoUsuario) seleccion;
    }

    private Membresia crearMembresiaDesdeRegistro() throws Exception {
        String tipoMembresia = pedirOpcionLista(
                "Membresia",
                "Seleccione el tipo de membresia:",
                new String[]{"GRATIS", "PREMIUM"}
        );

        if (tipoMembresia == null) {
            return null;
        }

        if (tipoMembresia.equals("GRATIS")) {
            return gestorMembresias.crearMembresiaBasica();
        }

        String numeroTarjeta = pedirTexto("Ingrese el numero de tarjeta:");
        if (numeroTarjeta == null) {
            return null;
        }

        if (!soloNumeros(numeroTarjeta)) {
            throw new Exception("El numero de tarjeta solo debe contener numeros.");
        }

        String codigoSeguridad = pedirTexto("Ingrese el codigo de seguridad:");
        if (codigoSeguridad == null) {
            return null;
        }

        if (!soloNumeros(codigoSeguridad)) {
            throw new Exception("El codigo de seguridad solo debe contener numeros.");
        }

        return gestorMembresias.seleccionarMembresia(tipoMembresia, numeroTarjeta, codigoSeguridad);
    }

    private boolean soloNumeros(String texto) {
        for (int i = 0; i < texto.length(); i++) {
            if (!Character.isDigit(texto.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private boolean soloLetrasYEspacios(String texto) {
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (!Character.isLetter(c) && c != ' ') {
                return false;
            }
        }
        return true;
    }
}