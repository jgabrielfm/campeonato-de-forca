package Dados;

import java.util.ArrayList;
import Modelo.Central;
import Modelo.Jogador;

public class ServicoRanque {
	
	private Central central;
	
	public ServicoRanque(Central central) {
		this.central = central;
	}
	
	public ArrayList<Jogador> rankingSolo() {
		ArrayList<Jogador> ranking = new ArrayList<>(
				central.listarJogadores());
		
		for (int i = 0; i < ranking.size() - 1; i++) {
			for (int j = 0; j < ranking.size() - 1 - i; j++) {
				
				Jogador atual = ranking.get(j);
				Jogador proximo = ranking.get(j + 1);
				
				if (atual.getPontosSolo() < proximo.getPontosSolo() ||
					atual.getPontosSolo() == proximo.getPontosSolo() && 
					atual.getLogin().compareToIgnoreCase(proximo.getLogin()
							) > 0) {
								
								ranking.set(j, proximo);
								ranking.set(j + 1, atual);
				}
			}
		}
		
		return ranking;
	}
	
	public ArrayList<Jogador> rankingCompetitivo() {
		ArrayList<Jogador> ranking = new ArrayList<>(central.listarJogadores());
		
		for (int i = 0; i < ranking.size() - 1; i++) {
			for (int j = 0; j < ranking.size() - 1 - i; j++) {
				
				Jogador atual = ranking.get(j);
				Jogador proximo = ranking.get(j + 1);
				
				if (atual.getPontosCompetitivos() < proximo.getPontosCompetitivos() || 
					atual.getPontosCompetitivos() == proximo.getPontosCompetitivos() &&
					atual.getLogin().compareToIgnoreCase(proximo.getLogin()) 
					> 0) {
					
					ranking.set(j,  proximo);
					ranking.set(j + 1, atual);
				}
			}
		}
		
		return ranking;
	}
	
	public int posicaoSolo(Jogador jogador) {
		
		ArrayList<Jogador> ranking = rankingSolo();
		
		for (int i = 0; i < ranking.size(); i++) {
			
			if (ranking.get(i).getId() == jogador.getId()) {
				return i + 1;
			}
		}
		
		return -1;
	}
	
	public int posicaoCompetitiva(Jogador jogador) {
		
		ArrayList<Jogador> ranking = rankingCompetitivo();
		
		for (int i = 0; i < ranking.size(); i++) {
			
			if (ranking.get(i).getId() == jogador.getId()) {
				return i + 1;
			}
		}
		
		return -1;
	}
}
