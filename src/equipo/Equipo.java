package equipo;

public class Equipo {
	public String nombre;
	public String[] jugadores = new String[11];

	public void agregarJugador(String jugador, int posicion) {
		jugadores[posicion] = jugador;
	}

	public void imprimirPlantilla() {
		System.out.println("Equipo: " + nombre);
		for (int i = 0; i < jugadores.length; i++) {
			System.out.println("Posición " + i + ": " + jugadores[i]);
		}
	}
}
