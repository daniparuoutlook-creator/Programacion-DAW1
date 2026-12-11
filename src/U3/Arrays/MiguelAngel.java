package Arrays;
import java.util.Random;
import java.util.Scanner;
public class MiguelAngel {


		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			
			final int FILAS = 6;
			final int COLUMNAS = 4;
			
			int[][] numeros = new int [FILAS][COLUMNAS];
			
			Random generador = new Random();
			
//			Completamos el array con numeros aleatorios
			
			for (int fila = 0; fila < FILAS; fila++) {
				
				for (int columna = 0; columna < numeros.length; columna++) {
					
					numeros[fila][columna] = generador.nextInt(1, 100);
					
					System.out.print("["+numeros[fila][columna]+"]");
				}
				
				System.out.println();
			}
			
			System.out.println("Introduzca numero a buscar: ");
			int buscado = sc.nextInt();
			
			boolean encontrado = false;
			
			for (int fila = 0; fila < FILAS; fila++) {
				
				for (int columna = 0; columna < numeros.length; columna++) {
					
					if (numeros[fila][columna] == buscado) {
						System.out.println("Numero encontrado en fila" + fila + " y columna " + columna);
						encontrado = true;
					}
				}
			}
			
			if(!encontrado) {
				System.out.println("Numero no encontrado");
			}
		}
	}

