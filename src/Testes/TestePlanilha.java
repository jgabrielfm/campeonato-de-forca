package Testes;

import java.io.IOException;

import Modelo.Central;
import Dados.ExportadorPlanilha;

public class TestePlanilha {

	public static void main(String[] args) {

		Central central = DadosDeTeste.criarCentralComPartidas();

		// esperado: ana 375/0/375, bruno 500/0/500, carla 0/0/0 inativa
		try {
			ExportadorPlanilha.exportar(central.listarJogadores(), "jogadores.xls");
			System.out.println("Planilha criada: jogadores.xls (aperta F5 no projeto pra ver)");
		} catch (IOException e) {
			// cai aqui se a planilha estiver aberta no Excel, por exemplo
			System.out.println("Não deu pra salvar a planilha: " + e.getMessage());
		}
	}
}
