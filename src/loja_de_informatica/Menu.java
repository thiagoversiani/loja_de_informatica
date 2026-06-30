package loja_de_informatica;

import java.util.InputMismatchException;
import java.util.Optional;
import java.util.Scanner;

import loja_de_informatica.controller.ProdutoController;
import loja_de_informatica.model.Mouse;
import loja_de_informatica.model.Notebook;
import loja_de_informatica.model.Produto;


public class Menu {
	
	public static Scanner leia = new Scanner(System.in);
	private static final ProdutoController produtoController = new ProdutoController();
	public static void main(String[] args) {


		int opcao;

		criarProdutosTeste();
		
		while (true) {

			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("                GENERATION INFORMÁTICA               ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("            1 - Criar Produto                          ");
			System.out.println("            2 - Listar todos os Produtos               ");
			System.out.println("            3 - Buscar Produto por ID              ");
			System.out.println("            4 - Atualizar dados do Produto             ");
			System.out.println("            5 - Apagar Produto                         ");
			System.out.println("            0 - Sair                                 ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("Entre com a opção desejada:                          ");
			System.out.println("                                                     ");

			try {
				opcao = leia.nextInt();
				leia.nextLine();
			} catch (InputMismatchException e) {
				opcao = -1;
				System.out.println("\nDigite um número inteiro entre 0 e 5");
				leia.nextLine();
			}

			if (opcao == 0) {
				System.out.println("\nGENERATION INFORMATICA - Encontre o que precisa para seu computador aqui!");
				sobre();
                 leia.close();
				System.exit(0);
			}

			switch (opcao) {
				case 1:
					System.out.println("Criar Produto\n\n");
					cadastrarProduto();
					keyPress();
					break;
				case 2:
					System.out.println("Listar todos os Produtos\n\n");
					listarProdutos();
					keyPress();
					break;
				case 3:
					System.out.println("Consultar dados do Produto - por ID\n\n");
					procurarProdutoPorId();
					keyPress();
					break;
				case 4:
					System.out.println("Atualizar dados do Produto\n\n");
					atualizarProduto();
					keyPress();
					break;
				case 5:
					System.out.println("Apagar o Produto\n\n");
					deletarProduto();
					keyPress();
					break;
				
				default:
					System.out.println("\nOpção Inválida!\n");
					keyPress();
					break;
			}
		}
	}
    
	public static void sobre() {
		System.out.println("\n*********************************************************");
		System.out.println("Projeto Desenvolvido por: Thiago José Nascimento Versiani");
		System.out.println("Generation Brasil - thiagoversi@gmail.com");
		System.out.println("https://github.com/thiagoversiani");
		System.out.println("*********************************************************");
	}
	
	public static void keyPress() {
		System.out.println( "\n\nPressione Enter para continuar...");
		leia.nextLine();
	}
	
	public static void criarProdutosTeste() {
		produtoController.cadastrar(
				new Notebook(produtoController.gerarId(), "Notebook Dell Inspiron Full HD SSD", 1, 5000.00f, "Intel Core i5"));
		produtoController.cadastrar(
				new Mouse(produtoController.gerarId(), "Logitech M330 Silent Plus", 2, 110.00f, "Sem fio (Wireless)"));
	}

	public static void listarProdutos() {
		produtoController.listarTodas();
	}

	public static void cadastrarProduto() {


		System.out.println("Digite o nome do Produto: ");
		String nome = leia.nextLine();

		System.out.println("Digite o tipo do Produto (1 - Notebook | 2 - Mouse): ");
		int tipo = leia.nextInt();

		System.out.println("Digite o preço do Produto: ");
		float preco = leia.nextFloat();

		switch (tipo) {
		case 1 -> {
			System.out.println("Digite o processador do Notebook: ");
			String processador = leia.nextLine();
			leia.nextLine();

			produtoController.cadastrar(new Notebook(produtoController.gerarId(), nome, tipo, preco, processador));
		}
		case 2 -> {
			System.out.println("Digite a tecnologia do Mouse: ");
			String tecnologia = leia.nextLine();
			leia.nextLine();

			produtoController.cadastrar(new Mouse(produtoController.gerarId(), nome, tipo, preco, tecnologia));
		}
		default -> System.out.println( "Tipo do Produto inválido!" );
		}

	}

	public static void procurarProdutoPorId() {

		System.out.println("Digite o ID do Produto: ");
		int id = leia.nextInt();
		leia.nextLine();

		produtoController.procurarPorId(id);

	}

	public static void deletarProduto() {

		System.out.println("Digite o ID do Produto: ");
		int id = leia.nextInt();
		leia.nextLine();

		Optional<Produto> produto = produtoController.buscarNaCollection(id);

		if (produto.isPresent()) {

			// Confirmação da exclusão

			System.out.printf("\nTem certeza que você deseja excluir o Produto com ID %d (S/N)?", id);
			String confirmacao = leia.nextLine();

			if (confirmacao.equalsIgnoreCase("S"))
				produtoController.deletar(id);
			else
				System.out.println("\nOperação cancelada!");

		} else {
			System.out.printf("\nO Produto com ID %d não foi encontrado!", id);
		}

	}

	public static void atualizarProduto() {

		System.out.println("Digite o ID do Produto: ");
		int id = leia.nextInt();
		leia.nextLine();

		Optional<Produto> produto = produtoController.buscarNaCollection(id);

		if (produto.isPresent()) {

			// Obtém os dados atuais do Produto
			String nome = produto.get().getNome();
			int tipo = produto.get().getTipo();
			float preco = produto.get().getPreco();

			
			// Atualiza o nome ou mantém o valor atual
			System.out.printf("Nome atual: %s"
					+ "%nDigite o novo nome do produto (Pressione ENTER para manter o valor atual)", nome);
			String entrada = leia.nextLine();

			nome = entrada.isEmpty() ? nome : entrada;
			
			// Atualiza o preço ou mantém o valor atual
			System.out.printf("Preço atual: %.2f"
					+ "%nDigite o novo preço (Pressione ENTER para manter o valor atual)", preco);
			entrada = leia.nextLine();

			preco = entrada.isEmpty() ? preco : Float.parseFloat(entrada.replace(",","."));
			
			switch(tipo) {
				case 1 ->{
					Notebook produtoNotebook = (Notebook) produto.get();
					String processador = produtoNotebook.getProcessador();
					
					// Atualiza o processador ou mantém o valor atual
					System.out.printf("Processador atual: %s"
							+ "%nDigite o novo processador (Pressione ENTER para manter o valor atual)", processador);
					entrada = leia.nextLine();
	
					processador = entrada.isEmpty() ? processador : entrada;
					
					produtoController.atualizar(new Notebook(id, nome, tipo, preco, processador));
					
				}
				case 2 -> {
					Mouse produtoMouse = (Mouse) produto.get();
					String tecnologia = produtoMouse.getTecnologia();
					
					// Atualiza a tecnologia ou mantém o valor atual
					System.out.printf("Tecnologia atual: %s"
							+ "%nDigite o nova tecnologia do Mouse "
							+ "(Pressione ENTER para manter o valor atual)", tecnologia);
					entrada = leia.nextLine();
	
					tecnologia = entrada.isEmpty() ? tecnologia : entrada;					
					produtoController.atualizar(new Mouse(id, nome, tipo, preco, tecnologia));
				}
				default -> System.out.println("Tipo da Produto é inválido!");
			}

		} else {
			System.out.printf("\nA Produto de id %d não foi encontrado!", id);
		}

	}
}