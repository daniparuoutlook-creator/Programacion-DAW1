package Examen;

import java.util.Scanner;

public class ExamenArrays {

	static void mostrarCarta(String[] platos, double[] precios, String[] intolerancias, boolean[][] contieneAlergenos) {
		int contador = 1;
		String Alergeno = null;
		for (int i = 0; i < contieneAlergenos.length; i++) {
			for (int j = 0; j < contieneAlergenos.length; j++) {
				if(contieneAlergenos[i][j]==true)
					Alergeno=intolerancias[i];
				
				
			}
			System.out.println("["+contador+"] "+platos[i]+" - "+precios[i]+"$ | Alergenos: "+Alergeno);
			contador++;
		}
	}
	static void platosAptosPara(String[] platos, double[] precios, String[] intolerancias, boolean[][] contieneAlergenos) {
		Scanner teclado = new Scanner(System.in);
		System.out.print("Introduce el alergeno a evitar: ");
		String Alergeno = teclado.nextLine();
		System.out.println("---Platos Aptos sin "+Alergeno+"---");
		
		for (int i = 0; i < contieneAlergenos.length; i++) {
			if(Alergeno.equals("gluten")) {
				if(contieneAlergenos[i][0]==true) {
					System.out.println("-"+platos[i]);
				}
			} else if (Alergeno.equals("lactosa")) {
				if(contieneAlergenos[i][1]==true) {
					System.out.println("-"+platos[i]);
				}
			}else if (Alergeno.equals("frutos secos")) {
				if(contieneAlergenos[i][2]==true) {
					System.out.println("-"+platos[i]);
				}
			}else if (Alergeno.equals("marisco")) {
				if(contieneAlergenos[i][3]==true) {
					System.out.println("-"+platos[i]);
				}
			} else {
				System.out.println("Alergeno equivocado");
				break;
			}
			
		}
	
	}
	static double calcularPrecioMedioAlergeno(String[] platos, double[] precios, String[] intolerancias, boolean[][] contieneAlergenos) {
		Scanner teclado = new Scanner(System.in);
		System.out.print("Introduce el alergeno para calcular el precio medio: ");
		String tipo = teclado.next();
		double precio = 0;
		for (int i = 0; i < contieneAlergenos.length; i++) {
			if(tipo.equals("gluten")) {
				if(contieneAlergenos[i][0]==true) {
					precio+=precios[i];
					System.out.println(precio);
				}
			} else if (tipo.equals("lactosa")) {
				if(contieneAlergenos[i][1]==true) {
					precio = precio+precios[i];
					System.out.println(precio);
				}
			}else if (tipo.equals("frutos secos")) {
				if(contieneAlergenos[i][2]==true) {
					precio = precio+precios[i];
					System.out.println(precio);
				}
			}else if (tipo.equals("marisco")) {
				if(contieneAlergenos[i][3]==true) {
					precio = precio+precios[i];
					System.out.println(precio);
				}
			} else {
				System.out.println("Alergeno equivocado");
				break;
			}
			
		}
		return precio;
	}
	static void componerMenuComensal(Scanner teclado, String[] platos, double[] precios, String[] intolerancias, boolean[][] contieneAlergenos) {
		System.out.print("Introduce la intolerancia del comensal: ");
		String intolerancia = teclado.next();
		
		
	}
	static void generaEtiquetaPedido(Scanner teclado, String[] platos, double[] precios) {
		
	}
	public static void main(String[] args) {

	String[] plastos = {"Sopa mariscos","Cordero asado","Turron almendra","Tarta queso"};
	double[] precios = {12.50,24.00,7.50,8.00};
	String[] intolerancias = {"Gluten","Lactosa","Frutos secos","Marisco"};
	boolean[][] ContieneAlergenos = {
			{true, false, false, true}, //sopa de marisco
			{false, false, false, false}, //cordero asado
			{false, false, true, false}, //turron de almendra
			{true, true, false, false} //tarta de queso
	};
	Scanner teclado = new Scanner(System.in);
	System.out.println("===GESTOR MENU NAVIDAD===");
	System.out.println("1.Mostrar carta completa");
	System.out.println("2.Consultar platos aptos para intolerancia");
	System.out.println("3.Calcular precio medio de los platos con alergeno");
	System.out.println("4.Componer menu de dos platos");
	System.out.println("5.Generar etiqueta de pedido");
	System.out.println("0.Salir");
	int menu = teclado.nextInt();
	switch (menu) {
	case 1:
		mostrarCarta(plastos, precios, intolerancias, ContieneAlergenos);
		break;
	case 2:
		platosAptosPara(plastos, precios, intolerancias, ContieneAlergenos);
		break;
	case 3:
		calcularPrecioMedioAlergeno(plastos, precios, intolerancias, ContieneAlergenos);
		break;
	case 4:
		componerMenuComensal(teclado, plastos, precios, intolerancias, ContieneAlergenos);
		break;
	case 5:
		generaEtiquetaPedido(teclado, intolerancias, precios);
		break;
	case 0:
		System.out.println("Felices Fiestas!! Saliendo del programa...");
		break;
	default:
		System.out.println("Rango seleccionado en el menu equivocado, elija uno entre el 0 y 5");
		
	}
}
}
