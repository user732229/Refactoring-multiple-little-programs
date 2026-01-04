package calculadoraDescuentos;

public class EjecutableCalculadoraDescuentos {

	public static void main(String[] args) {
		CalculadoraDescuentos calculadora = new CalculadoraDescuentos();
		CalculadoraDescuentosRefactorizado calculadoraRefactorizado = new CalculadoraDescuentosRefactorizado();
		
		System.out.println(calculadora.aplicarDescuento(100, 50));
		System.out.println(calculadoraRefactorizado.obtenerPrecioConDescuento(100, 50));

	}

}
