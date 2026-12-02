package Tarea3;

import java.util.Arrays;
import java.util.Scanner;

public class Actividad2 {
public static void main(String[] args) {
	Scanner teclado = new Scanner(System.in);
	System.out.print("Cuantos numeros quieres introducir: ");
	final int MAX_ENTEROS = teclado.nextInt();
	
	int [] numeros = new int[MAX_ENTEROS];
	
	for (int i = numeros.length-1; i >=0; i--) {
		System.out.print("Introduce los numeros enteros: ");
		numeros[i] = teclado.nextInt();
	}
	System.out.println("Los numeros de forma inversa son: " +Arrays.toString(numeros));
	
	
	teclado.close();
}
}
