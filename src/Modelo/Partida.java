package Modelo;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;


public abstract class Partida {
	private int id;
	private LocalDateTime dataHora;
	private TipoPartida tipo;
	private ArrayList<String> logs;
	
	public abstract ArrayList<Jogador> getJogadores();
	
	public String getDataHoraFormatada() {
		return dataHora.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
	}
	
	public Partida(int id, TipoPartida tipo) {
		this.id = id;
		this.dataHora = LocalDateTime.now();
		this.tipo = tipo;
		this.logs = new ArrayList<>();
	}
	
	//GETTERS
	public int getId() {
		return id;
	}
	public LocalDateTime getDataHora() {
		return dataHora;
	}
	public TipoPartida getTipo() {
		return tipo;
	}
	public ArrayList<String> getLogs() {
		return logs;
	}
	
	//SETTERS
	public void setId(int id) {
		this.id = id;
	}
	public void setDataHora(LocalDateTime dataHora) {
		this.dataHora = dataHora;
	}
	public void setTipo(TipoPartida tipo) {
		this.tipo = tipo;
	}
	public void setLogs(ArrayList<String> logs) {
		this.logs = logs;
	}
	
	public void registrarLog(String msg) {
		String horario = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
		logs.add(horario + " - " + msg);
	}
	
	public abstract boolean envolveJogador(Jogador j);
	public abstract int getPontuacao(Jogador j);
	public abstract String getResultado();
	public abstract ArrayList<Palpite> getPalpites();
	public abstract ArrayList<Palavra> getPalavras();
}
