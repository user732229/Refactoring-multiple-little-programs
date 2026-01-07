package tenista;

public class EjecutableTenista {

	public static void main(String[] args) {
		Tenista tenis = new Tenista();
		tenis.tipo = 1;
		System.out.println(tenis.calcularCuotaMensual());
		System.out.println(tenis.descripcion());
		
		tenis.tipo = 2;
		System.out.println(tenis.calcularCuotaMensual());
		System.out.println(tenis.descripcion());
		
		tenis.tipo = 3;
		System.out.println(tenis.calcularCuotaMensual());
		System.out.println(tenis.descripcion());
		
		
		TenistaRefactorizado t1 = new TenistaRefactorizado(TenistaRefactorizado.TipoTenista.AMATEUR);
		System.out.println(t1.calcularCuotaMensual());
		System.out.println(t1.descripcion());
		
		TenistaRefactorizado t2 = new TenistaRefactorizado(TenistaRefactorizado.TipoTenista.SEMIPROFESIONAL);
		System.out.println(t2.calcularCuotaMensual());
		System.out.println(t2.descripcion());
		
		TenistaRefactorizado t3 = new TenistaRefactorizado(TenistaRefactorizado.TipoTenista.PROFESIONAL);
		System.out.println(t3.calcularCuotaMensual());
		System.out.println(t3.descripcion());
	}

}
