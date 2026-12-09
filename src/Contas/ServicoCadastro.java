package Contas;

import Modelo.Central;
import Modelo.Jogador;
import Modelo.Usuario;
import Excecoes.ContaInativaException;
import Excecoes.CredenciaisInvalidasException;
import Excecoes.DadosInvalidosException;
import Excecoes.EmailDuplicadoException;
import Excecoes.LoginDuplicadoException;

public class ServicoCadastro {
	private Central central;

	public ServicoCadastro(Central central) {
		this.central = central;
	}

	public Jogador cadastrarJogador(String nome, String email, String login, String senha) throws DadosInvalidosException, LoginDuplicadoException, EmailDuplicadoException {

		Validador.validarObrigatorio(nome, "nome");
		Validador.validarObrigatorio(login, "login");
		Validador.validarEmail(email);
		Validador.validarSenha(senha);

		if (central.buscarJogadorAtivoPorLogin(login) != null) {
			throw new LoginDuplicadoException("O login " + login + " já está em uso.");
		}
		if (central.buscarUsuarioPorEmail(email) != null) {
			throw new EmailDuplicadoException("O e-mail " + email + " já está em uso.");
		}

		Jogador jogador = new Jogador(central.gerarNovoId(), nome, email, senha, login);
		central.adicionarUsuario(jogador);
		return jogador;
	}
	
	public Usuario autenticar(String email, String senha) throws CredenciaisInvalidasException, ContaInativaException{
		Usuario u = central.buscarUsuarioPorEmail(email);
	    if (u == null || u.getSenha().equals(senha) == false) {
	        throw new CredenciaisInvalidasException("Email ou senha não encontrado...");
	    }
	    if (u.isAtivo() == false) {
	        throw new ContaInativaException("Conta inativada...");
	    }
	    return u;
	}
}