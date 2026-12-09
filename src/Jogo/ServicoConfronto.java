package Jogo;

import Modelo.Central;
import Modelo.Confronto;
import Modelo.Jogador;
import Modelo.Palavra;
import Modelo.Usuario;

import java.util.ArrayList;

import Excecoes.ContaInativaException;        
import Excecoes.CredenciaisInvalidasException; 
import Excecoes.DadosInvalidosException;     
import Excecoes.SemPalavrasDisponiveisException;    

public class ServicoConfronto {
	private Central central;

	public ServicoConfronto(Central central) {
		this.central = central;
	}

	public Jogador autenticarAdversario(String email, String senha, Jogador jogador) throws CredenciaisInvalidasException, ContaInativaException, DadosInvalidosException {

		Usuario u = central.buscarUsuarioPorEmail(email);

		if (u == null || (u instanceof Jogador) == false || u.getSenha().equals(senha) == false) {
				throw new CredenciaisInvalidasException("E-mail ou senha inválidos.");
		}

		if (u.isAtivo() == false) {
			throw new ContaInativaException("Conta inativada.");
		}

		if (u.equals(jogador)) {
			throw new DadosInvalidosException("O adversário não pode ser você mesmo.");
		}

		return (Jogador) u;
	}
	
	public Palavra[] sortearDuasPalavras(Jogador j1, Jogador j2) throws SemPalavrasDisponiveisException{
		
		ArrayList<Palavra> naoVistas = new ArrayList<>();
		for (Palavra p: central.getPalavras()) {
			if (!j1.jaViu(p.getTexto()) && !j2.jaViu(p.getTexto())) {
				naoVistas.add(p);
			}
		}
		
		ArrayList<Palavra[]> pares = new ArrayList<Palavra[]>();
		for (int i = 0; i < naoVistas.size(); i++) {
			for (int j = i + 1; j < naoVistas.size(); j++) {
				Palavra a = naoVistas.get(i);
				Palavra b = naoVistas.get(j);
				if (a.getDificuldade() == b.getDificuldade() && a.getQuantidadeLetras() == b.getQuantidadeLetras()) {
					pares.add(new Palavra[] { a, b });
				}
			}
		}
		
		if (pares.isEmpty()) {
			throw new SemPalavrasDisponiveisException("Não há palavras disponíveis para os dois jogadores.");
		}
		
		int posicao = (int) (Math.random() * pares.size());
		Palavra[] sorteado = pares.get(posicao);
		
		
		for (Palavra p : sorteado) {
			j1.registrarPalavraVista(p.getTexto());
			j2.registrarPalavraVista(p.getTexto());
		}
		
		return sorteado;
	}
	
	public ControleConfronto iniciarConfronto(Jogador j1, Jogador j2) throws SemPalavrasDisponiveisException {
		Palavra[] palavras = sortearDuasPalavras(j1, j2);

		Confronto confronto = new Confronto(central.gerarNovoId(), j1, j2);
		confronto.registrarLog("Confronto iniciado: " + j1.getNome() + " x " + j2.getNome());

		return new ControleConfronto(confronto, palavras);
	}
	
	public void finalizarConfronto(ControleConfronto controle) {
		Confronto confronto = controle.getConfronto();
		Jogador j1 = confronto.getJogador1();
		Jogador j2 = confronto.getJogador2();

		int total1 = confronto.getTotalJogador1();
		int total2 = confronto.getTotalJogador2();

		if (total1 > total2) {
			confronto.setVencedor(j1);
			j1.adicionarPontosCompetitivos(3); 
		} else if (total2 > total1) {
			confronto.setVencedor(j2);
			j2.adicionarPontosCompetitivos(3);
		} else {
			confronto.setVencedor(null); 
			j1.adicionarPontosCompetitivos(1);
			j2.adicionarPontosCompetitivos(1);
		}

		confronto.registrarLog("Confronto finalizado: " + confronto.getResultado() + " (" + j1.getNome() + " " + total1 + " x " + total2 + " " + j2.getNome() + ")");

		central.adicionarPartida(confronto);
	}
}