package model;

public class Funcionario extends Pessoa{
	
	private int matricula;
	private double salario;
	private TipoFuncionario tipo;
	
	
	public Funcionario (String nome, String cpf, int idade, String telefone,
			String endereco, int matricula, double salario, TipoFuncionario tipo) {
		
		super(nome, cpf, idade, telefone, endereco);
				
		this.matricula = matricula;
		this.salario = salario;
		this.tipo = tipo;
	}
	
	public int getMatricula() {
		return matricula;
	}

	public void setMatricula(int matricula) {
		this.matricula = matricula;
	}
	
	public double getSalario() {
		return salario;
	}
	
	public void setSalario(double salario) {
		this.salario = salario;
	}
	
	public TipoFuncionario getTipo() {
		return tipo;
	}
	
	public void setTipo(TipoFuncionario tipo) {
		this.tipo = tipo;
	}
	
}
