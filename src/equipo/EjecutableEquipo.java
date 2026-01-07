package equipo;

public class EjecutableEquipo {
	public static void main (String [] args) {
		Equipo equipo = new Equipo();
		equipo.nombre = "Osasuna";
		GestionLiga liga = new GestionLiga();
		
		equipo.agregarJugador("Rafiña", 0);
		equipo.agregarJugador("Casillas", 1);
		equipo.agregarJugador("Marcelo", 2);
		equipo.agregarJugador("Juan Cruz", 3);
		equipo.agregarJugador("Catena", 4);
		equipo.agregarJugador("Aimar", 5);
		equipo.agregarJugador("Moncayola", 6);
		equipo.agregarJugador("Messi", 7);
		equipo.agregarJugador("Budimir", 8);
		equipo.agregarJugador("Benzema", 9);
		equipo.agregarJugador("Mbappe", 10);
		equipo.imprimirPlantilla();
		
		liga.mostrarEquipo(equipo);
		
		
		RefactorizacionEquipo requipo = new RefactorizacionEquipo();
		requipo.setNombre("Osasuna");
		requipo.agregarJugador("Rafiña", 0);
		requipo.agregarJugador("Casillas", 1);
		requipo.agregarJugador("Marcelo", 2);
		requipo.agregarJugador("Juan Cruz", 3);
		requipo.agregarJugador("Catena", 4);
		requipo.agregarJugador("Aimar", 5);
		requipo.agregarJugador("Moncayola", 6);
		requipo.agregarJugador("Messi", 7);
		requipo.agregarJugador("Budimir", 8);
		requipo.agregarJugador("Benzema", 9);
		requipo.agregarJugador("Mbappe", 10);
		
		requipo.mostrarEquipo();
	}
}
