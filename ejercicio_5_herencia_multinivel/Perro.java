package ejercicio_5_herencia_multinivel;

// Clase derivada, hereda de Mamifero (y por lo tanto también de Animal).
public class Perro extends Mamifero {

    // Sobrescribe el método hacerSonido() heredado de Animal.
    @Override
    public void hacerSonido() {
        System.out.println("El perro ladra.");
    }
}
