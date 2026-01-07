package informeVentas;

public class EjecutableInformeVentas {

	public static void main(String[] args) {
		InformeVentas informe = new InformeVentas();
		informe.imprimirInforme("Moviles", 10, 400, 0.1);
		
		InformeVentasRefactorizado informeRefactorizado = new InformeVentasRefactorizado();
		informeRefactorizado.imprimirInforme("Moviles", 10, 400, 0.1);

	}

}
