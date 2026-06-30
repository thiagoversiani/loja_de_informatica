package loja_de_informatica.model;

public class Notebook extends Produto{
	
	private String processador;
	
	public Notebook(int id, String nome, int tipo, float preco, String processador) {
		super(id, nome, tipo, preco);
		this.processador = processador;
	}

	public String getProcessador() {
		return processador;
	}

	public void setProcessador(String processador) {
		this.processador = processador;
	}

	
	@Override
	public void visualizar(){
		super.visualizar();
		System.out.printf("Nome do Processador: %s/n", this.processador);
	}
}
