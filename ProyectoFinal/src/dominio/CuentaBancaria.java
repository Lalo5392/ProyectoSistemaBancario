package dominio;

public class CuentaBancaria {

    // Atributos privados
    private Cliente cliente;
    private int numeroCuenta;
    private double saldo;

    // Constructor
    public CuentaBancaria(Cliente cliente, int numeroCuenta, double saldo) {

        setCliente(cliente);
        setNumeroCuenta(numeroCuenta);
        setSaldo(saldo);
    }

    // Getter cliente
    public Cliente getCliente() {
        return cliente;
    }

    // Setter cliente
    public void setCliente(Cliente cliente) {

        if (cliente != null) {

            this.cliente = cliente;
        }
    }

    // Getter número de cuenta
    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    // Setter número de cuenta
    public void setNumeroCuenta(int numeroCuenta) {

        if (numeroCuenta > 0) {

            this.numeroCuenta = numeroCuenta;
        }
    }

    // Getter saldo
    public double getSaldo() {
        return saldo;
    }

    // Setter saldo
    public void setSaldo(double saldo) {

        if (saldo >= 0) {

            this.saldo = saldo;
        }
    }

    // ================= POLIMORFISMO ESTÁTICO =================

    // Método depositar normal
    public void depositar(double monto) {

        if (monto > 0) {

            saldo += monto;
        }
    }

    // Método sobrecargado
    // Permite depositar con un bono adicional
    public void depositar(double monto, double bono) {

        if (monto > 0 && bono >= 0) {

            saldo += monto + bono;
        }
    }

    // ================= POLIMORFISMO DINÁMICO =================

    // Método general que será sobrescrito
    public double calcularBeneficio() {

        return saldo * 0.01;
    }

    // Método retirar
    public boolean retirar(double monto) {

        if (monto > 0 && monto <= saldo) {

            saldo -= monto;

            return true;
        }

        return false;
    }
}