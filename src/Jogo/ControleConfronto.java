package Jogo;

import Modelo.Confronto;
import Modelo.Jogador;
import Modelo.Palavra;
import Modelo.Palpite;
import Modelo.Rodada;
import Excecoes.LetraInvalidaException;
import Excecoes.LetraRepetidaException;
import Excecoes.PartidaEncerradaException;

public class ControleConfronto {
	private Confronto confronto;
	private Palavra[] palavras;
	private int numRodada;
	private RodadaForca motor;
	private Jogador jogadorDaVez;
	private int errosJ1;
	private int errosJ2;
	private boolean terminouRodada;
	private boolean acabou; 
	
	public ControleConfronto(Confronto confronto, Palavra[] palavras) {
		this.confronto = confronto;
		this.palavras = palavras;
		this.numRodada = 1;
		this.acabou = false;
		this.terminouRodada = false;
		iniciarRodada();
	}
	
	//GETTERS
	public int getErrosTotais() { 
		return errosJ1 + errosJ2; 
	}
	public Jogador getJogadorDaVez() { 
		return jogadorDaVez;
	}
	public int getNumRodada() { 
		return numRodada; 
	}
	public RodadaForca getMotor() { 
		return motor;
	}
	public boolean terminouRodada() { 
		return terminouRodada; 
	}
	public boolean confrontoAcabou() { 
		return acabou; 
	}
	public Confronto getConfronto() { 
		return confronto; 
	}
	
	private void iniciarRodada() {
		Palavra p = palavras[numRodada-1];

		if (numRodada == 1) {
			jogadorDaVez = confronto.getJogador1();
		} else {
			jogadorDaVez = confronto.getJogador2();
		}
		
		motor = new RodadaForca(p);
		errosJ1 = 0;
		errosJ2 = 0;
		
		Rodada r = new Rodada(p, jogadorDaVez);
		if (numRodada == 1) {
			confronto.setRodada1(r);
		} else {
			confronto.setRodada2(r);
		}
	}
	
	private Rodada rodadaAtual() {
		if (numRodada == 1) {
			return confronto.getRodada1();
		}
		return confronto.getRodada2();
	}
	
	public boolean palpitar(char letra, int bonusTempo) throws PartidaEncerradaException, LetraInvalidaException, LetraRepetidaException {
		if (acabou) {
			throw new PartidaEncerradaException("O confronto já terminou.");
		}
		terminouRodada = false;

		boolean acertou = motor.testarLetra(letra);

		rodadaAtual().adicionarPalpite(new Palpite(jogadorDaVez, Character.toLowerCase(letra), acertou));

		if (!acertou) {
			if (jogadorDaVez.equals(confronto.getJogador1())) {
				errosJ1++;
			} else {
				errosJ2++;
			}
		}

		if (motor.venceu()) {
			finalizarRodada(jogadorDaVez, bonusTempo);
		} else if (motor.perdeu()) {
			finalizarRodada(null, 0);
		} else if (!acertou) {
			passarVez();
		}
		return acertou;
	}
	
	private void passarVez() {
		if (jogadorDaVez.equals(confronto.getJogador1())) {
			jogadorDaVez = confronto.getJogador2();
		} else {
			jogadorDaVez = confronto.getJogador1();
		}
	}
	
	private void finalizarRodada(Jogador vencedor, int bonusTempo) {
		Rodada r = rodadaAtual();
		int pontosVencedor = 0;
		int pontosOutro = 0;

		if (vencedor != null) {
			Jogador outro;
			if (vencedor.equals(confronto.getJogador1())) {
				outro = confronto.getJogador2();
			} else {
				outro = confronto.getJogador1();
			}

			int pontosPalavra = Pontuador.pontosPalavra(motor.getPalavra());
			int bonus = Pontuador.bonusEficiencia(getErros(vencedor));
			pontosVencedor = Pontuador.calcularTotal(pontosPalavra, bonus, bonusTempo, true);

			if (contarPalpites(r, outro) == 0) {
				pontosOutro = 100;
			}
			r.setVencedor(vencedor);
		}

		if (vencedor != null && vencedor.equals(confronto.getJogador1())) {
			r.setPontos1(pontosVencedor);
			r.setPontos2(pontosOutro);
		} else if (vencedor != null) {
			r.setPontos2(pontosVencedor);
			r.setPontos1(pontosOutro);
		}

		terminouRodada = true;

		if (numRodada == 1) {
			numRodada = 2;
			iniciarRodada();
		} else {
			acabou = true;
		}
	}
	
	public int getErros(Jogador j) {
		if (j.equals(confronto.getJogador1())) {
			return errosJ1;
		}
		return errosJ2;
	}
	
	private int contarPalpites(Rodada r, Jogador j) {
		int total = 0;
		for (Palpite p : r.getPalpites()) {
			if (p.getJogador().equals(j)) {
				total++;
			}
		}
		return total;
	}
	
}
