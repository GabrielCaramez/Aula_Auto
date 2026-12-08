public class Principal {
	public static void main(String[] args) {
		Grafo objGrafo = new Grafo(50000);
		
		objGrafo.construir(true);
		
		objGrafo.procurarPercurso(0, 14317);
	}
}