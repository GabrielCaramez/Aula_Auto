import java.util.Scanner;

public class Principal {
	public static void main(String[] args) {
		// Declaração de variáveis
		Scanner leitor = new Scanner(System.in);
		Lista objLista = new Lista();
		int opcao = 0;
		
		// Processamento
		while (opcao != 5) {
			System.out.println("+============================+");
			System.out.println("|       Menu de Opções       |");
			System.out.println("+============================+");
			System.out.println("|    1 - Inserir             |");
			System.out.println("|    2 - Excluir             |");
			System.out.println("|    3 - Imprimir            |");
			System.out.println("|    4 - Cem mil             |");
			System.out.println("|    5 - Sair                |");
			System.out.println("+============================+");
			System.out.print("Digite a sua opção: ");
			opcao = leitor.nextInt();
			
			switch(opcao) {
				case 1:
					System.out.print("Digite um número: ");
					objLista.inserir(leitor.nextInt());
					break;
				case 2:
					System.out.print("Digite um número: ");
					objLista.excluir(leitor.nextInt());
					break;
				case 3:
					objLista.imprimir();
					break;
				case 4:
					for (int i = 0 ; i < 100000 ; i++)
					objLista.inserir(i);
					break;
			}
		}
		leitor.close();
	}
}