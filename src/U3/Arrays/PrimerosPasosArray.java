package Arrays;

import java.util.Arrays;

public class PrimerosPasosArray {
public static void main(String[] args) {
	
	nombres();
	colores();
//	int suma = 0;
//	int [] naturales= {2, 4, 6, 8};
//	
//	for (int i = 0; i < naturales.length; i++) {
//		suma+=naturales[i];
//		
//		
//	}
//	System.out.println("la suma es: "+suma);
	
	
}
static void nombres() {

	String[] nombres= new String[4];
	
	String[] chicas= {"Berta", "juana"};
	
	nombres[0] = "carlos";
	nombres[1] = "pepa";
	nombres[2] = "juan";
	nombres[3] = "ana";
	
	System.out.println("Primer elemento "+nombres[0]);
	Arrays.sort(nombres);
	
	System.out.println("Primer elemento tras sort() : " +nombres[0]);
}
static void colores() {
	String[] colores = {"Rojo", "Verde", "Azul"};
	
	System.out.println("Referencia al array en memoria: "+colores);
	System.out.println("Sin ordenar: " +Arrays.toString(colores));
	
	Arrays.sort(colores);
	System.out.println("Ordenado :"+Arrays.toString(colores));
	
	for (int i = 0; i < colores.length; i++) {
		System.out.println("color [" + i + "]: " + colores[i]);
	}
	
}
}
