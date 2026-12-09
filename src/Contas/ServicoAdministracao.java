package Contas;
import Modelo.Central;
import Excecoes.DadosInvalidosException;
import Modelo.Administrador;
import Modelo.Jogador;
import Modelo.Usuario;
import java.util.ArrayList;
import Excecoes.LoginDuplicadoException;
import Excecoes.EmailDuplicadoException;

public class ServicoAdministracao {
	
	private Central central;
	
	public ServicoAdministracao(Central central) {
		this.central = central;
	}
	
	public boolean isPrimeiroAcesso() {
		return !central.existeUsuarioCadastrado();
	}
	
	public Administrador adicionarAdministrador(String nome, String email, String senha) 
		throws DadosInvalidosException {
			
	if (!isPrimeiroAcesso()) {
		throw new DadosInvalidosException(
				"Já existe usuario cadastrado: o administrador só pode ser cadastrado no primeiro acesso");
	}
	
	Validador.validarObrigatorio(nome, "nome");
	Validador.validarObrigatorio(email, "email");
	Validador.validarEmail(email);
	Validador.validarObrigatorio(senha, "senha");
	Validador.validarSenha(senha);
	
	Administrador administrador = new Administrador(central.gerarNovoId(), nome, email, senha);
	central.adicionarUsuario(administrador);
	return administrador;
		}
	
	public ArrayList<Jogador> listarJogadores(String filtro) {
		String f = (filtro == null) ? "" : filtro.trim().toLowerCase();
		
		ArrayList<Jogador> resultado = new ArrayList<Jogador>();
		for (Jogador j : central.listarJogadores()) {
			if (f.isEmpty()
					|| j.getNome().toLowerCase().contains(f)
					|| j.getLogin().toLowerCase().contains(f)) {
				resultado.add(j);
			}
		}
		
		for (int i = 0; i < resultado.size() - 1; i++) {
			for (int k = 0; k < resultado.size() - 1; k++) {
				String loginAtual = resultado.get(k).getLogin();
				String loginSeguinte = resultado.get(k + 1).getLogin();
				if (loginAtual.compareTo(loginSeguinte) > 0) {
					Jogador temp = resultado.get(k);
					resultado.set(k, resultado.get(k + 1));
					resultado.set(k + 1, temp);
				}
			}
		}
		
		return resultado;
	}
	
	public void editarJogador(Jogador jogador, String nome, String login, String email) throws LoginDuplicadoException, EmailDuplicadoException, DadosInvalidosException {
	
		Validador.validarObrigatorio(nome, "Nome");
	    Validador.validarObrigatorio(login, "Login");
	    Validador.validarObrigatorio(email, "E-mail");
	    Validador.validarEmail(email);
		    
	    Jogador outroLogin = central.buscarJogadorAtivoPorLogin(login);
	    if (outroLogin != null && outroLogin != jogador) {
	        throw new LoginDuplicadoException("Já existe outro jogador ativo com esse login");
	    }
	    Usuario outroEmail = central.buscarUsuarioPorEmail(email);
	    if (outroEmail != null && outroEmail != jogador) {
	        throw new EmailDuplicadoException("Já existe outro usuário com esse e-mail");
	    }

	    jogador.setNome(nome);
	    jogador.setLogin(login);
	    jogador.setEmail(email);
	}
	
	public void inativarJogador(Jogador jogador) {
	    jogador.setAtivo(false);
	}
}
