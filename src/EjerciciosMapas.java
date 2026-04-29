import java.util.*;

public class EjerciciosMapas {
    public static void main(String[] args) {
        // HashMap
        Map<Integer, String> usuarios = new HashMap<>();
        usuarios.put(107, "Juan");
        usuarios.replace(107, "Juan Garetto");
        System.out.println("Usuario 107: " + usuarios.get(107)); 
        usuarios.remove(107); 

        // TreeMap (Ordenado por clave)
        TreeMap<Integer, String> mapaOrdenado = new TreeMap<>();
        mapaOrdenado.put(3, "C");
        mapaOrdenado.put(1, "A");
        mapaOrdenado.put(2, "B");

        // Recorrer usando keySet
        for (Integer clave : mapaOrdenado.keySet()) {
            System.out.println("Clave: " + clave + " - Valor: " + mapaOrdenado.get(clave)); 
        }
    }
}