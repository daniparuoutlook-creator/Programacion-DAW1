package Extras;

import java.util.Scanner;
class AforoCompleto extends Exception {
	public AforoCompleto(String mensaje) {
		super(mensaje);
	}
}
public class PracticaExamen {
	static String LimpiaCodigo(String codigo) {
		codigo = codigo.trim().toUpperCase();
		return codigo;
	}
	static Boolean ValidaCodigo(String codigo) {
	
		return codigo.matches("^[A-Z]{3}-[0-9]{4}[A,B,C]{1}$");
	}
	static Integer CalculaPrecio(String codigo) {
		int base = 0;
		
		switch (codigo.charAt(8)) {
		case 'A':
			base = 50;
			break;
		case 'B':
			base = 35;
			break;
		case 'C':
			base = 20;
			break;

		default:
			break;
		}
		
		int c1 = Integer.parseInt(codigo.substring(4,5));
		int c2 = Integer.parseInt(codigo.substring(5,6));
		int c3 = Integer.parseInt(codigo.substring(6,7));
		int c4 = Integer.parseInt(codigo.substring(7,8));
		
		return base + c1 + c2 + c3 + c4;
		
	}
	static String GeneraTicket(StringBuilder codigo) {
	int precio = CalculaPrecio(codigo.toString());
	codigo.replace(3, 4, "/");
	
	codigo.append(" | ");
	codigo.append(precio);
	codigo.append("$");
	
	return codigo.toString();
	}
	static void CompruebaAforo(int vendidas) {
		
	}
	
public static void main(String[] args) {
	Scanner teclado = new Scanner(System.in);
	String codigo;
	
	do {
		System.out.print("Introduce el código de la entrada (FIN para terminar): ");
		codigo = teclado.nextLine();
		
		
		
	} while (!codigo.equals("FIN"));
	System.out.println("Programa finalizado");
}
}
