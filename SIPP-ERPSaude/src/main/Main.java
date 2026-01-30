package main;

import model.*;
import service.FuncionarioService;
import repository.FuncionarioRepository;

public class Main {
	public static void main(String [] args) {
		//vamos criar o repositorio
		FuncionarioRepository repo = new FuncionarioRepository();
		FuncionarioService service = new FuncionarioService(repo);
		
		
		//vamos criar os funcionario com dados
		Funcionario f1 = new Funcionario(
				"ANA ROSA", "046.685.856.58", 30, "(75)985625154)",
				" RUA A, CAM B", 1, 1500.00, TipoFuncionario.ADMINISTRATIVO);
	
		Funcionario f2 = new Funcionario(
			"EDU DIAS", "055.685.856.58", 48, "(74)985625154)",
			" RUA A, CAM B", 2, 5000.00, TipoFuncionario.MEDICO);
		
		Funcionario f3 = new Funcionario(
				"Nei Rios", "045.685.542-51",18, "(75)985641241", 
				"rua l - 20 - feira", 3, 900.00, TipoFuncionario.TERCERIZADO);

		// chama o metodo de validar do service, onde cadastro nao pode ser duplicado
		service.cadastrar(f1);
		service.cadastrar(f2);
		service.cadastrar(f3);
		
		
	    // 4. Listar funcionários
        System.out.println("=== LISTA DE FUNCIONÁRIOS ===");
        for (Funcionario f: repo.listar()) {
            System.out.println(
                "Matrícula: " + f.getMatricula() +
                " | Nome: " + f.getNome() +
                " | Tipo: " + f.getTipo()
            );
       
        } 
        System.out.println();
        // chama o metodo de burcar cadastro
        Funcionario buscado = service.buscarPorMatricula(1);

        if (buscado != null) {
            System.out.println("Encontrado: " + buscado.getNome());
            System.out.println();
        }
     // chama o metodo de excluir cadastro
        Funcionario f = service.buscarPorMatricula(2);

        if (f != null) {
            service.remover(2);
            System.out.println("Funcionário " + f.getNome() + " removido com sucesso!");
        } else {
            System.out.println("Funcionário não encontrado");
        }
	}
}
