package equipo;

public class GestionLiga {
	public void mostrarEquipo(Equipo e) {
		for (int i = 0; i < e.jugadores.length; i++) {
			System.out.println(e.nombre + " - " + e.jugadores[i]);
		}
	}

}
