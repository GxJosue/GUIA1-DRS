package ejercicio_4_polimorfismo;

public class Main {

    public static void main(String[] args) {
        Animal animal;
        animal = new Perro();
        animal.hacerSonido(); // Salida: "El perro hace guau"

        animal = new Gato();
        animal.hacerSonido(); // Salida: "El gato hace miau"
    }
    
}
