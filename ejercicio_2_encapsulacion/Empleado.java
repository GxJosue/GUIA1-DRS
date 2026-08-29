package ejercicio_2_encapsulacion;

public class Empleado {

    // Atributos privados, no accesibles directamente desde fuera de la clase.
    private String nombre;
    private int edad;

    // Constructor que recibe el nombre y la edad del empleado.
    public Empleado(String nombre, int edad) {
        this.nombre = nombre;
        setEdad(edad);
    }

    // Getter para acceder al nombre.
    public String getNombre() {
        return nombre;
    }

    // Setter para modificar el nombre.
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Getter para acceder a la edad.
    public int getEdad() {
        return edad;
    }

    // Setter para modificar la edad.
    // Valida que el valor sea positivo y menor que 100.
    public void setEdad(int edad) {
        if (edad <= 0 || edad >= 100) {
            System.out.println("La edad debe ser mayor que 0 y menor que 100.");
            return; // se detiene la ejecución, la edad no cambia
        }
        this.edad = edad;
    }
}