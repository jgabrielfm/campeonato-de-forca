package Dados;

import java.util.ArrayList;

import Modelo.Jogador;
import Modelo.Partida;

public class FiltroJogador implements FiltroPartida {

	private ArrayList<Jogador> jogadores;

	public FiltroJogador(ArrayList<Jogador> jogadores) {
		this.jogadores = jogadores;
	}

	public boolean aceita(Partida partida) {
		for (Jogador j : jogadores) {
			if (partida.envolveJogador(j)) {
				return true;
			}
		}
		return false;
	}
}
