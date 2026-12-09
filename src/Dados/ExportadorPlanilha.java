package Dados;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

import Modelo.Jogador;

public class ExportadorPlanilha {

	private static final String[] TITULOS = { "Login", "Nome", "E-mail", "Situação", "Pontos solo",
			"Pontos competitivos", "Total" };

	// metodo que gera o .xls dos jogadores
	// não trata a IOException aqui: repassa (throws) pra tela avisar o usuário
	public static void exportar(ArrayList<Jogador> jogadores, String caminho) throws IOException {

		// HSSF = formato .xls (o antigo do Excel, que o professor pediu)
		// try com parênteses: fecha a planilha e o arquivo sozinho no final
		try (Workbook planilha = new HSSFWorkbook(); FileOutputStream saida = new FileOutputStream(caminho)) {

			Sheet aba = planilha.createSheet("Jogadores");

			// linha 0: os títulos
			Row cabecalho = aba.createRow(0);
			for (int i = 0; i < TITULOS.length; i++) {
				cabecalho.createCell(i).setCellValue(TITULOS[i]);
			}

			// da linha 1 pra baixo: um jogador por linha
			int numeroLinha = 1;
			for (Jogador j : jogadores) {
				Row linha = aba.createRow(numeroLinha);
				linha.createCell(0).setCellValue(j.getLogin());
				linha.createCell(1).setCellValue(j.getNome());
				linha.createCell(2).setCellValue(j.getEmail());
				linha.createCell(3).setCellValue(j.isAtivo() ? "Ativo" : "Inativo");
				// pontos como número (e não texto) pro Excel conseguir somar
				linha.createCell(4).setCellValue(j.getPontosSolo());
				linha.createCell(5).setCellValue(j.getPontosCompetitivos());
				linha.createCell(6).setCellValue(j.getPontosTotais());
				numeroLinha++;
			}

			// ajusta a largura das colunas depois de preencher
			for (int i = 0; i < TITULOS.length; i++) {
				aba.autoSizeColumn(i);
			}

			planilha.write(saida);
		}
	}
}
