package Testes;

import java.time.LocalDate;
import java.util.ArrayList;

import Modelo.Central;
import Modelo.Partida;
import Dados.ServicoHistorico;
import Jogo.ServicoDashboard;

public class TesteConsultas {

	public static void main(String[] args) {

		Central central = DadosDeTeste.criarCentralComPartidas();
		ServicoHistorico historico = new ServicoHistorico(central);

		LocalDate dia1 = LocalDate.of(2026, 11, 1);
		LocalDate dia5 = LocalDate.of(2026, 11, 5);

		// os 6 casos da tabela da missão 16 (o esperado tá do lado)
		System.out.println("== Filtros");
		imprimir("null, null, \"\"          -> esperado P5 P3 P2 P4 P1", historico.filtrarPartidas(null, null, ""));
		imprimir("01/11, 05/11, \"\"        -> esperado P2 P4 P1", historico.filtrarPartidas(dia1, dia5, ""));
		imprimir("05/11, 05/11, \"\"        -> esperado P2", historico.filtrarPartidas(dia5, dia5, ""));
		imprimir("null, null, \"BRU\"       -> esperado P5 P4", historico.filtrarPartidas(null, null, "BRU"));
		imprimir("01/11, 05/11, \"bruno\"   -> esperado P4", historico.filtrarPartidas(dia1, dia5, "bruno"));
		imprimir("13/11, 30/11, \"\"        -> esperado nenhuma",
				historico.filtrarPartidas(LocalDate.of(2026, 11, 13), LocalDate.of(2026, 11, 30), ""));

		// detalhe da P2 (a do cavalo)
		System.out.println("\n== Detalhe da P2");
		Partida p2 = historico.filtrarPartidas(dia5, dia5, "").get(0);
		System.out.println(historico.gerarDetalhe(p2));

		// tabela das 26 letras alinhada com printf
		System.out.println("== Dashboard");
		ServicoDashboard dashboard = new ServicoDashboard(central);
		dashboard.calcular();

		System.out.printf("%-6s %9s %9s %9s %8s %9s%n", "Letra", "Escolhida", "Escolha%", "Presente", "Ausente",
				"Acerto%");
		for (int i = 0; i < 26; i++) {
			char letra = (char) ('a' + i); // a conta do 'e' - 'a' ao contrário
			System.out.printf("%-6s %9d %8.2f%% %9d %8d %8.2f%%%n", letra, dashboard.getVezesEscolhida(letra),
					dashboard.getTaxaDeEscolha(letra), dashboard.getVezesPresente(letra),
					dashboard.getVezesAusente(letra), dashboard.getTaxaDeAcerto(letra));
		}
		System.out.println("Total de palpites: " + dashboard.getTotalPalpites() + " (esperado 27)");
	}

	// imprime as partidas pelo id: P1 é o id 5, P2 o 6... (os ids 1 a 4 são dos usuários)
	private static void imprimir(String titulo, ArrayList<Partida> partidas) {
		StringBuilder linha = new StringBuilder(titulo + " | veio:");
		if (partidas.isEmpty()) {
			linha.append(" nenhuma");
		}
		for (Partida p : partidas) {
			linha.append(" P").append(p.getId() - 4);
		}
		System.out.println(linha);
	}
}
