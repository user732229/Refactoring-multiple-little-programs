package informeVentas;

public class InformeVentasRefactorizado {

	public void imprimirInforme(String producto, int unidades, double precioUnidad, double descuento) {
		System.out.println("=== INFORME DE VENTA ===");
		System.out.println("Producto: " + producto);
		System.out.println("Unidades: " + unidades);
		System.out.println("Precio unidad: " + precioUnidad);
		
		double total = calculoPrecioTotal(unidades, precioUnidad, descuento);
		System.out.println("TOTAL A PAGAR: " + total);
		System.out.println("Gracias por su compra.");
	}
	
	private double calculoPrecioTotal(int unidades, double precioUnidad, double descuento){
		double importeBruto = unidades * precioUnidad;
		double total = importeBruto;
		
		if (descuento > 0) {
		System.out.println("Descuento aplicado: " + (descuento * 100) + "%");
		double descuentoBruto = importeBruto * descuento;
		total = importeBruto - descuentoBruto;
	}
		return total;
}
}
