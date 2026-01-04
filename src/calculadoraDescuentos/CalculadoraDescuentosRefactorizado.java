package calculadoraDescuentos;

public class CalculadoraDescuentosRefactorizado {
	public double obtenerPrecioConDescuento(double precio, double porcentaje) {
		double resultado = precio * (1 - porcentaje/100);
		double resultadoRedondeado = Math.round(resultado * 100) / 100.0; // Redondeo a dos decimales
		return resultadoRedondeado;
	}
}
