package Dados;
import java.util.ArrayList;

import Modelo.Central;
import Modelo.Confronto;
import Modelo.Partida;
import Modelo.PartidaSolo;
import Modelo.Rodada;

public class RelatorioPalavras {
	private Central central;

	public RelatorioPalavras(Central central) {
		this.central = central;
	}
	
	private EstatisticaPalavra buscarOuCriar(ArrayList<EstatisticaPalavra> estatisticas, String texto) {
		for (EstatisticaPalavra e: estatisticas) {
			if (e.getTexto().equals(texto)) {
				return e;
			}
		}
		EstatisticaPalavra nova = new EstatisticaPalavra(texto, 0, 0);
		estatisticas.add(nova);
		return nova;
	}

	void contarRodada(ArrayList<EstatisticaPalavra> estatisticas, Rodada r) {
		if (r == null) {
			return;
		}
		EstatisticaPalavra e = buscarOuCriar(estatisticas, r.getPalavra().getTexto());
		if (r.getVencedor() != null) {
			e.somarAcerto();
		} else {
			e.somarErro();
		}
	}
	
	public ArrayList<EstatisticaPalavra> calcular(){
		ArrayList<EstatisticaPalavra> estatisticas = new ArrayList<>();
		for (Partida p: central.getPartidas()) {
			if (p instanceof PartidaSolo) {
				PartidaSolo pSolo = (PartidaSolo) p;
				EstatisticaPalavra e = buscarOuCriar(estatisticas, pSolo.getPalavra().getTexto());
				if (pSolo.isVenceu()) {
					e.somarAcerto();
				} else {
					e.somarErro();
				}
			} else if (p instanceof Confronto) {
				Confronto c = (Confronto) p;
				contarRodada(estatisticas, c.getRodada1());
				contarRodada(estatisticas, c.getRodada2());
			}
		}
		return estatisticas;
	}
	
	public ArrayList<EstatisticaPalavra> maisAcertadas() {
		ArrayList<EstatisticaPalavra> lista = calcular();

		for (int i = 0; i < lista.size() - 1; i++) {
			for (int j = 0; j < lista.size() - 1 - i; j++) {
				if (lista.get(j).getAcertos() < lista.get(j + 1).getAcertos()) {
					EstatisticaPalavra e = lista.get(j);
					lista.set(j, lista.get(j + 1));
					lista.set(j + 1, e);
				}
			}
		}
		return lista;
	}
	
	public ArrayList<EstatisticaPalavra> maisErradas() {
		ArrayList<EstatisticaPalavra> lista = calcular();

		for (int i = 0; i < lista.size() - 1; i++) {
			for (int j = 0; j < lista.size() - 1 - i; j++) {
				if (lista.get(j).getErros() < lista.get(j + 1).getErros()) {
					EstatisticaPalavra aux = lista.get(j);
					lista.set(j, lista.get(j + 1));
					lista.set(j + 1, aux);
				}
			}
		}
		return lista;
	}
	

}
