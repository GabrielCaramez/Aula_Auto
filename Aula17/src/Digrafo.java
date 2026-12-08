import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Digrafo {
	// Propriedades da classe
	private boolean[][] matriz = null;
	
	// Método construtor cheio da classe
	public Digrafo(int tamanho) {
		matriz = new boolean[tamanho][tamanho];
	}
	
	// Métodos da classe
	public void construir(boolean aleatorio) {
		boolean adjacencia = false;
		
		for (int i = 0 ; i < matriz.length ; i++) {
			for (int j = 0 ; j < matriz.length ; j++) {
				if (aleatorio) {
					adjacencia = (((int) (20 * Math.random())) == 0);
				} else {
					BufferedReader leitor = new BufferedReader(
											new InputStreamReader(System.in));
					try {
						System.out.print("Digite <s> se o vértice " + j +
										 " for pré-requisito do vértice " + i + ": ");
						adjacencia = leitor.readLine().equalsIgnoreCase("s");
					} catch (Exception e) {}
				}
				matriz[i][j] = adjacencia;
			}
		}
	}
	
	private void ordenarTopologicoRecursivo(boolean visitado[], int vertice) {
		visitado[vertice] = true;
		
		for (int i = 0 ; i < matriz.length ; i++) {
			if (matriz[vertice][i]) {
				if (! visitado[i]) {
					ordenarTopologicoRecursivo(visitado, i);
				}
			}
		}
		
		System.out.print(vertice + ", ");
	}
	
	public void ordenarTopologico() {
		boolean visitado[] = new boolean[matriz.length];
		
		for (int vertice = 0 ; vertice < matriz.length ; vertice++) {
			if (! visitado[vertice]) {
				ordenarTopologicoRecursivo(visitado, vertice);
			}
		}
		System.out.println();
	}
}