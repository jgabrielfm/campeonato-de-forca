package Contas;

import java.util.Random;

import Modelo.Central;
import Modelo.Usuario;
import Excecoes.UsuarioNaoEncontradoException;
import java.io.IOException;
import jakarta.mail.MessagingException;
import Excecoes.CodigoInvalidoException;
import Excecoes.DadosInvalidosException;


public class ServicoSenha {

	private Central central;
	
	public ServicoSenha(Central central) {
		this.central = central;
	}
	
	public void solicitarRecuperacao(String email) throws UsuarioNaoEncontradoException, IOException, MessagingException {
		
		Usuario usuario = central.buscarUsuarioPorEmail(email);
		
		if (usuario == null) {
			throw new UsuarioNaoEncontradoException("Usuario não encontrado");
		}
		
		Random random = new Random();
		
		int codigo = random.nextInt(900000) + 100000;

		usuario.setCodigoRecuperacao(String.valueOf(codigo));
		
		new ServicoEmail().enviarEmail(email,  "Recuperação de senha", "Seu código de recuperação é: " + codigo);
	}
	
	
	public void redefinirSenha(String email, String codigoDigitado, String novaSenha) throws UsuarioNaoEncontradoException, CodigoInvalidoException, DadosInvalidosException {
		
		Usuario usuario = central.buscarUsuarioPorEmail(email);
		
		if (usuario == null) {
			throw new UsuarioNaoEncontradoException("Usuario nao encontrado");
		}
		
		if (usuario.getCodigoRecuperacao() == null ||
			!usuario.getCodigoRecuperacao().equals(codigoDigitado)) {
				
			throw new CodigoInvalidoException("Codigo invalido");
		}
		
		Validador.validarSenha(novaSenha);
		
		usuario.setSenha(novaSenha);
		
		usuario.setCodigoRecuperacao(null);
	}
}


