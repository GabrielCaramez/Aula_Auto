public class DequeBancario {
	// Propriedades da classe
	private No filaNormal = null;
	private No filaPreferencial = null;
	
	// Métodos da classe
	public void entrar(boolean normal, int numero) {
		if (normal) {
			filaNormal = new No(numero, filaNormal);
		} else {
			filaPreferencial = new No(numero, filaPreferencial);
		}
	}
	
	private No sair(No fila) {
		// Cenário MUITO fácil: fila vazia
		if (fila == null) {
			return null;
		}
		
		// Cenário fácil: fila só tem um único nó
		if (fila.getProximo() == null) {
			System.out.println(fila.getNumero());
			return null;
		}
		
		// Cenário difícil: fila tem mais de um nó
		No penultimo = fila;
		while (penultimo.getProximo().getProximo() != null) {
			penultimo = penultimo.getProximo();
		}
		System.out.println(penultimo.getProximo().getNumero());
		penultimo.setProximo(null);
		return fila;
	}
	
	private int contador = 0;
	public void atender() {
		// Cenário MUITO fácil: ambas filas vazias
		if ((filaNormal == null) && (filaPreferencial == null)) {
			contador = 0;
			return;
		}
		
		// Cenário fácil: só tem gente na fila normal
		if (filaPreferencial == null) {
			filaNormal = sair(filaNormal);
			contador = 0;
			return;
		}
		
		// Cenário fácil: só tem gente na fila preferencial
		if (filaNormal == null) {
			filaPreferencial = sair(filaPreferencial);
			contador = 0;
			return;
		}
		
		// Cenário difícil: tem gente em ambas filas
		if (contador < 3) {
			filaPreferencial = sair(filaPreferencial);
			contador++;
		} else {
			filaNormal = sair(filaNormal);
			contador = 0;
		}
	}
}