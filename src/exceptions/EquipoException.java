package exceptions;

public class EquipoException extends Exception{
	public EquipoException(String mensaje) {
		super(mensaje);
	}
	
	public EquipoException() {
		super("El equipo ya tiene 6 Pokemon.");
	}
}
