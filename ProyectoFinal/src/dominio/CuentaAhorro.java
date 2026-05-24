package dominio;

public class CuentaAhorro extends CuentaBancaria {

    public CuentaAhorro(Cliente cliente, int numeroCuenta, double saldo) {

        super(cliente, numeroCuenta, saldo);
    }

    // Sobrescritura
    // La cuenta de ahorro genera más beneficio
    @Override
    public double calcularBeneficio() {

        return getSaldo() * 0.05;
    }
}