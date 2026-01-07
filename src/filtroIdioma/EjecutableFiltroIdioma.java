package filtroIdioma;

public class EjecutableFiltroIdioma {

	public static void main(String[] args) {
		FiltroIdioma filtro = new FiltroIdioma();
		System.out.println("FiltroIdioma sin refactorizar:");
		filtro.mostrarMensajes("Espanol", 1);
		filtro.mostrarMensajes("england", 2);
		filtro.mostrarMensajes("frances", 3);
		filtro.mostrarMensajes("hola", 1);
		filtro.mostrarMensajes("Espanol", 0);
		
		FiltroIdiomaRefactorizado filtroRefactorizado = new FiltroIdiomaRefactorizado();
		System.out.println("\nFiltroIdioma sin refactorizar:");
		filtroRefactorizado.mostrarMensajes("Espanol", 1);
		filtroRefactorizado.mostrarMensajes("england", 2);
		filtroRefactorizado.mostrarMensajes("frances", 3);
		filtroRefactorizado.mostrarMensajes("hola", 1);
		filtroRefactorizado.mostrarMensajes("Espanol", 0);
	}

}
