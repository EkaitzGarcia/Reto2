package models;

import java.io.Serializable;

public class Pokemon implements Serializable {
	
	
	private static final long serialVersionUID = 1L;
	private String nombre;
	private Tipo tipo;
    public int pokedex;
    
	public Pokemon(String nombre, Tipo tipo) {
		super();
		this.nombre = nombre;
		this.tipo = tipo;
	}
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public Tipo getTipo() {
		return tipo;
	}
	public void setTipo(Tipo tipo) {
		this.tipo = tipo;
	}
	public int getPokedex() {
		return pokedex;
	}
	public void setPokedex(int pokedex) {
		this.pokedex = pokedex;
	}
    
    

	
}