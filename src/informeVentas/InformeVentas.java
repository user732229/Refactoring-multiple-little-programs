package informeVentas;

public class InformeVentas {

	public void imprimirInforme(String producto, int unidades, double precioUnidad, double descuento) {
		System.out.println("=== INFORME DE VENTA ===");
		System.out.println("Producto: " + producto);
		System.out.println("Unidades: " + unidades);
		System.out.println("Precio unidad: " + precioUnidad);
		double total = unidades * precioUnidad;
		if (descuento > 0) {
			System.out.println("Descuento aplicado: " + (descuento * 100) + "%");
			total = total - (total * descuento);
		}
		System.out.println("TOTAL A PAGAR: " + total);
		System.out.println("Gracias por su compra.");
	}
}
