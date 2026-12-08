public class MatrizEsparsa {
	// Propriedades da classe
	private Diretor cabeca = null;
	private int modulo = 0;
	
	// Método construtor cheio da classe
	public MatrizEsparsa(int modulo) {
		this.modulo = modulo;
	}
	
	// Métodos da classe
	private Diretor procurarDiretor(int numero) {
		int resto = (numero % modulo);
		
		Diretor ponteiro = cabeca;
		while ((ponteiro != null) && (ponteiro.getResto() != resto)) {
			ponteiro = ponteiro.getProximoDiretor();
		}
		
		// Cenário de resto encontrado
		if (ponteiro != null) {
			return ponteiro;
		}
		
		// Cenário de resto NÃO encontrado
		cabeca = new Diretor(resto, null, cabeca);
		return cabeca;
	}
	
	public void inserir(int numero) {
		Diretor ponteiroDiretor = procurarDiretor(numero);
		
		ponteiroDiretor.setProximoNo(new No(numero,
									 ponteiroDiretor.getProximoNo()));
	}
	
	public void excluir(int numero) {
		Diretor ponteiroDiretor = procurarDiretor(numero);
		
		// Cenário MUITO fácil: lista vazia
		if (ponteiroDiretor.getProximoNo() == null) {
			return;
		}
		
		// Cenário fácil: excluir o primeiro
		if (ponteiroDiretor.getProximoNo().getNumero() == numero) {
			ponteiroDiretor.setProximoNo(ponteiroDiretor.getProximoNo()
														.getProximo());
			return;
			
		}
		
		// Procura do número a ser excluído
		No anterior = ponteiroDiretor.getProximoNo();
		while ((anterior.getProximo() != null) &&
			   (anterior.getProximo().getNumero() != numero)) {
			anterior = anterior.getProximo();
		}
		
		// Cenário difícil: o número NÃO foi encontrado
		if (anterior.getProximo() == null) {
			return;
		}
		
		// Cenário difícil: o número foi encontrado
		anterior.setProximo(anterior.getProximo().getProximo());
	}
	
	public void imprimir() {
		System.out.println("Resto \t Números");
		Diretor ponteiroDiretor = cabeca;
		while (ponteiroDiretor != null) {
			System.out.print(ponteiroDiretor.getResto() + " \t ");
			No ponteiroNo = ponteiroDiretor.getProximoNo();
			while (ponteiroNo != null) {
				System.out.print(ponteiroNo.getNumero() + ", ");
				ponteiroNo = ponteiroNo.getProximo();
			}
			System.out.println();
			ponteiroDiretor = ponteiroDiretor.getProximoDiretor();
		}
	}
}