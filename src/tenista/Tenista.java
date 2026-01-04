package tenista;

public class Tenista {
	public int tipo; // 1 = amateur, 2 = semi, 3 = pro

	public double calcularCuotaMensual() {
		if (tipo == 1) { // Amateur
			return 20.0;
		} else if (tipo == 2) { // Semiprofesional
			return 35.0;
		} else if (tipo == 3) { // Profesional
			return 50.0;
		} else {
			return 0;
		}
	}

	public String descripcion() {
		if (tipo == 1) {
			return "Tenista amateur";
		} else if (tipo == 2) {
			return "Tenista semiprofesional";

		} else if (tipo == 3) {
			return "Tenista profesional";
		} else {
			return "Tipo desconocido";
		}
	}
}
