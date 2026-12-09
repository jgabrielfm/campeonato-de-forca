package Jogo;
import Modelo.Palavra;
import Excecoes.LetraInvalidaException;
import Excecoes.LetraRepetidaException;
import Excecoes.PartidaEncerradaException;
import java.util.ArrayList;

public class RodadaForca {
	public static final int MAXIMO_DE_ERROS = 6;
	 
	private Palavra palavra;
	private String gabarito;
	private ArrayList<String> letrasTentadas;
	private int erros;

	public RodadaForca(Palavra palavra) {
		this.palavra = palavra;
		this.gabarito = "_".repeat(palavra.getQuantidadeLetras());
		this.letrasTentadas = new ArrayList<>();
		this.erros = 0;
	}
	
	public Palavra getPalavra() {
		return palavra;
	}
	public String getGabarito() {
		return gabarito;
	}
	public ArrayList<String> getLetrasTentadas() {
		return letrasTentadas;
	}
	public int getErros() {
		return erros;
	}
	public int getMAXIMO_DE_ERROS() {
		return MAXIMO_DE_ERROS;
	}
	
	
	public boolean testarLetra(char letra) throws PartidaEncerradaException, LetraInvalidaException, LetraRepetidaException{
		letra = Character.toLowerCase(letra);
		if (acabou()) {
			throw new PartidaEncerradaException("Rodada encerrada");
		}
		if (letra < 'a' || letra > 'z') {
			throw new LetraInvalidaException("Digite uma letra de A a Z.");
		}
		for(String l: letrasTentadas) {
			if (l.equalsIgnoreCase(String.valueOf(letra))) {
				throw new LetraRepetidaException("A letra " + Character.toUpperCase(letra) + " já foi tentada.");
			}
		}
		
		letrasTentadas.add(String.valueOf(letra));
		
		boolean acertou = false;
		String texto = palavra.getTexto();
		String novoGabarito = "";
		
		for (int i = 0; i < texto.length(); i++) {
			if (texto.charAt(i) == letra) {
				novoGabarito += letra;
				acertou = true;
			} else {
				novoGabarito += gabarito.charAt(i);
			}
		}
		gabarito = novoGabarito;
		
		if (!acertou) {
			erros++;
		}
		return acertou;
	}
	
	public boolean venceu() {
		return !gabarito.contains("_");
	}
	public boolean perdeu() {
		return erros >= MAXIMO_DE_ERROS;
	}
	public boolean acabou() {
		return venceu() || perdeu();
	}
}
