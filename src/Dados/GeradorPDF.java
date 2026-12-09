package Dados;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;

public class GeradorPDF {
	public void gerarRelatorioPalavras(String caminho, ArrayList<EstatisticaPalavra> maisAcertadas,ArrayList<EstatisticaPalavra> maisErradas) throws IOException {
		PdfWriter escritor = new PdfWriter(caminho);
		PdfDocument pdf = new PdfDocument(escritor);
		Document doc = new Document(pdf);
		
		String dataHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
		
		doc.add(new Paragraph("Relatório de palavras").setBold().setFontSize(20));
		doc.add(new Paragraph("Gerado em: " + dataHora));

		doc.add(new Paragraph("Palavras mais acertadas").setBold().setFontSize(14));
		adicionarLinhas(doc, maisAcertadas);

		doc.add(new Paragraph("Palavras mais erradas").setBold().setFontSize(14));
		adicionarLinhas(doc, maisErradas);

		doc.close();
	}
	
	private void adicionarLinhas(Document documento, ArrayList<EstatisticaPalavra> lista) {
		for (EstatisticaPalavra e : lista) {
			documento.add(new Paragraph(e.getTexto() + " - " + e.getAcertos() + " acertos, " + e.getErros() + " erros"));
		}
	}
}
