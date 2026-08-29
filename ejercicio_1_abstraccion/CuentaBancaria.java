package ejercicio_1_abstraccion;

public class CuentaBancaria {

    // Atributo privado, no accesible directamente desde fuera de la clase.
    private double saldo;

    // Constructor que recibe el saldo inicial de la cuenta.
    public CuentaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    // Permite agregar dinero a la cuenta.
    // Valida que el monto sea positivo antes de modificar el saldo.
    public void depositar(double monto) {
        if (monto <= 0) {
            System.out.println("El monto a depositar debe ser positivo.");
            return; // se detiene la ejecución, el saldo no cambia
        }
        saldo += monto;
    }

    // Permite retirar dinero de la cuenta.
    // Valida que el monto sea positivo y que exista saldo suficiente.
    public void retirar(double monto) {
        if (monto <= 0) {
            System.out.println("El monto a retirar debe ser positivo.");
            return; // se detiene la ejecución, el saldo no cambia
        }
        if (monto > saldo) {
            System.out.println("No hay fondos suficientes para realizar el retiro.");
            return; // se detiene la ejecución, el saldo no cambia
        }
        saldo -= monto;
    }

    // Devuelve el saldo actual.
    public double obtenerSaldo() {
        return saldo;
    }
}