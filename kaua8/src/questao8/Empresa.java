package questao8;

import java.util.ArrayList;
import java.util.List;
public class Empresa {
		
	private String nome;
	private List <Funcionario> funcionarios = new ArrayList<>();
	
	poublic Empresa(String nome) {
		this.nome = nome;
	}
	
	public void adicionarFuncionario(Funcionario funcionario) {
		funcionarios.add(funcionario);
	}
	
	public double calcularFolhaPagamento() {
		double total = 0;
				for (Funcionario f: funcionarios) {
					total += f.getSalario();
				}
				return total;
	}
	public List <Funcionario> getFuncionario(){
		return funcionarios;
	}
}
