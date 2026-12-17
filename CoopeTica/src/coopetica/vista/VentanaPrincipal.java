
package coopetica.vista;

import coopetica.modelo.Asociado;
import coopetica.modelo.Sucursal;
import coopetica.modelo.Aporte;
import coopetica.modelo.Cuenta;
import coopetica.modelo.CuentaAhorro;
import coopetica.modelo.CuentaCorriente;
import coopetica.modelo.Prestamo;
import coopetica.modelo.Cuota;

import coopetica.estrategia.InteresFijo;

import coopetica.servicio.GestorAsociados;
import coopetica.servicio.GestorSucursales;
import coopetica.servicio.GestorAportes;
import coopetica.servicio.GeneradorReportes;
import coopetica.servicio.GestorCuentas;
import coopetica.servicio.GestorPrestamos;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private final Color AZUL = new Color(24, 48, 85);
    private final Color FONDO = new Color(240, 243, 248);

    private final GestorSucursales gestorSucursales;
    private final GestorAsociados gestorAsociados;
    private final GestorAportes gestorAportes;
    private final GeneradorReportes generadorReportes;
    private final GestorCuentas gestorCuentas;
    private final GestorPrestamos gestorPrestamos;

    public VentanaPrincipal() {

        gestorSucursales = new GestorSucursales();
        gestorAsociados = new GestorAsociados();
        gestorAportes = new GestorAportes();
        gestorCuentas = new GestorCuentas();
        gestorPrestamos = new GestorPrestamos();

        generadorReportes = new GeneradorReportes(
            gestorAsociados,
            gestorSucursales,
            gestorAportes
        );

        setTitle("CoopeTica R.L. - Sistema de Gestión");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        crearInterfaz();
    }

    private void crearInterfaz() {

        JPanel encabezado = new JPanel(new GridLayout(2, 1));
        encabezado.setBackground(AZUL);
        encabezado.setBorder(
            BorderFactory.createEmptyBorder(20, 30, 20, 30)
        );

        JLabel titulo = new JLabel("COOPETICA R.L.");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 28));

        JLabel subtitulo = new JLabel(
            "Sistema de Gestión Cooperativa"
        );
        subtitulo.setForeground(Color.WHITE);
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 16));

        encabezado.add(titulo);
        encabezado.add(subtitulo);

        add(encabezado, BorderLayout.NORTH);

        JPanel contenido = new JPanel(new BorderLayout(15, 20));
        contenido.setBackground(FONDO);
        contenido.setBorder(
            BorderFactory.createEmptyBorder(30, 35, 30, 35)
        );

        JLabel bienvenida = new JLabel("Menú principal");
        bienvenida.setFont(new Font("Arial", Font.BOLD, 24));
        bienvenida.setForeground(AZUL);

        JPanel botones = new JPanel(new GridLayout(3, 2, 15, 15));
        botones.setBackground(FONDO);

        agregarBoton(botones, "Sucursales", this::abrirSucursales);
        agregarBoton(botones, "Asociados", this::abrirAsociados);
        agregarBoton(botones, "Aportes", this::abrirAportes);
        agregarBoton(botones, "Cuentas", this::abrirCuentas);
        agregarBoton(botones, "Préstamos", this::abrirPrestamos);
        agregarBoton(botones, "Reportes", this::abrirReportes);

        contenido.add(bienvenida, BorderLayout.NORTH);
        contenido.add(botones, BorderLayout.CENTER);

        add(contenido, BorderLayout.CENTER);

        JLabel pie = new JLabel(
            "CoopeTica R.L. | Sistema de gestión",
            SwingConstants.CENTER
        );

        add(pie, BorderLayout.SOUTH);
    }

    private void agregarBoton(
        JPanel panel,
        String nombre,
        Runnable accion
    ) {

        JButton boton = new JButton(nombre);

        boton.setFont(new Font("Arial", Font.BOLD, 18));
        boton.setBackground(Color.WHITE);
        boton.setForeground(AZUL);
        boton.setFocusPainted(false);

        boton.addActionListener(e -> accion.run());

        panel.add(boton);
    }

    // ---------------- SUCURSALES ----------------

    private void abrirSucursales() {

        String[] opciones = {
            "Registrar sucursal",
            "Buscar sucursal",
            "Listar sucursales"
        };

        int opcion = JOptionPane.showOptionDialog(
            this, "Seleccione una operación",
            "Gestión de sucursales",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            null, opciones, opciones[0]
        );

        try {

            if (opcion == 0) {

                String codigo = pedirTexto("Código:");
                if (codigo == null) return;

                String nombre = pedirTexto("Nombre:");
                if (nombre == null) return;

                String direccion = pedirTexto("Dirección:");
                if (direccion == null) return;

                Sucursal sucursal = new Sucursal(
                    codigo, nombre, direccion
                );

                gestorSucursales.registrarSucursal(sucursal);
                mostrar("Sucursal registrada correctamente.");

            } else if (opcion == 1) {

                String codigo = pedirTexto("Código de sucursal:");
                if (codigo == null) return;

                Sucursal sucursal =
                    gestorSucursales.buscarPorCodigo(codigo);

                if (sucursal == null) {
                    mostrar("Sucursal no encontrada.");
                } else {
                    mostrar(
                        "Código: " + sucursal.getCodigo()
                        + "\nNombre: " + sucursal.getNombre()
                        + "\nDirección: " + sucursal.getDireccion()
                    );
                }

            } else if (opcion == 2) {

                StringBuilder texto = new StringBuilder();

                for (Sucursal s : gestorSucursales.listarSucursales()) {
                    texto.append("Código: ").append(s.getCodigo())
                        .append("\nNombre: ").append(s.getNombre())
                        .append("\nDirección: ").append(s.getDireccion())
                        .append("\n--------------------\n");
                }

                mostrar(texto.length() == 0
                    ? "No hay sucursales registradas."
                    : texto.toString());
            }

        } catch (IllegalArgumentException ex) {
            mostrarError(ex.getMessage());
        }
    }

    // ---------------- ASOCIADOS ----------------

    private void abrirAsociados() {

        String[] opciones = {
            "Registrar asociado",
            "Buscar asociado",
            "Listar asociados"
        };

        int opcion = JOptionPane.showOptionDialog(
            this, "Seleccione una operación",
            "Gestión de asociados",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            null, opciones, opciones[0]
        );

        try {

            if (opcion == 0) {

                String cedula = pedirTexto("Cédula:");
                if (cedula == null) return;

                String numero = pedirTexto("Número de asociado:");
                if (numero == null) return;

                String nombre = pedirTexto("Nombre completo:");
                if (nombre == null) return;

                String telefono = pedirTexto("Teléfono:");
                if (telefono == null) return;

                String correo = pedirTexto("Correo:");
                if (correo == null) return;

                String codigoSucursal =
                    pedirTexto("Código de sucursal:");

                if (codigoSucursal == null) return;

                Sucursal sucursal =
                    gestorSucursales.buscarPorCodigo(codigoSucursal);

                if (sucursal == null) {
                    mostrarError("Primero debe registrar esa sucursal.");
                    return;
                }

                Asociado asociado = new Asociado(
                    cedula, numero, nombre, telefono, correo, sucursal
                );

                gestorAsociados.registrarAsociado(asociado);
                mostrar("Asociado registrado correctamente.");

            } else if (opcion == 1) {

                String cedula = pedirTexto("Cédula del asociado:");
                if (cedula == null) return;

                Asociado asociado =
                    gestorAsociados.buscarPorCedula(cedula);

                if (asociado == null) {
                    mostrar("Asociado no encontrado.");
                } else {
                    mostrar(
                        "Nombre: " + asociado.getNombre()
                        + "\nCédula: " + asociado.getCedula()
                        + "\nNúmero: " + asociado.getNumeroAsociado()
                        + "\nTeléfono: " + asociado.getTelefono()
                        + "\nCorreo: " + asociado.getCorreo()
                        + "\nSucursal: " + asociado.getSucursal().getNombre()
                    );
                }

            } else if (opcion == 2) {

                StringBuilder texto = new StringBuilder();

                for (Asociado a : gestorAsociados.listarAsociados()) {
                    texto.append("Nombre: ").append(a.getNombre())
                        .append("\nCédula: ").append(a.getCedula())
                        .append("\nNúmero: ").append(a.getNumeroAsociado())
                        .append("\nSucursal: ")
                        .append(a.getSucursal().getNombre())
                        .append("\n--------------------\n");
                }

                mostrar(texto.length() == 0
                    ? "No hay asociados registrados."
                    : texto.toString());
            }

        } catch (IllegalArgumentException ex) {
            mostrarError(ex.getMessage());
        }
    }

    // ---------------- APORTES ----------------

    private void abrirAportes() {

        String[] opciones = {
            "Realizar depósito",
            "Realizar retiro",
            "Consultar saldo",
            "Ver movimientos"
        };

        int opcion = JOptionPane.showOptionDialog(
            this, "Seleccione una operación",
            "Gestión de aportes",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            null, opciones, opciones[0]
        );

        try {

            if (opcion == 0 || opcion == 1 || opcion == 2) {

                String cedula = pedirTexto("Cédula del asociado:");
                if (cedula == null) return;

                Asociado asociado =
                    gestorAsociados.buscarPorCedula(cedula);

                if (asociado == null) {
                    mostrarError("El asociado no existe.");
                    return;
                }

                if (opcion == 0 || opcion == 1) {

                    double monto = pedirMonto("Monto:");
                    if (monto <= 0) return;

                    if (opcion == 0) {
                        gestorAportes.depositar(asociado, monto);
                        mostrar("Depósito realizado correctamente.");
                    } else {
                        gestorAportes.retirar(asociado, monto);
                        mostrar("Retiro realizado correctamente.");
                    }

                } else {

                    double saldo = gestorAportes.consultarSaldo(asociado);

                    mostrar(
                        "Asociado: " + asociado.getNombre()
                        + "\nSaldo actual: " + String.format("%.2f", saldo)
                    );
                }

            } else if (opcion == 3) {

                StringBuilder texto = new StringBuilder();

                for (Aporte aporte : gestorAportes.listarMovimientos()) {
                    texto.append("Código: ").append(aporte.getCodigo())
                        .append("\nAsociado: ")
                        .append(aporte.getAsociado().getNombre())
                        .append("\nMonto: ").append(aporte.getMonto())
                        .append("\nFecha: ").append(aporte.getFecha())
                        .append("\n--------------------\n");
                }

                mostrar(texto.length() == 0
                    ? "No hay movimientos registrados."
                    : texto.toString());
            }

        } catch (IllegalArgumentException ex) {
            mostrarError(ex.getMessage());
        }
    }

    // ---------------- CUENTAS ----------------

    private void abrirCuentas() {

        String[] opciones = {
            "Registrar cuenta",
            "Consultar cuenta",
            "Listar cuentas",
            "Depositar",
            "Retirar"
        };

        int opcion = JOptionPane.showOptionDialog(
            this, "Seleccione una operación",
            "Gestión de cuentas",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            null, opciones, opciones[0]
        );

        try {

            if (opcion == 0) {

                String cedula = pedirTexto("Cédula del asociado:");
                if (cedula == null) return;

                Asociado asociado =
                    gestorAsociados.buscarPorCedula(cedula);

                if (asociado == null) {
                    mostrarError("Debe registrar primero al asociado.");
                    return;
                }

                String numero = pedirTexto("Número de cuenta:");
                if (numero == null) return;

                String[] tipos = {"Ahorro", "Corriente"};

                int tipo = JOptionPane.showOptionDialog(
                    this, "Seleccione el tipo de cuenta",
                    "Tipo de cuenta",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null, tipos, tipos[0]
                );

                if (tipo == -1) return;

                double saldo = pedirMonto("Saldo inicial:");
                if (saldo < 0) return;

                Cuenta cuenta;

                if (tipo == 0) {
                    cuenta = new CuentaAhorro(numero, cedula, saldo);
                } else {
                    cuenta = new CuentaCorriente(numero, cedula, saldo);
                }

                gestorCuentas.registrarCuenta(cuenta);
                mostrar("Cuenta registrada correctamente.");

            } else if (opcion == 1) {

                String numero = pedirTexto("Número de cuenta:");
                if (numero == null) return;

                Cuenta cuenta = gestorCuentas.buscarPorNumero(numero);

                if (cuenta == null) {
                    mostrar("Cuenta no encontrada.");
                } else {
                    mostrar(
                        "Número: " + cuenta.getNumeroCuenta()
                        + "\nAsociado: " + cuenta.getCedulaAsociado()
                        + "\nTipo: " + cuenta.getTipoCuenta()
                        + "\nSaldo: " + String.format("%.2f", cuenta.getSaldo())
                    );
                }

            } else if (opcion == 2) {

                StringBuilder texto = new StringBuilder();

                for (Cuenta cuenta : gestorCuentas.listarCuentas()) {
                    texto.append("Número: ").append(cuenta.getNumeroCuenta())
                        .append("\nCédula: ").append(cuenta.getCedulaAsociado())
                        .append("\nTipo: ").append(cuenta.getTipoCuenta())
                        .append("\nSaldo: ").append(cuenta.getSaldo())
                        .append("\n--------------------\n");
                }

                mostrar(texto.length() == 0
                    ? "No hay cuentas registradas."
                    : texto.toString());

            } else if (opcion == 3 || opcion == 4) {

                String numero = pedirTexto("Número de cuenta:");
                if (numero == null) return;

                double monto = pedirMonto("Monto:");
                if (monto <= 0) return;

                if (opcion == 3) {
                    gestorCuentas.depositar(numero, monto);
                    mostrar("Depósito realizado correctamente.");
                } else {
                    gestorCuentas.retirar(numero, monto);
                    mostrar("Retiro realizado correctamente.");
                }
            }

        } catch (IllegalArgumentException | IllegalStateException ex) {
            mostrarError(ex.getMessage());
        }
    }

    // ---------------- PRÉSTAMOS ----------------

    private void abrirPrestamos() {

        String[] opciones = {
            "Registrar préstamo",
            "Consultar préstamo",
            "Listar préstamos",
            "Registrar pago de cuota",
            "Anular préstamo"
        };

        int opcion = JOptionPane.showOptionDialog(
            this, "Seleccione una operación",
            "Gestión de préstamos",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            null, opciones, opciones[0]
        );

        try {

            if (opcion == 0) {

                String cedula = pedirTexto("Cédula del asociado:");
                if (cedula == null) return;

                Asociado asociado =
                    gestorAsociados.buscarPorCedula(cedula);

                if (asociado == null) {
                    mostrarError("El asociado no está registrado.");
                    return;
                }

                String codigo = pedirTexto("Código del préstamo:");
                if (codigo == null) return;

                double monto = pedirMonto("Monto del préstamo:");
                if (monto <= 0) return;

                int plazo = pedirEntero("Plazo en meses:");
                if (plazo <= 0) return;

                double tasa = pedirMonto(
                    "Tasa de interés mensual en porcentaje:"
                );
                if (tasa < 0) return;

                InteresFijo politica = new InteresFijo(tasa);

                Prestamo prestamo = new Prestamo(
                    codigo, cedula, monto, plazo, politica
                );

                gestorPrestamos.registrarPrestamo(prestamo);

                mostrar(
                    "Préstamo registrado correctamente."
                    + "\nTotal por pagar: "
                    + String.format("%.2f", prestamo.calcularMontoTotal())
                    + "\nCantidad de cuotas: " + plazo
                );

            } else if (opcion == 1) {

                String codigo = pedirTexto("Código del préstamo:");
                if (codigo == null) return;

                Prestamo prestamo =
                    gestorPrestamos.buscarPorCodigo(codigo);

                if (prestamo == null) {
                    mostrar("Préstamo no encontrado.");
                } else {
                    mostrar(
                        "Código: " + prestamo.getCodigoPrestamo()
                        + "\nCédula: " + prestamo.getCedulaAsociado()
                        + "\nMonto inicial: " + prestamo.getMontoPrincipal()
                        + "\nPlazo: " + prestamo.getPlazoMeses() + " meses"
                        + "\nSaldo pendiente: "
                        + String.format("%.2f", prestamo.getSaldoPendiente())
                        + "\nEstado: "
                        + (prestamo.isActivo() ? "ACTIVO" : "FINALIZADO/ANULADO")
                    );
                }

            } else if (opcion == 2) {

                StringBuilder texto = new StringBuilder();

                for (Prestamo prestamo : gestorPrestamos.listarPrestamos()) {
                    texto.append("Código: ")
                        .append(prestamo.getCodigoPrestamo())
                        .append("\nCédula: ")
                        .append(prestamo.getCedulaAsociado())
                        .append("\nSaldo pendiente: ")
                        .append(prestamo.getSaldoPendiente())
                        .append("\nEstado: ")
                        .append(prestamo.isActivo() ? "ACTIVO" : "FINALIZADO/ANULADO")
                        .append("\n--------------------\n");
                }

                mostrar(texto.length() == 0
                    ? "No hay préstamos registrados."
                    : texto.toString());

            } else if (opcion == 3) {

                String codigo = pedirTexto("Código del préstamo:");
                if (codigo == null) return;

                Prestamo prestamo =
                    gestorPrestamos.buscarPorCodigo(codigo);

                if (prestamo == null) {
                    mostrarError("Préstamo no encontrado.");
                    return;
                }

                StringBuilder texto = new StringBuilder();

                for (Cuota cuota : prestamo.getCuotas()) {
                    texto.append(cuota.toString()).append("\n");
                }

                if (texto.length() == 0) {
                    mostrar("Este préstamo no tiene cuotas.");
                    return;
                }

                mostrar(texto.toString());

                int numero = pedirEntero("Número de cuota que desea pagar:");
                if (numero <= 0) return;

                gestorPrestamos.registrarPago(codigo, numero);

                mostrar("Pago registrado correctamente.");

            } else if (opcion == 4) {

                String codigo = pedirTexto("Código del préstamo:");
                if (codigo == null) return;

                gestorPrestamos.anularPrestamo(codigo);

                mostrar("Préstamo anulado correctamente.");
            }

        } catch (IllegalArgumentException | IllegalStateException ex) {
            mostrarError(ex.getMessage());
        }
    }

    // ---------------- REPORTES ----------------

    private void abrirReportes() {

        String reporte =
            generadorReportes.generarReporteAsociadosPorSucursal();

        JTextArea area = new JTextArea(reporte);
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(550, 400));

        JOptionPane.showMessageDialog(
            this, scroll, "Reporte de asociados",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    // ---------------- UTILIDADES ----------------

    private String pedirTexto(String mensaje) {

        String texto = JOptionPane.showInputDialog(this, mensaje);

        if (texto == null) return null;

        texto = texto.trim();

        if (texto.isEmpty()) {
            mostrarError("Este campo es obligatorio.");
            return null;
        }

        return texto;
    }

    private double pedirMonto(String mensaje) {

        String texto = pedirTexto(mensaje);
        if (texto == null) return -1;

        try {
            return Double.parseDouble(texto.replace(",", "."));
        } catch (NumberFormatException ex) {
            mostrarError("Debe ingresar un número válido.");
            return -1;
        }
    }

    private int pedirEntero(String mensaje) {

        String texto = pedirTexto(mensaje);
        if (texto == null) return -1;

        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException ex) {
            mostrarError("Debe ingresar un número entero válido.");
            return -1;
        }
    }

    private void mostrar(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(
            this, mensaje, "Error", JOptionPane.ERROR_MESSAGE
        );
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new VentanaPrincipal().setVisible(true);
        });
    }
}
