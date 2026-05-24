package presentacion;

import dominio.Cliente;
import dominio.CuentaAhorro;
import dominio.CuentaBancaria;
import dominio.CuentaCorriente;

import java.util.Scanner;

public class SistemaBancarioPro {

    static Scanner sc = new Scanner(System.in);

    static CuentaBancaria cuenta = null;

    public static void main(String[] args) {

        int opcion;

        do {
            encabezado("Inicio > Menú Principal");
            menuPrincipal();

            opcion = leerEntero("Seleccione una opción: ", 0, 5);

            if (opcion == -1) continue;

switch (opcion) {

    case 1:
        registrarCuenta();
        break;

    case 2:
        consultarSaldo();
        break;

    case 3:
        depositar();
        break;

    case 4:
        retirar();
        break;

    case 5:
        generarReporte();
        break;

    case 0:
        mensaje("INFO", "Saliendo del sistema...");
        break;
}

        } while (opcion != 0);
    }

    // ================= ENCABEZADO =================
    public static void encabezado(String ruta) {
        limpiarPantalla();
        System.out.println("════════════════════════════════════");
        System.out.println("        SISTEMA BANCARIO");
        System.out.println(ruta);
        System.out.println("════════════════════════════════════\n");
    }

    // ================= MENÚ =================
public static void menuPrincipal() {

    System.out.println("1) Registrar cuenta");
    System.out.println("2) Consultar saldo");
    System.out.println("3) Depositar dinero");
    System.out.println("4) Retirar dinero");
    System.out.println("5) Generar reporte");
    System.out.println("0) Salir");

    System.out.println("════════════════════════════════════");
}

    // ================= REGISTRAR =================
public static void registrarCuenta() {

    encabezado("Inicio > Registrar cuenta");

    String nombre = leerTexto("Nombre (2 a 50 letras): ", 2, 50);

    if (nombre == null) return;
    int numeroCuenta = leerEntero("Número de cuenta: ", 1, 999999);

    if (numeroCuenta == -1) return;

    double saldo = leerDouble("Saldo inicial: ", 0, 1000000);

    if (saldo == -1) return;

    Cliente cliente = new Cliente(nombre);

cuenta = new CuentaBancaria(cliente, numeroCuenta, saldo);

    mensaje("OK", "Cuenta registrada correctamente");

    pausa();
}

    // ================= CONSULTAR =================
public static void consultarSaldo() {

    encabezado("Inicio > Consultar saldo");

    if (!cuentaRegistrada()) return;

    System.out.println("Titular: " + cuenta.getCliente().getNombre());
    System.out.println("Cuenta: " + cuenta.getNumeroCuenta());
    System.out.printf("Saldo actual: $%.2f\n", cuenta.getSaldo());

    pausa();
}

    // ================= DEPOSITAR =================
public static void depositar() {

    encabezado("Inicio > Depositar");

    if (!cuentaRegistrada()) return;

    double monto = leerDouble("Monto a depositar: ", 1, 100000);

    if (monto == -1) return;

    if (confirmar("¿Desea confirmar el depósito de $" + monto + "?")) {

        cuenta.depositar(monto);

        mensaje("OK", "Depósito exitoso. Nuevo saldo: $" + cuenta.getSaldo());

    } else {

        mensaje("INFO", "Operación cancelada");
    }

    pausa();
}

    // ================= RETIRAR =================
public static void retirar() {

    encabezado("Inicio > Retirar");

    if (!cuentaRegistrada()) return;

    if (cuenta.getSaldo() <= 0) {

        mensaje("ERROR", "No hay saldo disponible");

        pausa();

        return;
    }

    double monto = leerDouble("Monto a retirar: ", 1, cuenta.getSaldo());

    if (monto == -1) return;

    if (confirmar("¿Desea retirar $" + monto + "?")) {

        if (cuenta.retirar(monto)) {

            mensaje("OK", "Retiro exitoso. Saldo restante: $" + cuenta.getSaldo());

        } else {

            mensaje("ERROR", "Fondos insuficientes");
        }

    } else {

        mensaje("INFO", "Operación cancelada");
    }

    pausa();
}

public static void generarReporte() {

    encabezado("Inicio > Reporte");

    // Crear clientes
    Cliente c1 = new Cliente("Eduardo");
    Cliente c2 = new Cliente("Ana");

    // Arreglo de la clase base
    CuentaBancaria[] cuentas = new CuentaBancaria[2];

    // Objetos de distintas subclases
    cuentas[0] = new CuentaAhorro(c1, 1001, 5000);
    cuentas[1] = new CuentaCorriente(c2, 2001, 5000);

    double total = 0;

    System.out.println("--------------------------------------------------");
    System.out.println("Cuenta\tCliente\t\tBeneficio");
    System.out.println("--------------------------------------------------");

    // Recorrer arreglo
    for (CuentaBancaria c : cuentas) {

        // Polimorfismo dinámico
        double beneficio = c.calcularBeneficio();

        total += beneficio;

        System.out.println(
            c.getNumeroCuenta() + "\t" +
            c.getCliente().getNombre() + "\t\t" +
            beneficio
        );
    }

    System.out.println("--------------------------------------------------");
    System.out.println("TOTAL BENEFICIOS: " + total);

    pausa();
}

    // ================= VALIDACIONES =================

    public static String leerTexto(String mensaje, int min, int max) {
        int intentos = 0;

        while (intentos < 3) {
            System.out.print(mensaje);
            String texto = sc.nextLine().trim();

            if (texto.isEmpty()) {
                mensaje("ERROR", "Debe ingresar opción válida.");
            } else if (texto.length() < min || texto.length() > max) {
                mensaje("ERROR", "El texto debe tener entre " + min + " y " + max + " caracteres.");
            } else if (!texto.matches("[a-zA-ZÁÉÍÓÚáéíóúñÑ ]+")) {
                mensaje("ERROR", "Solo se permiten letras y espacios.");
            } else {
                return texto;
            }

            intentos++;
            mensaje("INFO", "Intento " + intentos + " de 3");
        }

        mensaje("INFO", "Demasiados intentos inválidos. Regresando al menú anterior.");
        return null;
    }

    public static int leerEntero(String mensaje, int min, int max) {
        int intentos = 0;

        while (intentos < 3) {
            try {
                System.out.print(mensaje);
                String input = sc.nextLine().trim();

                if (input.isEmpty()) {
                    mensaje("ERROR", "Debe ingresar opción válida.");
                    intentos++;
                    continue;
                }

                int num = Integer.parseInt(input);

                if (num < min || num > max) {
                    mensaje("ERROR", "Opción fuera de rango.");
                } else {
                    return num;
                }

            } catch (Exception e) {
                mensaje("ERROR", "Debe ingresar opción válida.");
            }

            intentos++;
            mensaje("INFO", "Intento " + intentos + " de 3");
        }

        mensaje("INFO", "Demasiados intentos inválidos. Regresando al menú anterior.");
        return -1;
    }

    public static double leerDouble(String mensaje, double min, double max) {
        int intentos = 0;

        while (intentos < 3) {
            try {
                System.out.print(mensaje);
                String input = sc.nextLine().trim();

                if (input.isEmpty()) {
                    mensaje("ERROR", "Debe ingresar opción válida.");
                    intentos++;
                    continue;
                }

                double num = Double.parseDouble(input);

                if (num < min || num > max) {
                    mensaje("ERROR", "Valor fuera de rango.");
                } else {
                    return num;
                }

            } catch (Exception e) {
                mensaje("ERROR", "Debe ingresar opción válida.");
            }

            intentos++;
            mensaje("INFO", "Intento " + intentos + " de 3");
        }

        mensaje("INFO", "Demasiados intentos inválidos. Regresando al menú anterior.");
        return -1;
    }

    // ================= CONFIRMACIÓN =================
    public static boolean confirmar(String mensaje) {
        System.out.print(mensaje + " [S/N]: ");
        String r = sc.nextLine().trim().toLowerCase();

        return r.equals("s") || r.equals("si") || r.equals("sí");
    }

    // ================= VALIDAR CUENTA =================
    public static boolean cuentaRegistrada() {
        if (cuenta == null) {
            mensaje("ERROR", "Debe registrar una cuenta primero.");
            pausa();
            return false;
        }
        return true;
    }

    // ================= MENSAJES =================
    public static void mensaje(String tipo, String texto) {
        System.out.println("\n════════════════ MENSAJE ════════════════");

        switch (tipo) {
            case "OK":
                System.out.println("[✔ OK] " + texto);
                break;
            case "ERROR":
                System.out.println("[✖ ERROR] " + texto);
                break;
            case "INFO":
                System.out.println("[ℹ INFO] " + texto);
                break;
        }

        System.out.println("═════════════════════════════════════════\n");
    }

    // ================= UTILIDADES =================
    public static void limpiarPantalla() {
        for (int i = 0; i < 30; i++) System.out.println();
    }

    public static void pausa() {
    System.out.println("Presione ENTER para continuar...");
    sc.nextLine();
}

}