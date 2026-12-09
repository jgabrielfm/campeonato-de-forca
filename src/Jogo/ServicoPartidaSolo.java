package Jogo;

import java.util.ArrayList;
import java.util.Random;

import Excecoes.LetraInvalidaException;
import Excecoes.LetraRepetidaException;
import Excecoes.PartidaEncerradaException;
import Excecoes.SemPalavrasDisponiveisException;
import Modelo.Central;
import Modelo.Dificuldade;
import Modelo.Jogador;
import Modelo.Palavra;
import Modelo.Palpite;
import Modelo.Partida;
import Modelo.PartidaSolo;

public class ServicoPartidaSolo {
	private Central central;

	public ServicoPartidaSolo(Central central) {
		super();
		this.central = central;
	}
	
	public Palavra sortearPalavra(Jogador j, Dificuldade d) throws SemPalavrasDisponiveisException{
		ArrayList<Palavra> palavrasDisponiveis = new ArrayList<Palavra>();
		for (Palavra p : central.getPalavras()) {
			if (p.getDificuldade() == d && !j.jaViu(p.getTexto())) {
				palavrasDisponiveis.add(p);
			}
		}
		
		if (palavrasDisponiveis.isEmpty()) {
			throw new SemPalavrasDisponiveisException("Não há mais palavras disponíveis nessa dificuldade.");
		}
		
		Random random = new Random();
		int posicao = random.nextInt(palavrasDisponiveis.size());
		return palavrasDisponiveis.get(posicao);
	}
	
	public PartidaSolo iniciarPartida(Jogador j, Dificuldade d) throws SemPalavrasDisponiveisException{
		
		Palavra p = sortearPalavra(j,d);
		j.registrarPalavraVista(p.getTexto());
		
		PartidaSolo partida = new PartidaSolo(central.gerarNovoId(), j, p);
		
		partida.registrarLog("Partida iniciada");
		return partida;
	}
	
	public boolean registrarPalpite(PartidaSolo p, RodadaForca r, char l) throws LetraRepetidaException, LetraInvalidaException, PartidaEncerradaException{
		boolean pp = r.testarLetra(l);
		
		Palpite palpite = new Palpite(p.getJogador(),Character.toLowerCase(l),pp);
		p.adicionarPalpite(palpite);
		
		String resultado = pp ? "acertou" : "errou";
		p.registrarLog(p.getJogador().getLogin() + " tentou a letra " + Character.toUpperCase(l) + " e " + resultado);
		
		return pp;
	}
	
	public void finalizarPartida(PartidaSolo p, RodadaForca r, int bonusTempo) {
		int pontos = Pontuador.pontosPalavra(p.getPalavra());     
		int eficiencia = Pontuador.bonusEficiencia(r.getErros());  
		int total = Pontuador.calcularTotal(pontos, eficiencia, bonusTempo, r.venceu());

		
		p.setErros(r.getErros());
		p.setVenceu(r.venceu());
		p.setTempoBonus(bonusTempo);
		p.setPontuacao(total);
		
		p.getJogador().adicionarPontosSolo(total);
		
		p.registrarLog("Partida finalizada: " + p.getJogador().getLogin() + " " + (r.venceu() ? "venceu" : "perdeu") + " com " + total + " pontos");
	
		central.adicionarPartida(p);
	}
	
	
	
	
	
	
	
	
}
