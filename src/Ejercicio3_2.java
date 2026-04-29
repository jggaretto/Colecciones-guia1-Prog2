import java.util.ArrayDeque;

public class Ejercicio3_2 {
    public static void main(String[] args) {
        ArrayDeque<String> deque = new ArrayDeque<>(); 

        deque.addFirst("Inicio"); 
        deque.addLast("Final"); 
        System.out.println("Eliminado del inicio: " + deque.removeFirst()); 
        System.out.println("Eliminado del final: " + deque.removeLast()); 
    }
}