package Dados;
import java.util.ArrayList;

public class ResultadoImportacao {
	
	private int linhasAceitas;
	private ArrayList<String> linhasRejeitadas;
	
	public ResultadoImportacao() {
		linhasAceitas = 0;
		linhasRejeitadas = new ArrayList<String>();
	}
	
	public void contarAceitar() {
		linhasAceitas++;
	}
	
	public void adicionarRejeitada(String linha, String motivo) {
		linhasRejeitadas.add(linha + " -> " + motivo);
	}
	
	public int getLinhasAceitas() {
		return linhasAceitas;
	}
	
	public ArrayList<String> getLinhasRejeitadas() {
		return linhasRejeitadas;
	}
}
