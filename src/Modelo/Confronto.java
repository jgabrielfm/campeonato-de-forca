package Modelo;

import java.util.ArrayList;


public class Confronto extends Partida{
	private Jogador j1;
	private Jogador j2;
	private Rodada rodada1;
	private Rodada rodada2;
	private Jogador vencedor;
	
	public Confronto(int id, Jogador j1, Jogador j2) {
		super(id, TipoPartida.COMPETITIVA);
		this.j1 = j1;
		this.j2 = j2;
		this.vencedor = null;
	}
	
	//GETTERS
	public Jogador getJogador1() {
		return j1;
	}
	public Jogador getJogador2() {
		return j2;
	}
	public Rodada getRodada1() {
		return rodada1;
	}
	public Rodada getRodada2() {
		return rodada2;
	}
	public Jogador getVencedor() {
		return vencedor;
	}

	// SETTERS
	public void setRodada1(Rodada rodada1) {
		this.rodada1 = rodada1;
	}
	public void setRodada2(Rodada rodada2) {
		this.rodada2 = rodada2;
	}
	public void setVencedor(Jogador vencedor) {
		this.vencedor = vencedor;
	}
	
	public int getTotalJogador1() {
		int total = 0;
		if (rodada1 != null) {
			total += rodada1.getPontos1();
		}
		if (rodada2 != null) {
			total += rodada2.getPontos1();
		}
		return total;
	}
	
	public int getTotalJogador2() {
		int total = 0;
		if (rodada1 != null) {
			total += rodada1.getPontos2();
		}
		if (rodada2 != null) {
			total += rodada2.getPontos2();
		}
		return total;
	}
	
	public boolean envolveJogador(Jogador j) {
		return j != null && (j.equals(j1) || j.equals(j2));
	}

	public int getPontuacao(Jogador j) {
		if (j != null && j.equals(j1)) {
			return getTotalJogador1();
		}
		if (j != null && j.equals(j2)) {
			return getTotalJogador2();
		}
		return 0;
	}

	public String getResultado() {
		if (vencedor == null) {
			return "Empate";
		}
		return vencedor.getNome() + " venceu";
	}

	public ArrayList<Palpite> getPalpites() {
		ArrayList<Palpite> lista = new ArrayList<>();
		if (rodada1 != null) {
			lista.addAll(rodada1.getPalpites());
		}
		if (rodada2 != null) {
			lista.addAll(rodada2.getPalpites());
		}
		return lista;
	}

	public ArrayList<Palavra> getPalavras() {
		ArrayList<Palavra> lista = new ArrayList<>();
		if (rodada1 != null) {
			lista.add(rodada1.getPalavra());
		}
		if (rodada2 != null) {
			lista.add(rodada2.getPalavra());
		}
		return lista;
	}

	public ArrayList<Jogador> getJogadores() {
		ArrayList<Jogador> lista = new ArrayList<>();
		lista.add(j1);
		lista.add(j2);
		return lista;
	}
}
