package modelo;

/**
 * Cuenta corriente con límite de sobregiro autorizado para asociados de CoopeTica R.L.
 */
public class CuentaCorriente extends Cuenta {

    private double limiteSobregiro;

    public CuentaCorriente(String numeroCuenta, String cedulaAsociado, double saldoInicial, double limiteSobregiro) {
        super(numeroCuenta, cedulaAsociado, saldoInicial);
        this.limiteSobregiro = Math.max(0, limiteSobregiro);
    }

    public double getLimiteSobregiro() {
        return limiteSobregiro;
    }

    public void setLimiteSobregiro(double limiteSobregiro) {
        if (limiteSobregiro >= 0) {
            this.limiteSobregiro = limiteSobregiro;
        }
    }

    @Override
    public boolean retirar(double monto) {
        double disponible = getSaldo() + limiteSobregiro;
        if (monto > 0 && monto <= disponible) {
            setSaldo(getSaldo() - monto);
            return true;
        }
        return false;
    }

    @Override
    public String getTipoCuenta() {
        return "Cuenta Corriente";
    }
}