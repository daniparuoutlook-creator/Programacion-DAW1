package Arrays;

import java.util.Scanner;

public class Futbol {
public static void main(String[] args) {
	Scanner teclado = new Scanner(System.in); 
	final int Max_JUGADORES = 3;
	
	String [] jugadores=new String[Max_JUGADORES];
	
	int [] goles = new int[Max_JUGADORES];
	
	for (int i = 0; i < jugadores.length; i++) {
		
		System.out.println("Jugador: ");
		jugadores[i] = teclado.next();
		
		System.out.println("Goles: ");
		goles[i]=teclado.nextInt();
		
		
	}
	for (int i = 0; i < jugadores.length; i++) {
		
		System.out.printf("Jugador: %s goles: %d%n", jugadores[i], goles[i]);

		System.out.println("El pichichi es "+pichichi(jugadores, goles));
	}
}
static String pichichi(String jugadores[], int goles[]) {
	String dorsal=null;
	int maxgoles = 0;
	for (int i = 0; i < goles.length; i++) {
		if(goles[i]>maxgoles) { //pregunta si goles en la posicion de i es mayor que el maximo de goles
			dorsal = jugadores[i]; //en caso de que lo sea, en dorsal guarda el nombre del jugador 
			maxgoles = goles[i]; //y en la variable de maxgoles guarda su numero de goles
		}
	}
	return dorsal;
}
}
