package vista;

import estrategia.InteresPreferencial;
import estrategia.InteresSimple;
import estrategia.PoliticaInteres;
import java.util.Scanner;
import modelo.Cuenta;
import modelo.CuentaAhorros;
import modelo.CuentaCorriente;
import modelo.Prestamo;
import servicio.GestorCuentasPrestamos;

/**
 * Interfaz de consola para operar el módulo de cuentas y préstamos de CoopeTica R.L.
 */
public class MenuCuentasPrestamos {

    private final GestorCuentasPrestamos gestor;
    private final Scanner scanner;

    public MenuCuentasPrestamos(GestorCuentasPrestamos gestor) {
        this.gestor = gestor;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");
            procesarOpcion(opcion);
        } while (opcion != 0);
    }

    private void mostrarMenu() {
        System.out.println("\n=== COOPETICA R.L. - CUENTAS Y PRÉSTAMOS ===");
        System.out.println("1. Crear Cuenta de Ahorros");
        System.out.println("2. Crear Cuenta Corriente");
        System.out.println("3. Depositar");
        System.out.println("4. Retirar");
        System.out.println("5. Transferir entre cuentas");
        System.out.println("6. Registrar Préstamo");
        System.out.println("7. Abonar a Préstamo");
        System.out.println("8. Listar Cuentas y Préstamos");
        System.out.println("0. Salir");
    }

    private void procesarOpcion(int opcion) {
        switch (opcion) {
            case 1 -> crearCuentaAhorros();
            case 2 -> crearCuentaCorriente();
            case 3 -> realizarDeposito();
            case 4 -> realizarRetiro();
            case 5 -> realizarTransferencia();
            case 6 -> registrarPrestamo();
            case 7 -> abonarPrestamo();
            case 8 -> listarTodo();
            case 0 -> System.out.println("Saliendo del módulo...");
            default -> System.out.println("Opción inválida.");
        }
    }

    private void crearCuentaAhorros() {
        String num = leerTexto("Número de cuenta: ");
        String cedula = leerTexto("Cédula del asociado: ");
        double saldo = leerDecimal("Saldo inicial: ");
        gestor.registrarCuenta(new CuentaAhorros(num, cedula, saldo));
        System.out.println("Cuenta de ahorros registrada.");
    }

    private void crearCuentaCorriente() {
        String num = leerTexto("Número de cuenta: ");
        String cedula = leerTexto("Cédula del asociado: ");
        double saldo = leerDecimal("Saldo inicial: ");
        double sobregiro = leerDecimal("Límite de sobregiro: ");
        gestor.registrarCuenta(new CuentaCorriente(num, cedula, saldo, sobregiro));
        System.out.println("Cuenta corriente registrada.");
    }

    private void realizarDeposito() {
        String num = leerTexto("Número de cuenta: ");
        double monto = leerDecimal("Monto a depositar: ");
        System.out.println(gestor.depositar(num, monto) ? "Depósito exitoso." : "No se pudo realizar el depósito.");
    }

    private void realizarRetiro() {
        String num = leerTexto("Número de cuenta: ");
        double monto = leerDecimal("Monto a retirar: ");
        System.out.println(gestor.retirar(num, monto) ? "Retiro exitoso." : "Fondos insuficientes o cuenta inválida.");
    }

    private void realizarTransferencia() {
        String origen = leerTexto("Cuenta origen: ");
        String destino = leerTexto("Cuenta destino: ");
        double monto = leerDecimal("Monto a transferir: ");
        System.out.println(gestor.transferir(origen, destino, monto) ? "Transferencia exitosa." : "No se pudo completar la transferencia.");
    }

    private void registrarPrestamo() {
        String codigo = leerTexto("Código de préstamo: ");
        String cedula = leerTexto("Cédula del asociado: ");
        double monto = leerDecimal("Monto principal: ");
        int plazo = leerEntero("Plazo en meses: ");
        int tipoPol = leerEntero("Política (1 = Estándar 1.5%, 2 = Preferencial 0.8%): ");
        PoliticaInteres politica = (tipoPol == 2) ? new InteresPreferencial() : new InteresSimple();

        Prestamo prestamo = new Prestamo(codigo, cedula, monto, plazo, politica);
        gestor.registrarPrestamo(prestamo);
        System.out.printf("Préstamo registrado. Total a pagar: %.2f | Cuota mensual: %.2f%n",
                prestamo.calcularMontoTotal(), prestamo.calcularCuotaMensual());
    }

    private void abonarPrestamo() {
        String codigo = leerTexto("Código de préstamo: ");
        double monto = leerDecimal("Monto del abono: ");
        System.out.println(gestor.abonarPrestamo(codigo, monto) ? "Abono aplicado." : "No se pudo aplicar el abono.");
    }

    private void listarTodo() {
        System.out.println("\n--- Cuentas ---");
        for (Cuenta c : gestor.listarCuentas()) {
            System.out.printf("%s | %s | Asociado: %s | Saldo: %.2f%n",
                    c.getNumeroCuenta(), c.getTipoCuenta(), c.getCedulaAsociado(), c.getSaldo());
        }
        System.out.println("\n--- Préstamos ---");
        for (Prestamo p : gestor.listarPrestamos()) {
            System.out.printf("%s | Asociado: %s | Política: %s | Saldo pendiente: %.2f%n",
                    p.getCodigoPrestamo(), p.getCedulaAsociado(),
                    p.getPoliticaInteres().getNombrePolitica(), p.getSaldoPendiente());
        }
    }

    private String leerTexto(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int leerEntero(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número entero válido.");
            }
        }
    }

    private double leerDecimal(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un monto numérico válido.");
            }
        }
    }

    public static void main(String[] args) {
        new MenuCuentasPrestamos(new GestorCuentasPrestamos()).iniciar();
    }
}