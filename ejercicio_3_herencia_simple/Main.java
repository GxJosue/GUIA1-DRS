package ejercicio_3_herencia_simple;

public class Main {

    public static void main(String[] args) {
        // Crear un objeto de la clase Coche
        Coche miCoche = new Coche();

        // Llamar a los métodos heredados de la clase Vehiculo
        miCoche.arrancar();
        miCoche.conducir();
        miCoche.detener();
    }
    
}
