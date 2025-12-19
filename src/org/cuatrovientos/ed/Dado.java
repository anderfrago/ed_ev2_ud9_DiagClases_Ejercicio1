package org.cuatrovientos.ed;

import java.util.Random;

public class Dado {
	
	private int[] caras = new int[20];
	Random rnd = new Random();
	
	// Si quiero que empieze en 3 => rnd.setSeed(3);
	
	public Dado() {
		for (int i = 0; i < caras.length; i++) {
			caras[i] = i+1;			
		}
	}
	
	public int getCaras() {
		return caras[rnd.nextInt(caras.length)];
	}
	
}
