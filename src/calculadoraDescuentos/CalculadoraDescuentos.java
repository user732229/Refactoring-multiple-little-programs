package calculadoraDescuentos;

public class CalculadoraDescuentos {

	public double aplicarDescuento(double precioBase, double porcentaje) {
		double resultado = obtenerPrecioConDescuento(precioBase, porcentaje);
		return resultado;
	}

	private double obtenerPrecioConDescuento(double precio, double porc) {
		double tmp = precio * (1 - (porc / 100));
		tmp = Math.round(tmp * 100) / 100.0; // Redondeo a dos decimales
		return tmp;
	}

}
