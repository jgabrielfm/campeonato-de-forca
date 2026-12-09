package Testes;

import java.io.File;

import Persistencia.ArmazenamentoOnline;
import Persistencia.Persistencia;

// teste do Dropbox: precisa do config.properties na raiz do projeto
public class TesteDropbox {

	public static void main(String[] args) {

		if (!ArmazenamentoOnline.estaConfigurado()) {
			System.out.println("Sem config.properties: copia o config.properties.exemplo e preenche as chaves.");
			return;
		}

		try {
			// salva a central de teste (o salvar já manda pro Dropbox)
			Persistencia.salvar(DadosDeTeste.criarCentral());
			System.out.println("Enviado. Confere no site: Aplicativos > nome do app > dados.xml");

			// apaga o local e baixa de volta: se voltar, funcionou
			new File("dados.xml").renameTo(new File("dados-antes-do-teste.xml"));
			ArmazenamentoOnline.baixar("dados.xml");
			System.out.println("Baixou de volta? " + new File("dados.xml").exists() + " (esperado true)");

		} catch (Exception e) {
			System.out.println("Erro no Dropbox: " + e.getMessage());
		}
	}
}
