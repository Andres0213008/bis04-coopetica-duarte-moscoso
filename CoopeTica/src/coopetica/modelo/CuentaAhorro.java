
package coopetica.modelo;

public class CuentaAhorro extends Cuenta {

    public CuentaAhorro(String numeroCuenta,
                        String cedulaAsociado,
                        double saldoInicial) {

        super(numeroCuenta, cedulaAsociado, saldoInicial);
    }

    @Override
    public void retirar(double monto) {

        if (monto <= 0) {
            throw new IllegalArgumentException(
                "El retiro debe ser mayor que cero."
            );
        }

        if (monto > getSaldo()) {
            throw new IllegalArgumentException(
                "No hay saldo suficiente."
            );
        }

        setSaldo(getSaldo() - monto);
    }

    @Override
    public String getTipoCuenta() {
        return "Ahorro";
    }
}
