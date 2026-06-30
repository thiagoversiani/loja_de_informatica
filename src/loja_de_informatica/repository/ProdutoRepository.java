package loja_de_informatica.repository;

import loja_de_informatica.model.Produto;

public interface ProdutoRepository {

	// CRUD
		public void listarTodas();
		public void cadastrar(Produto produto);
		public void procurarPorNumero(int id);
		public void atualizar(Produto produto);
		public void deletar(int id);
}
