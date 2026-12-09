package Dados;

public class EstatisticaPalavra {
	private String texto;
	private int acertos;
	private int erros;
	
	public EstatisticaPalavra(String texto, int acertos, int erros) {
		this.texto = texto;
		this.acertos = acertos;
		this.erros = erros;
	}
	
	//GETTERS
	public String getTexto() {
		return texto;
	}
	public int getAcertos() {
		return acertos;
	}
	public int getErros() {
		return erros;
	}
	
	//SETTERS
	public void setTexto(String texto) {
		this.texto = texto;
	}
	public void setAcertos(int acertos) {
		this.acertos = acertos;
	}
	public void setErros(int erros) {
		this.erros = erros;
	}
	
	public void somarAcerto() {
		acertos++;
	}
	public void somarErro() {
		erros++;
	}
}
