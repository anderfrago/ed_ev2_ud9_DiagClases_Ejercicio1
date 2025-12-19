package org.cuatrovientos.ed;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {

		Usuario aUser = new Usuario("Jone", "Egizu");
		
		int resultado = aUser.tirar();
		
		Scanner lector = new Scanner(System.in);
		System.out.println("¿Qué número va a salir?");
		String str = lector.nextLine();
		int numero = Integer.parseInt(str);
		
		if(resultado == numero) {
			System.out.println("ACIERTO");
		} else {
			System.out.println("ERROR");
		}
		

	}

}
