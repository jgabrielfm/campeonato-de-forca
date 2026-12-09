package Contas;

import java.util.ArrayList;
import java.util.Comparator;

import Modelo.Aviso;
import Modelo.Central;
import Modelo.Jogador;
import Modelo.StatusAviso;
import Excecoes.DadosInvalidosException;

public class ServicoAvisos {

    private Central central;

    public ServicoAvisos(Central central) {
        this.central = central;
    }
    
    public int enviarAviso(String titulo, String mensagem, Jogador destinatario) throws DadosInvalidosException{
    	int contagem = 0;
    	if (titulo == null || titulo.trim().isEmpty()) {
    		throw new DadosInvalidosException("O título do aviso é obrigatório.");
    	}
    	if (mensagem == null || mensagem.trim().isEmpty()) {
    		throw new DadosInvalidosException("A mensagem do aviso é obrigatória.");
    	}
    	if (destinatario == null) {
    		for (Jogador j : central.listarJogadores()) {
    			if (j.isAtivo()) {
    				central.adicionarAviso(new Aviso(titulo, mensagem, j));
    				contagem += 1;
    			}
    		}
    		return contagem;
    	}
    	if (!destinatario.isAtivo()) {
    		throw new DadosInvalidosException("O usuário não está ativo!");
    	}
    	central.adicionarAviso(new Aviso(titulo, mensagem, destinatario));
    	contagem += 1;
    	
    	return contagem;
    	
    }
    
    public ArrayList <Aviso> listarAvisos(Jogador jogador) {
    	
    	ArrayList <Aviso> avisosDoJogador = new ArrayList<>();
    	
    	for (Aviso aviso : central.getAvisos()) {
    		if (aviso.getDestinatario() != null && aviso.getDestinatario().equals(jogador)) {
    			avisosDoJogador.add(aviso);
    		}
    	}
    	avisosDoJogador.sort(Comparator.comparing(Aviso::getDataEnvio).reversed());
    	return avisosDoJogador;

    }
    
    public int contarNaoLidos(Jogador jogador) {
    	int contagem = 0;
    	for (Aviso aviso : listarAvisos(jogador)) {
    		if (aviso != null && aviso.getStatus() == StatusAviso.ENVIADO) {
    			contagem += 1;
    		}
    	}
    	return contagem;
    }
    
    public void marcarComoLido(Aviso aviso) {
    	if (aviso == null) {
    		return;
    	}
    	if (aviso.getStatus() != StatusAviso.LIDO) {
    		aviso.marcarComoLido();
    	}
    }
    
}


