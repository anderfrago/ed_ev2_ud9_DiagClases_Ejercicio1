package org.cuatrovientos.ed;

public class Usuario {

	private String nombre ;
	private String apellido;
	
	private Dado dado = null;
	
	public Usuario(String nombre, String apellido) {
		this.nombre = nombre;
		this.apellido = apellido;
		dado = new Dado();
	}
	
	public int tirar() {
		return dado.getCaras();
	}
	
}
