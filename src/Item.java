
public class Item {
	private int codigo;
	private String nome;
	private double preco;
	
	public Item (String nome, double preco,int codigo) {
		this.setNome(nome);
		this.setPreco(preco);
		this.setCodigo(codigo);
	}

	double getPreco() {
		return preco;
	}

	private void setPreco(double preco) {
		this.preco = preco;
	}

	String getNome() {
		return nome;
	}

	private void setNome(String nome) {
		this.nome = nome;
	}
	public void apresentar() {
		System.out.println("Nome do item: "+nome+", Preço: R$ "+preco+", Código do Item: "+codigo);
	}

	int getCodigo() {
		return codigo;
	}

	private void setCodigo(int codigo) {
		this.codigo = codigo;
	}
	
}
