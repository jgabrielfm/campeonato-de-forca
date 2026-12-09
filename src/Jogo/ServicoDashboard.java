package Jogo;

import Modelo.Central;
import Modelo.Palpite;
import Modelo.Partida;

public class ServicoDashboard {
	private Central central;
	private int[] escolhida;
	private int[] presente;
	private int[] ausente;
	
	public ServicoDashboard(Central central) {
		super();
		this.central = central;
		this.escolhida = new int[26];
		this.presente = new int[26];
		this.ausente = new int[26];
	}
	
	public void calcular() {
		for (int i = 0; i < 26; i++) {
			escolhida[i] = 0;
			presente[i] = 0;
			ausente[i] = 0;
		}

		for (Partida p : central.getPartidas()) {
			for (Palpite palpite : p.getPalpites()) {
				int posicao = palpite.getLetra() - 'a';

				escolhida[posicao]++;
				if (palpite.isAcertou()) {
					presente[posicao]++;
				} else {
					ausente[posicao]++;
				}
			}
		}
	}
	
	private int totalPalpites() {
		int total = 0;
		for (int i = 0; i < 26; i++) {
			total = total + escolhida[i];
		}
		return total;
	}
	
	public int getVezesEscolhida(char letra) {
		return escolhida[Character.toLowerCase(letra) - 'a'];
	}

	public int getVezesPresente(char letra) {
		return presente[Character.toLowerCase(letra) - 'a'];
	}

	public int getVezesAusente(char letra) {
		return ausente[Character.toLowerCase(letra) - 'a'];
	}

	public int getTotalPalpites() {
		return totalPalpites();
	}
	
	public float getTaxaDeEscolha(char letra) {
		int posicao = Character.toLowerCase(letra) - 'a';
		int total = totalPalpites();
		if (total == 0) {
			return 0;
		}
		float taxaDeEscolha = (float) escolhida[posicao] / total * 100;
		return taxaDeEscolha;
	}
	
	public float getTaxaDeAcerto(char letra) {
		int posicao = Character.toLowerCase(letra) - 'a';
		if (escolhida[posicao] == 0) {
			return 0;
		}
		float taxaDeAcerto = (float) presente[posicao] / escolhida[posicao] * 100;
		return taxaDeAcerto;
	}
	
	public float getTaxaDeAcertoGeral() {
		int somaPresente = 0;
		for (int i = 0; i < 26; i++) {
			somaPresente = somaPresente + presente[i];
		}
		int total = totalPalpites();
		if (total == 0) {
			return 0;
		}
		return (float) somaPresente / total * 100;
	}
}
