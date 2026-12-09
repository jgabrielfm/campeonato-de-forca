package Dados;

import java.time.LocalDate;

import Modelo.Partida;

// filtro por período: deixa passar só as partidas entre o início e o fim (as duas pontas entram)
public class FiltroPeriodo implements FiltroPartida {

	private LocalDate inicio;
	private LocalDate fim;

	// inicio ou fim podem vir null: aí aquela ponta não barra ninguém
	public FiltroPeriodo(LocalDate inicio, LocalDate fim) {
		this.inicio = inicio;
		this.fim = fim;
	}

	public boolean aceita(Partida partida) {
		// a partida tem data E hora, o filtro só tem data: pego só o dia
		LocalDate dia = partida.getDataHora().toLocalDate();

		// "não é antes do início" e não isAfter(inicio): senão o próprio dia inicial ficava de fora
		if (inicio != null && dia.isBefore(inicio)) {
			return false;
		}
		if (fim != null && dia.isAfter(fim)) {
			return false;
		}
		return true;
	}
}
