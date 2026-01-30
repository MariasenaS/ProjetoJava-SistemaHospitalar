package model;

public class Paciente extends Pessoa {
	
	//atributo do paciente
	private String numProntuario;
	private String convenio;
	
	//construtor 
	
	public Paciente(String nome, String cpf, int idade, String telefone, String endereco, 
			String nuPprontuario, String convenio) {
	// chamar o construtor da classe Pessoa
		super(nome, cpf, idade, telefone, endereco);
		
		this.numProntuario = numProntuario;
		this.convenio = convenio;
	}

	// métodos get set
	public String getNumProntuario() {
		return numProntuario;
	}
	
	public void setNumProntuario(String numprontuario) {
	this.numProntuario = numProntuario;
	}
	
	public String getConvenio() {
		return convenio;
	}
	
	public void setConvenio(String convenio) {
		this.convenio = convenio;
	}
}
