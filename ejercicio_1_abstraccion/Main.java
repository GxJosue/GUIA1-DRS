package ejercicio_1_abstraccion;

public class Main {

    public static void main(String[] args) {

        // Se crea una cuenta bancaria con un saldo inicial de $700.00
        CuentaBancaria cuenta = new CuentaBancaria(700.0);

        System.out.println("¡Bienvenido a su cuenta bancaria!");
        System.out.println("Su saldo inicial es $" + cuenta.obtenerSaldo());

        // Depósito válido, se suma al saldo actual
        cuenta.depositar(60.0);
        System.out.println("Se realizó un depósito de $60.00.");
        System.out.println("Su saldo actual es $" + cuenta.obtenerSaldo());

        // Retiro válido, se resta del saldo actual (hay fondos suficientes)
        cuenta.retirar(40.0);
        System.out.println("Se realizó un retiro de $40.00.");
        System.out.println("Su saldo actual es $" + cuenta.obtenerSaldo());

        // Retiro inválido, el monto (1000) es mayor al saldo disponible (720),
        // por lo que el método rechaza la operación y el saldo no cambia
        cuenta.retirar(1000.0);

        // Depósito inválido, el monto es negativo,
        // por lo que el método rechaza la operación y el saldo no cambia
        cuenta.depositar(-20.0);

        System.out.println("Su saldo final es $" + cuenta.obtenerSaldo());
    }
}