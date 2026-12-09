package Modelo;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Palpite {
	private Jogador jogador;
	private char letra;
	private boolean acertou;
	private LocalDateTime dataHora;
	
	public Palpite(Jogador jogador, char letra, boolean acertou) {
		this.jogador = jogador;
		this.letra = letra;
		this.acertou = acertou;
		this.dataHora = LocalDateTime.now();
	}
	
	public String getDataHoraFormatada() {
		return dataHora.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
	}
	
	//GETTERS
	public Jogador getJogador() {
		return jogador;
	}
	public char getLetra() {
		return letra;
	}
	public boolean isAcertou() {
		return acertou;
	}
	public LocalDateTime getDataHora() {
		return dataHora;
	}
	
	public String toString() {
		String resultado;
		if (acertou == true) {
			resultado = "acertou";
		} else {
			resultado = "errou";
		}
		return getDataHoraFormatada() + " - letra " + letra + " (" + resultado + ")";
	}
}
