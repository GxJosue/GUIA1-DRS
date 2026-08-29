package ejercicio_2_encapsulacion;

public class Main {

    public static void main(String[] args) {

        Empleado empleado = new Empleado("Juan Perez", 25);

        System.out.println("Nombre " + empleado.getNombre());
        System.out.println("Edad " + empleado.getEdad());

        // Modificación válida del nombre
        empleado.setNombre("Juan López");
        System.out.println("Nombre actualizado " + empleado.getNombre());

        // Modificación válida de la edad
        empleado.setEdad(30);
        System.out.println("Edad actualizada " + empleado.getEdad());

        // Modificación inválida de la edad, el valor no cumple 0 < edad < 100,
        // por lo que el método rechaza la operación y la edad no cambia
        empleado.setEdad(150);
        System.out.println("Edad final " + empleado.getEdad());
    }
}