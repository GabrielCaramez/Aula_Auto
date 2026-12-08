public class Principal {
	public static void main(String[] args) {
		Digrafo objDigrafo = new Digrafo(15000);
		
		objDigrafo.construir(true);
		
		objDigrafo.ordenarTopologico();
	}
}