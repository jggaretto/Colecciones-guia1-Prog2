import java.util.Arrays;

public class Ejercicio1_2 {
    public static void main(String[] args) {
        String[] nombres = {"Juan", "Matias", "Martin", "Pedro"};
        
        // Ordenar ascendentemente 
        Arrays.sort(nombres);
        System.out.println("Ordenado: " + Arrays.toString(nombres));

        // Búsqueda binaria
        int posicion = Arrays.binarySearch(nombres, "Carlos");
        System.out.println("Posición de Carlos: " + posicion);
    }
}