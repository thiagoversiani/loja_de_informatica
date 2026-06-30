package loja_de_informatica.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import loja_de_informatica.model.Produto;
import loja_de_informatica.repository.ProdutoRepository;

public class ProdutoController implements ProdutoRepository{

	private List<Produto> listaProdutos = new ArrayList<Produto>();
	int id = 0;
	
	@Override
	public void listarTodas() {
		for(var produto : listaProdutos) {
			produto.visualizar();
		}
	}

	@Override
	public void cadastrar(Produto produto) {
		listaProdutos.add(produto);
		System.out.printf("O produto com ID %d foi criado com sucesso!%n", produto.getId());
	}

	@Override
	public void procurarPorId(int id) {
		
		Optional<Produto> produto = buscarNaCollection(id);
		
		if (produto.isPresent())
			produto.get().visualizar();
		else
			System.out.printf("\nO produto com ID %d não foi encontrado!", id);
		
	}

	@Override
	public void atualizar(Produto produto) {
		
		Optional<Produto> buscaProduto = buscarNaCollection(produto.getId());
		
		if (buscaProduto.isPresent()) {
			listaProdutos.set(listaProdutos.indexOf(buscaProduto.get()), produto);
			System.out.printf("\nO produto com ID %d foi atualizado com sucesso!", produto.getId());
		}else
			System.out.printf("\nO produto com ID %d não foi encontrado!", produto.getId());
		
	}

	@Override
	public void deletar(int id) {

		Optional<Produto> produto = buscarNaCollection(id);
		
		if (produto.isPresent()) {
			if (listaProdutos.remove(produto.get()))
				System.out.printf("\nO produto número %d foi excluído com sucesso!", id);
		}else
			System.out.printf("\nO produto número %d não foi encontrado!", id);
		
	}

	// Método Auxiliar
	
		public int gerarId() {
			return ++ id;
		}
		
		public Optional<Produto> buscarNaCollection(int id){
			for(var produto : listaProdutos) {
				if (produto.getId() == id)
					return Optional.of(produto);
			}
			
			return Optional.empty();
		}

}
