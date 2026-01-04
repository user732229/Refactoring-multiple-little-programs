package filtroIdioma;

public class FiltroIdioma {
	public void mostrarMensajes(String idioma, int nivel) {
		if ((idioma.toUpperCase().indexOf("ESP") > -1 && nivel >= 1)
				|| (idioma.toUpperCase().indexOf("ENG") > -1 && nivel >= 2)
				|| (idioma.toUpperCase().indexOf("FRA") > -1 && nivel >= 3)) {
			System.out.println("Mensajes avanzados activados");
		} else {
			System.out.println("Mensajes básicos activados");
		}
	}
}
