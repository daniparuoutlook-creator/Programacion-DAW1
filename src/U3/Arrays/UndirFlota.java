package Arrays;

import java.util.Arrays;
import java.util.Random;

public class UndirFlota {
public static void main(String[] args) {
	char [] tablero = new char[15];
	String mesa;
	Arrays.fill(tablero, '-');
	mesa = Arrays.toString(tablero);
	
	Random random=new Random();
	char barco = ('o');
	for (int i = 0; i <=3; i++) {
	random.nextInt(tablero.length);
	}
	
	System.out.println(mesa);
}
}
