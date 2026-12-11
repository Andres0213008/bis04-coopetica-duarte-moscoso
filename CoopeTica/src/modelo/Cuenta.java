package modelo;

/**
 * Clase base abstracta para las cuentas de asociados en CoopeTica R.L.
 */
public abstract class Cuenta {

    private String numeroCuenta;
    private String cedulaAsociado;
    private double saldo;

    public Cuenta(String numeroCuenta, String cedulaAsociado, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.cedulaAsociado = cedulaAsociado;
        this.saldo = saldoInicial;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public String getCedulaAsociado() {
        return cedulaAsociado;
    }

    public double getSaldo() {
        return saldo;
    }

    protected void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
        }
    }

    public abstract boolean retirar(double monto);

    public abstract String getTipoCuenta();
}