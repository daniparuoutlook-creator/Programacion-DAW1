package Arrays;

import java.util.Random;

class Gordo extends Exception {
	public Gordo(String mensaje) {
		super(mensaje);
	}

public class Loteria2027 {
public static void BomboPremios(String premios[]) {
	
	premios[0] = "El gordo";
	premios[1] = "Segundo premio";
	premios[2] = "Tercer premio";
	premios[3] = "Cuarto premio";
	premios[4] = "Cuarto premio";
	
	for (int i = 5; i <13; i++) {
		premios[i]="Quinto premio";
	}
	for (int i = 13; i <premios.length; i++) {
		premios[i]="pedrea";
	}
}
public static void BomboNumero() {
	int [] numeros = new int[100000];
	
	for (int i = 0; i < numeros.length; i++) {
		numeros[i]=i+1;
	}
}
public static int NumeroPremiado(boolean NumeroPremiado[]) {
	Random rd=new Random();
	
	while(true) {
		int bola=rd.nextInt(1807);
		if (NumeroPremiado[bola]==false) {
			NumeroPremiado[bola] = true;
			return bola;
		}
	}
}
public static String Premio(String Premios[], boolean NumeroPremiado[]) throws Gordo{
	Random rd=new Random();
	
	while(true) {
		int bola=rd.nextInt(1807);
		if (bola==0) {
			throw new Gordo("Ha salido el gordo");
		}
			
		if (NumeroPremiado[bola]==false) {
			NumeroPremiado[bola] = true;
			return Premios[bola];
		}
	}
}

public static void main(String[] args) {
	int NumPremios = 1807;
	String [] premios = new String[NumPremios];	
	boolean [] NumeroPremiado = new boolean[100000];
	boolean [] Premio = new boolean[1807];
	int contador = 1;
	BomboNumero();
	BomboPremios(premios);
	
	while(contador<NumPremios) {
	
	try {
		System.out.println("Ha sido premiado con " +Premio(premios, NumeroPremiado));
		System.out.println("Numero premiado " +NumeroPremiado(NumeroPremiado));
	
	
	}
	catch(Gordo e) {
		System.out.println(e.getMessage());
		
	}
	
	}
}
}
}