package ejercicio_5_herencia_multinivel;

public class Main {

    public static void main(String[] args) {

        Perro perro = new Perro();

        perro.hacerSonido(); // método sobrescrito en Perro
        perro.alimentar(); // método heredado de Mamifero
    }
}