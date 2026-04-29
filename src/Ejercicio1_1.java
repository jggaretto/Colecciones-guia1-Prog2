public class Ejercicio1_1 {
    public static void main(String[] args) {
        // Crear arreglo de tamaño 5 
        int[] numeros = new int[5];

        // Asignar valores 
        numeros[0] = 10;
        numeros[1] = 20;
        numeros[2] = 30;
        numeros[3] = 40;
        numeros[4] = 50;

        // Actualizar el tercer elemento (índice 2) 
        numeros[2] = 100;

        // Recuperar el último elemento usando length
        int ultimo = numeros[numeros.length - 1];
        System.out.println("Último elemento: " + ultimo);
    }
}