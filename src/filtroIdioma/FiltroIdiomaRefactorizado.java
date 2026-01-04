package filtroIdioma;

public class FiltroIdiomaRefactorizado {
	private static final String ESPANOL = "ESP";
	private static final String INGLES = "ENG";
	private static final String FRANCES = "FRA";

	public void mostrarMensajes(String idioma, int nivel) {

		boolean esEspanol = idioma.toUpperCase().indexOf(ESPANOL) > -1;
		final boolean esIngles = idioma.toUpperCase().indexOf(INGLES) > -1;
		final boolean esFrances = idioma.toUpperCase().indexOf(FRANCES) > -1;
		boolean nivelSuficiente = (esEspanol && nivel >= 1) || (esIngles && nivel >= 2) || (esFrances && nivel >= 3);

		System.out.println(nivelSuficiente ? "Mensajes avanzados activados" : "Mensajes básicos activados");
	}
}
