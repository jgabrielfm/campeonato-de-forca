package Modelo;

public class Palavra {
	private String texto;
	private Dificuldade dificuldade;
	private String dica;
	
	public Palavra(String texto, Dificuldade dificuldade, String dica) {
		this.texto = texto.trim().toLowerCase();
		this.dificuldade = dificuldade;
		this.dica = dica.trim();
	}
	
	//GETTERS
	public String getTexto() {
		return texto;
	}
	public Dificuldade getDificuldade() {
		return dificuldade;
	}
	public String getDica() {
		return dica;
	}
	
	//SETTERS
	public void setDica(String dica) {
		this.dica = dica.trim();
	}
	
	public int getQuantidadeLetras() {
		return texto.length();
	}
	
	public boolean equals(Object obj) {
		if (!(obj instanceof Palavra)) {
			return false;
		}
		
		Palavra palavra = (Palavra) obj;
		
		if (palavra.getTexto() == null) {
			return false;
		} 
		
		if (this.texto.equalsIgnoreCase(palavra.getTexto())) {
			return true;
		} else {
			return false;
		}
	}
	
	public String toString() {
		return "Palavra: " + texto + " [" + dificuldade + "]\nDica: " + dica;
	}
}
