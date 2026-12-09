package Tarea3;


public class Ejercicio7 {
	public static void main(String[] args) {
	double MediaP = 0;
	double MediaS = 0;
	double MediaT = 0;
	
	String[][] alumnos = {
		{"Daniel","8","9","7"},
		{"Fernando","9","8","10"},
		{"Pedro","5","7","8"},
		{"Juan","4","6","8"},
		{"Pablo","3","6","7"}
};
	for (int i = 0; i < alumnos.length; i++) {
		System.out.println("Alumno: " +alumnos[i][0]
				+ " | Nota primer trimestre: " +alumnos[i][1]
				+ " | Nota segundo trimestre: " +alumnos[i][2]
				+ "| Nota tercer trimestre: " +alumnos[i][3]
	);
}
	for (int i = 0; i < alumnos.length; i++) {
		MediaP += Double.parseDouble(alumnos[i][1]);
		MediaS += Double.parseDouble(alumnos[i][2]);
		MediaT += Double.parseDouble(alumnos[i][3]);
		
	}
	MediaP = MediaP / alumnos.length;
	MediaS = MediaS / alumnos.length;
	MediaT = MediaT / alumnos.length;
	
	System.out.println("La media de cada trimestre es: " +MediaP+ " " +MediaS+ " " +MediaT);
	
	for (int i = 0; i < alumnos.length; i++) {
		double MediaAlumno = 0;
		for (int j = 1; j < alumnos[i].length; j++) {
			
		MediaAlumno += Double.parseDouble(alumnos[i][j]);
		
		
	}
		System.out.println("Alumno: "+alumnos[i][0]+ " | Media: " +MediaAlumno/3);
	}
	
}
}