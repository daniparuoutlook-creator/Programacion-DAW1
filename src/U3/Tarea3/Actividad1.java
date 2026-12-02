package Tarea3;

import java.util.Arrays;
import java.util.Scanner;

public class Actividad1 {
public static void main(String[] args) {
	Scanner teclado = new Scanner(System.in);
	final int MAX_NUMEROS = 5;
	
	int [] decimales=new int[MAX_NUMEROS];
	
	for (int i = 0; i < decimales.length; i++) {
	
		System.out.println("numero: " );
		decimales[i] = teclado.nextInt();
	}
	System.out.println("Los numeros son: " +Arrays.toString(decimales));
}
}
