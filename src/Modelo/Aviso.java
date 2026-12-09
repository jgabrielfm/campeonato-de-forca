package Modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Aviso {
	
	private String titulo;
	private String mensagem;
	private Jogador destinatario;
	private LocalDateTime dataEnvio;
	private StatusAviso status;
	private LocalDateTime dataVisualizacao;
	
	private static final DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
	
	public Aviso (String titulo, String mensagem, Jogador destinatario) {
		this.titulo = titulo;
		this.mensagem = mensagem;
		this.destinatario = destinatario;
		dataEnvio = LocalDateTime.now();
		status = StatusAviso.ENVIADO;
		dataVisualizacao = null;
		
	}

	public String getTitulo() {
		return titulo;
	}

	public String getMensagem() {
		return mensagem;
	}

	public Jogador getDestinatario() {
		return destinatario;
	}

	public LocalDateTime getDataEnvio() {
		return dataEnvio;
	}

	public StatusAviso getStatus() {
		return status;
	}
	
	public LocalDateTime getDataVisualizacao() {
		return dataVisualizacao;
	}
	
	public void marcarComoLido() {
		status = StatusAviso.LIDO;
		dataVisualizacao = LocalDateTime.now();
	}
	
	public String toString() {	
		return "Título: " + titulo + " | " + status + " | " + dataEnvio.format(formatador);
		
	}
	
}
