package modelo;

/**
 * Cuenta de ahorros estándar para asociados de CoopeTica R.L.
 */
public class CuentaAhorros extends Cuenta {

    private static final double TASA_INTERES_ANUAL = 0.04;

    public CuentaAhorros(String numeroCuenta, String cedulaAsociado, double saldoInicial) {
        super(numeroCuenta, cedulaAsociado, saldoInicial);
    }

    @Override
    public boolean retirar(double monto) {
        if (monto > 0 && monto <= getSaldo()) {
            setSaldo(getSaldo() - monto);
            return true;
        }
        return false;
    }

    @Override
    public String getTipoCuenta() {
        return "Cuenta de Ahorros";
    }

    public double calcularInteresAnual() {
        return getSaldo() * TASA_INTERES_ANUAL;
    }
}