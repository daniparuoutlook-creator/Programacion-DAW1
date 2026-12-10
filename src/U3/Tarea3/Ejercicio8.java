package Tarea3;

public class Ejercicio8 {
    public static void main(String[] args) {
        // Declaración y asignación directa
        int[][] matriz = new int[5][5];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
            	matriz[i][j] = i+j;
            }
        }
        
        // Recorrido con bucles anidados
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}
