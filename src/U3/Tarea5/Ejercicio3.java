package Tarea5;

import java.util.Iterator;

class Ejercicio3{
	
	//Devuelve el número de vehiculos así como la marca y modelos de cada uno
	public static void dameInfoCoches(String[][] datos) {
		System.out.println("Salida de dameInfoCoches:\n");
		int CantidadCoches = 0;
		for (int i = 0; i < datos.length; i++) {
			CantidadCoches++;
			System.out.println(datos[i][0] +" "+ datos[i][1]);
		}
		System.out.println("Hay " +CantidadCoches+ " coches.");
		
		
   	}
	
	//Devuelve la marca de un determinado modelo de coche
	public static String dameMarcaCoche(String[][] datos, String modelo) {
		String marca="";
		System.out.println("\nSalida de dameMarcaCoche:");
		                                                                                                                                                                                                                                                                                                
		for (int i = 0; i < datos.length; i++) {
			if(modelo.equals(datos[i][1])) {
				marca = datos[i][0];
			}
		}
        	
        return(marca);
   	}
	
	
    public static void main( String args[] ) {

        String[][] coches = {{"kia","sportage"},
        					{"renault","clio"},
        					{"seat","toledo"},
        					{"audi","A3"}}; 
              	
        dameInfoCoches(coches);  
        
        String modelo="A3";
        String marca=dameMarcaCoche(coches,modelo); 
        System.out.println("\n Marca: "+marca+"\t Modelo: " +modelo);
    }
}
 