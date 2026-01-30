package service;

import model.Funcionario;
import repository.FuncionarioRepository;

public class FuncionarioService{

    private FuncionarioRepository repo;

    //construtor
    public FuncionarioService(FuncionarioRepository repo) {
        this.repo = repo;
    }


    // realizar cadastro com validação
    public void cadastrar(Funcionario funcionario) {

        if (funcionario == null) {
            throw new IllegalArgumentException("Funcionário inválido");
        }

        if (funcionario.getSalario() <= 0) {
            throw new IllegalArgumentException("Salário deve ser maior que zero");
        }

        if (repo.buscarPorMatricula(funcionario.getMatricula()) != null) {
            throw new IllegalArgumentException("Matrícula já cadastrada");
        }

        repo.adicionar(funcionario);
        
        
    }    // Pesquisar cadastro  por matrícula
    public Funcionario buscarPorMatricula(int matricula) {
        return repo.buscarPorMatricula(matricula);
    }

    // remover cadastro por matrícula
    public boolean remover(int matricula) {

        Funcionario funcionario = repo.buscarPorMatricula(matricula);

        if (funcionario == null) {
            return false;
        }

        return repo.remover(matricula);
    }
    
}


