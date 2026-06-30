package loja_de_informatica.model;

public class Mouse extends Produto{

	private String tecnologia;
	
	public Mouse(int id, String nome, int tipo, float preco, String tecnologia) {
		super(id, nome, tipo, preco);
		this.tecnologia = tecnologia;
		
	}

	
	
	public String getTecnologia() {
		return tecnologia;
	}



	public void setTecnologia(String tecnologia) {
		this.tecnologia = tecnologia;
	}


	@Override
	public void visualizar(){
		super.visualizar();
		System.out.printf("Tecnologia do Mouse: %s/n", this.tecnologia);
	}
}
