package equipo;

public class RefactorizacionEquipo {
	private String nombre;
	private String[] jugadores = new String[11];
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public void agregarJugador(String jugador, int posicion) {
		jugadores[posicion] = jugador;
	}
	
	public String getJugador(int posicion) {
		return jugadores[posicion];
	}
	
	public int getCantidadJugadores() {
		return jugadores.length;
	}
	
	public void mostrarEquipo() {
		System.out.println("Equipo: " + nombre);
		for (int i = 0; i < jugadores.length; i++) {
			System.out.println(nombre + " - " + jugadores[i] + " - Posición: " + i);
		}
	}
}
