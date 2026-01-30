package repository;

import java.util.ArrayList;
import model.Funcionario;



public class FuncionarioRepository {
	
	private ArrayList<Funcionario> funcionarios;
	
	public FuncionarioRepository() {
		
		funcionarios = new ArrayList<>();
		
	}
	//metodo para adicionar funcionarios na lista
	public void adicionar (Funcionario funcionario) {
		funcionarios.add(funcionario);
	}
	
	public ArrayList<Funcionario> listar(){
		return funcionarios;
	}
	
	public Funcionario buscarPorMatricula(int matricula) {
		for (Funcionario f : funcionarios ) {
			if (f.getMatricula() == matricula) {
				return f;
			}
			
		}
		return null;
	}
	public boolean remover(int matricula) {
		Funcionario f = buscarPorMatricula(matricula);
		if (f != null) {
			funcionarios.remove(f);
			return true;
		}
			return false;
	}

}
