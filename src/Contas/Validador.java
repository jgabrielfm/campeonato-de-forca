package Contas;
import Excecoes.DadosInvalidosException;

public class Validador {
	
	public static void validarObrigatorio(String valor, String nomeCampo) 
			throws DadosInvalidosException {
		if (valor == null || valor.trim().isEmpty()) {
			throw new DadosInvalidosException("O campo " + nomeCampo + " é obrigatorio");
		}
	}
	
	public static void validarEmail(String email)
			throws DadosInvalidosException {
		if (email == null) {
			throw new DadosInvalidosException("E-mail inválido");
		}
		
		int posicaoArroba = email.indexOf("@");
		
		if (posicaoArroba == -1 || email.indexOf(".", posicaoArroba) == -1) {
			throw new DadosInvalidosException(
					"E-mail invalido: precisa ter @ e um ponto deepois do @");
		}
	}
	
	public static void validarSenha(String senha) 
			throws DadosInvalidosException {
		if (senha == null || senha.length() < 6) {
			throw new DadosInvalidosException("A senha deve ter pelo menos 6 caracteres");
		}
	}
}
