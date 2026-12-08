public class Principal {
	public static void main(String[] args) {
		Fila objFila = new Fila();
		for (int i = 0 ; i < 100000 ; i++) {
			objFila.entrar(i);
		}
		for (int i = 0 ; i <= 100000 ; i++) {
			objFila.sair();
		}
		
		Pilha objPilha = new Pilha();
		for (int i = 0 ; i < 21400000 ; i++) {
			objPilha.push(i);
		}
		for (int i = 0 ; i <= 21400000 ; i++) {
			objPilha.pop();
		}
	}
}