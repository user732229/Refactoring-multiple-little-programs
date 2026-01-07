package tenista;

public class TenistaRefactorizado {
	
	private TipoTenista tipo;
	
	public TenistaRefactorizado(TipoTenista tipo) {
		this.tipo = tipo;
	}
	
	public double calcularCuotaMensual() {
		return tipo.calcularCuotaMensual();
	}
	
	public String descripcion() {
		return tipo.descripcion();
	}
	
	public enum TipoTenista {
		AMATEUR {
			public double calcularCuotaMensual() {
				return 20;
			}
			
			public String descripcion() {
				return "Tenista amateur";
			}
		},
		
		SEMIPROFESIONAL {
			public double calcularCuotaMensual() {
				return 35;
			}
			
			public String descripcion() {
				return "Tenista semiprofesional";
			}
		},
		
		PROFESIONAL {
			public double calcularCuotaMensual() {
				return 50;
			}
			
			public String descripcion() {
				return "Tenista profesional";
			}
		};
		public abstract double calcularCuotaMensual();
		public abstract String descripcion();
	}
}
