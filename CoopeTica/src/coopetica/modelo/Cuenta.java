
package coopetica.modelo;

public abstract class Cuenta {

    private String numeroCuenta;
    private String cedulaAsociado;
    private double saldo;

    public Cuenta(String numeroCuenta,
                  String cedulaAsociado,
                  double saldoInicial) {

        if (numeroCuenta == null || numeroCuenta.trim().isEmpty()) {
            throw new IllegalArgumentException("Número de cuenta inválido.");
        }

        if (cedulaAsociado == null || cedulaAsociado.trim().isEmpty()) {
            throw new IllegalArgumentException("Cédula inválida.");
        }

        if (saldoInicial < 0) {
            throw new IllegalArgumentException("El saldo no puede ser negativo.");
        }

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

        if (monto <= 0) {
            throw new IllegalArgumentException("El depósito debe ser positivo.");
        }

        saldo += monto;
    }

    public abstract void retirar(double monto);

    public abstract String getTipoCuenta();
}
