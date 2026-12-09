package Testes;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import Modelo.Central;
import Modelo.Jogador;
import Modelo.Partida;
import Dados.ServicoHistorico;

public class TesteHistorico {

	public static void main(String[] args) {

		Central central = DadosDeTeste.criarCentralComPartidas();
		ServicoHistorico servico = new ServicoHistorico(central);

		// a carla é inativa, então busca pelo e-mail
		imprimirHistorico(servico, central.buscarJogadorAtivoPorLogin("ana"));
		imprimirHistorico(servico, central.buscarJogadorAtivoPorLogin("bruno"));
		imprimirHistorico(servico, (Jogador) central.buscarUsuarioPorEmail("carla@forca.com"));
	}

	// metodo pra imprimir o histórico de um jogador no formato do guia
	private static void imprimirHistorico(ServicoHistorico servico, Jogador jogador) {

		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		ArrayList<Partida> historico = servico.historicoDoJogador(jogador);

		if (historico.isEmpty()) {
			System.out.println("Histórico de " + jogador.getLogin() + " (0 partidas)");
			return;
		}

		System.out.println("Histórico de " + jogador.getLogin() + " (" + historico.size() + " partidas):");
		for (Partida p : historico) {
			System.out.println("  " + p.getDataHora().format(fmt) + " " + p.getResultado());
		}
	}
}
