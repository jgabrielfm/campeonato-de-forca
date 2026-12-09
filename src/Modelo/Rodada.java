package Modelo;

import java.util.ArrayList;

public class Rodada {
	private Palavra palavra;
	private Jogador jogador;
	private ArrayList<Palpite> palpites;
	private Jogador vencedor;
	private int pontos1;
	private int pontos2;
	
	public Rodada(Palavra palavraQueComecou, Jogador jogadorQueComecou) {
		this.palavra = palavraQueComecou;
		this.jogador = jogadorQueComecou;
		this.palpites = new ArrayList<Palpite>();
		this.vencedor = null;
		this.pontos1 = 0;
		this.pontos2 = 0;
	}

	//GETTERS
	public Palavra getPalavra() {
		return palavra;
	}
	public Jogador getJogador() {
		return jogador;
	}
	public ArrayList<Palpite> getPalpites() {
		return palpites;
	}
	public Jogador getVencedor() {
		return vencedor;
	}
	public int getPontos1() {
		return pontos1;
	}
	public int getPontos2() {
		return pontos2;
	}
	
	//SETTERS
	public void setPalavra(Palavra palavra) {
		this.palavra = palavra;
	}
	public void setJogador(Jogador jogador) {
		this.jogador = jogador;
	}
	public void setPalpites(ArrayList<Palpite> palpites) {
		this.palpites = palpites;
	}
	public void setVencedor(Jogador vencedor) {
		this.vencedor = vencedor;
	}
	public void setPontos1(int pontos1) {
		this.pontos1 = pontos1;
	}
	public void setPontos2(int pontos2) {
		this.pontos2 = pontos2;
	}

	public void adicionarPalpite(Palpite p) {
		palpites.add(p);
	}
}
