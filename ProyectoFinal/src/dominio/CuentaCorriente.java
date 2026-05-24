package dominio;

public class CuentaCorriente extends CuentaBancaria {

    public CuentaCorriente(Cliente cliente, int numeroCuenta, double saldo) {

        super(cliente, numeroCuenta, saldo);
    }

    // Sobrescritura
    // La cuenta corriente genera menor beneficio
    @Override
    public double calcularBeneficio() {

        return getSaldo() * 0.02;
    }
}