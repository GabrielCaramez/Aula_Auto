public class Principal {
	public static void main(String[] args) {
		Deque objDeque = new Deque();
		
		for (int i = 0 ; i < 10 ; i++) {
			if (((int) (2 * Math.random())) == 0) {
				System.out.println("ESQ " + i);
				objDeque.entrarPelaEsquerda(i);
			} else {
				System.out.println("DIR " + i);
				objDeque.entrarPelaDireita(i);
			}
		}
		System.out.println("===================");
		for (int i = 0 ; i < 10 ; i++) {
			if (((int) (2 * Math.random())) == 0) {
				System.out.print("ESQ ");
				objDeque.sairPelaEsquerda();
			} else {
				System.out.print("DIR ");
				objDeque.sairPelaDireita();
			}
		}
	}
}