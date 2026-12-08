public class Lista {
	// Propriedades da classe
	private No cabeca = null;
	
	// Métodos da classe
	public void inserir(int numero) {
		// Cenário fácil: lista vazia
		if (cabeca == null) {
			cabeca = new No(numero, null);
			cabeca.setProximo(cabeca);
			return;
		}
		
		// Cenário difícil: lista NÃO vazia
		No ultimo = cabeca;
		while (ultimo.getProximo() != cabeca) {
			ultimo = ultimo.getProximo();
		}
		ultimo.setProximo(new No(numero, cabeca));
	}
	
	public void excluir(int numero) {
		// Cenário MUITO fácil: lista vazia
		if (cabeca == null) {
			return;
		}
		
		// Cenário fácil: excluir o único
		if ((cabeca.getNumero() == numero) &&
			(cabeca.getProximo() == cabeca)) {
			cabeca = null;
			return;
		}
		
		// Cenário médio: excluir o primeiro
		if (cabeca.getNumero() == numero) {
			No ultimo = cabeca;
			while (ultimo.getProximo() != cabeca) {
				ultimo = ultimo.getProximo();
			}
			cabeca = cabeca.getProximo();
			ultimo.setProximo(cabeca);
			return;
		}
		
		// Cenário difícil: excluir no meio ou no fim
		No anterior = cabeca;
		while ((anterior.getProximo() != cabeca) &&
			   (anterior.getProximo().getNumero() != numero)) {
			anterior = anterior.getProximo();
		}
		
		if (anterior.getProximo() == cabeca) {
			return; // Cenário não foi encontrado
		}
		
		anterior.setProximo(anterior.getProximo().getProximo());
	}
	
	public void imprimir() {
		No ponteiro = cabeca;
		
		if (ponteiro == null) {
			return;
		}
		
		do {
			System.out.println(ponteiro.getNumero());
			ponteiro = ponteiro.getProximo();
		} while (ponteiro != cabeca);
	}
}