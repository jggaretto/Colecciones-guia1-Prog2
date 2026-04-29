import java.util.HashSet;

public class Ejercicio3_1 {
    public static void main(String[] args) {
        HashSet<Integer> conjunto = new HashSet<>(); 

        // Intentar insertar el mismo número 3 veces 
        conjunto.add(5);
        conjunto.add(5);
        conjunto.add(5);

        System.out.println("Tamaño (debe ser 1): " + conjunto.size()); 
        System.out.println("¿Existe el 5?: " + conjunto.contains(5)); 

        conjunto.remove(5);
        System.out.println("Conjunto final: " + conjunto); 
    }
}
