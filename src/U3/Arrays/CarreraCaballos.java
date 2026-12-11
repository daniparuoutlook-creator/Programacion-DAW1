package Arrays;

import java.util.Arrays;

public class CarreraCaballos {
	static String tablero() {
		char [] tablero = new char[20];
		String mesa;
		Arrays.fill(tablero, '-');
		mesa = Arrays.toString(tablero);
		return mesa;
	}
	
	public static void main(String[] args) {
		boolean ganar = false;
		int ronda= 1;
		String [] caballos = {"Pedro: ","Juan: ","Carlos: ","Dani: ","Ferando: "};
		do {
			for (int i = 0; i < caballos.length; i++) {
				
				System.out.println("Ronda "+ronda);
				System.out.println(caballos);
				ronda++;
			}
			
		} while (!ganar);
		
		
}
}
