package Dados;

import Modelo.Partida;

// interface do filtro (padrão Strategy): cada filtro é um "portão" que diz se a partida passa ou não
// o ServicoHistorico não sabe qual filtro é, só chama o aceita()
public interface FiltroPartida {

	boolean aceita(Partida partida);

}
