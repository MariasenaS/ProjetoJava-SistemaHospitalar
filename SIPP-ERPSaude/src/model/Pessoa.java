package model;

public class Pessoa {
	
	//criar atributos privados para proteger os dados das pessoas
	
	private String nome;
	private String cpf;
	private int idade;
	private String telefone;
	private String endereco;
	
	//criar construtor para receber todos os paramentro(valores) para iniciar o objeto
	
	public Pessoa (String nome, String cpf, int idade, String telefone, String endereco) {
	//informar que o atributo vai receber o valor do paramentro nome
		
		this.nome = nome;
		this.cpf = cpf;
		this.idade = idade;
		this.telefone = telefone;
		this.endereco = endereco;
	}
	
	//Métodos get e set
	
	public String getNome() {
		return nome;	
	}
	
	public void setNome(String nome) {
		this.nome=nome;
	}

	public String getCpf() {
		return cpf;
	}
	
	public void setCpf(String cpf) {
		this.cpf = cpf;
	}
	
	public int getIdade() {
		return idade;
	}
	
	public void setIdade(int idade) {
		this.idade = idade;
	}
	
	public String getTelefone() {
		return telefone;
	}
	
	public void setTelefone( String telefone) {
		this.telefone= telefone;
	}
	
	public String getEndereco() {
		return endereco; 
	} 
	
	public void setEndereco( String endereco) {
		this.endereco = endereco;
	}
}
