import java.util.*;

public class Ejercicio2_2 {
    public static void main(String[] args) {
        // Lista inmutable 
        List<String> inmutable = List.of("A", "B", "C");

        try {
            inmutable.add("D"); // Lanza UnsupportedOperationException
        } catch (UnsupportedOperationException e) {
            System.out.println("No se puede modificar una lista inmutable.");
        }

        // Pasar a LinkedList para mutabilidad
        LinkedList<String> mutable = new LinkedList<>(inmutable);
        mutable.add(1, "Nuevo elemento en el medio");
        
        System.out.println("LinkedList: " + mutable);
    }
} 
