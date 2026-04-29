import java.util.*;

// Clase Empleado con orden natural (edad) 
class Empleado implements Comparable<Empleado> {
    String nombre;
    int edad;

    Empleado(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    @Override
    public int compareTo(Empleado otro) {
        return Integer.compare(this.edad, otro.edad); 
    }

    @Override
    public String toString() {
        return nombre + " (" + edad + ")";
    }
}

// Comparador personalizado (nombre)
class NombreComparator implements Comparator<Empleado> {
    @Override
    public int compare(Empleado e1, Empleado e2) {
        return e1.nombre.compareTo(e2.nombre); 
    }
}

public class Ejercicio5 {
    public static void main(String[] args) {
        List<Empleado> lista = new ArrayList<>();
        lista.add(new Empleado("Darlene", 26));
        lista.add(new Empleado("Angela", 27));

        // Orden natural por edad
        Collections.sort(lista);
        System.out.println("Por edad: " + lista);

        // Orden personalizado por nombre 
        Collections.sort(lista, new NombreComparator());
        System.out.println("Por nombre: " + lista);
    }
}