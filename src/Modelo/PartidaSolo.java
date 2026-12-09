package Modelo;
import java.util.ArrayList;

public class PartidaSolo extends Partida{
	private Jogador jogador;
	private Palavra palavra;
	private ArrayList<Palpite> palpites;
	private int erros;
	private boolean venceu;
	private int tempoBonus;
	private int pontuacao;
	
	public PartidaSolo(int id, Jogador jogador, Palavra palavra) {
		super(id, TipoPartida.SOLO);
		this.jogador = jogador;
		this.palavra = palavra;
		this.palpites = new ArrayList<>();
	}
	
	public void adicionarPalpite(Palpite palpite) {
		palpites.add(palpite);
	}
	
	//GETTERS
	public Jogador getJogador() {
		return jogador;
	}
	public Palavra getPalavra() {
		return palavra;
	}
	public ArrayList<Palpite> getPalpites() {
		return palpites;
	}
	public int getErros() {
		return erros;
	}
	public boolean isVenceu() {
		return venceu;
	}
	public int getTempoBonus() {
		return tempoBonus;
	}
	public int getPontuacao() {
		return pontuacao;
	}
	//setters
	public void setErros(int erros) {
		this.erros = erros;
	}
	public void setVenceu(boolean venceu) {
		this.venceu = venceu;
	}
	public void setTempoBonus(int tempoBonus) {
		this.tempoBonus = tempoBonus;
	}
	public void setPontuacao(int pontuacao) {
		this.pontuacao = pontuacao;
	}
	
	public boolean envolveJogador(Jogador j) {
		return j != null && jogador.equals(j);
	}
	
	public int getPontuacao(Jogador j) {
		if (envolveJogador(j)){
			return pontuacao;
		} return 0;
	}
	
	public String getResultado() {
		if (this.venceu == true) {
			return "Venceu";
		} else return "Derrota";
	}
	
	public ArrayList<Palavra> getPalavras() {
		ArrayList<Palavra> lista = new ArrayList<>();
		lista.add(palavra);
		return lista;
	}
	
	public ArrayList<Jogador> getJogadores() {
	    ArrayList<Jogador> lista = new ArrayList<>();
	    lista.add(jogador);
	    return lista;
	}
}
