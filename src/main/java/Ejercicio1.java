import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner (System.in);
		
		byte nAsignaturas, notas;
		String str, valoracion;
		double media=0;
		int i;
		
		do {
			System.out.print("Introduce el número de asignaturas: ");
			str = scan.nextLine();
			nAsignaturas=Byte.parseByte(str);
			if (nAsignaturas<=0) {
				System.out.println("Error: el número de asignaturas debe ser un número mayor que 0");
			}
		}while(nAsignaturas<=0 );
		
		for (i=1; i<=nAsignaturas; i++) {
			do {
				System.out.print("Introduce la nota de la asignatura "+i+" (0 - 10): ");
				str = scan.nextLine();
				notas=Byte.parseByte(str);
				if (notas>=0 && notas<=10) {
					media=media+notas;
				}else {
					System.out.println("Error: la nota debe estar entre 0 y 10");
				}
			} while(notas<0 || notas>10);
		}
		media=media/nAsignaturas;
		System.out.println("La media del alumno es: "+media);
		if (media<5){
			valoracion="Suspenso";
		}else if(media>=5 && media<7){
			valoracion="Aprobado";
		}else if(media>=7 && media<9){
			valoracion="Notable";
		}else{
			valoracion="Sobresaliente";
		}
		System.out.println("Valoración: "+valoracion);
		}
	}


