package Modelo;
import java.util.ArrayList;

public class Jogador extends Usuario {
	
	private String login;
	private int pontosSolo;
	private int pontosCompetitivos;
	private ArrayList<String> palavrasVistas;
	
	
	public Jogador(int id, String nome, String email, String senha, String login) {
		super(id, nome, email, senha);
		this.login = login;
		this.pontosSolo = 0;
		this.pontosCompetitivos = 0;
		this.palavrasVistas = new ArrayList<String>();
	}
	
	public void setLogin(String login) {
		this.login = login;
	}
	
	public String getLogin() {
		return login;
	}
	
	public int getPontosSolo() {
		return pontosSolo;
	}
	
	public int getPontosCompetitivos() {
		return pontosCompetitivos;
	}
	
	public ArrayList<String> getPalavrasVistas(){
		return palavrasVistas;
	}
	
	public void adicionarPontosSolo(int pontos) {
		pontosSolo += pontos;
	}
	
	public void adicionarPontosCompetitivos(int pontos) {
		pontosCompetitivos += pontos;
	}
	
	public void registrarPalavraVista(String palavra) {
		palavrasVistas.add(palavra);
	}
	
	public boolean jaViu(String palavra) {
		return palavrasVistas.contains(palavra);
	}
	
	public int getPontosTotais() {
		return pontosSolo + pontosCompetitivos;
	}
}
