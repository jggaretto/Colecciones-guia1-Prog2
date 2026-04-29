import java.util.ArrayList;

public class Ejercicio2_1 {
    public static void main(String[] args) {
        ArrayList<String> lista = new ArrayList<>();

        // Agregar 3 elementos
        lista.add("Java");
        lista.add("Python");
        lista.add("C++");

        // Actualizar el segundo (índice 1)
        lista.set(1, "Spring Boot");

        // Recuperar el primero 
        String primero = lista.get(0);
        System.out.println(primero);

        // Eliminar el último
        lista.remove(lista.removeLast());
        
        System.out.println("Lista final: " + lista);
    }
}