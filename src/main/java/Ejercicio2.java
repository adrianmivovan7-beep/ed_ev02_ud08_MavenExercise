import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner (System.in);
		
		String frase, vA="a", vE="e", vI="i", vO="o", vU="u", espacio=" ", charFrase;
		boolean validador=false;
		int contadorVocales, contadorEspacios;
		
		do {
			contadorVocales=0;
			contadorEspacios=0;
			System.out.print("Introduce una frase: ");
			frase = scan.nextLine().toLowerCase();
			for(int i=0; i<=frase.length()-1; i++) {
				charFrase=frase.substring(i, i+1);
				if (charFrase.equals(vA) || charFrase.equals(vE) || charFrase.equals(vI) || charFrase.equals(vO) || charFrase.equals(vU)) {
					contadorVocales++;
				}else if(charFrase.equals(espacio)) {
					contadorEspacios++;
				}
			}
			if(frase.length()<10) {
				System.out.println("Error: la frase debe tener al menos 10 caracteres.");
			}
			else if(contadorVocales==0) {
				System.out.println("Error: la frase debe contener al menos una vocal.");
			}
			else if(frase.endsWith(" ") || frase.startsWith(" ")){
				System.out.println("Error: la frase no puede empezar ni terminar con espacio");
			}
			else{
				validador=true;
			}
		}while(validador==false);
		System.out.println("Frase válida. Analizando...");
		System.out.println("Número de vocales: "+contadorVocales);
		System.out.println("Número de espacios: "+contadorEspacios);
		}
	}


