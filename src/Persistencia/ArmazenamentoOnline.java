package Persistencia;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Properties;

import com.dropbox.core.DbxException;
import com.dropbox.core.DbxRequestConfig;
import com.dropbox.core.oauth.DbxCredential;
import com.dropbox.core.v2.DbxClientV2;
import com.dropbox.core.v2.files.WriteMode;

// desafio dos arquivos online: guarda uma cópia do dados.xml no Dropbox
// o arquivo de verdade continua sendo o local; o Dropbox é só a cópia pra abrir em outro PC
public class ArmazenamentoOnline {

	// token e senha NUNCA no código: ficam no config.properties, que tá no .gitignore
	private static final String CONFIG = "config.properties";
	private static final String PASTA_DROPBOX = "/";

	// metodo que diz se dá pra usar o Dropbox (se não tem o config, o sistema segue só local)
	public static boolean estaConfigurado() {
		if (!new File(CONFIG).exists()) {
			return false;
		}
		try (InputStream entrada = new FileInputStream(CONFIG)) {
			Properties config = new Properties();
			config.load(entrada);
			return config.getProperty("dropbox.appKey") != null && config.getProperty("dropbox.appSecret") != null && config.getProperty("dropbox.refreshToken") != null;
		} catch (IOException e) {
			return false;
		}
	}

	// metodo que manda o arquivo local pro Dropbox, substituindo o que tiver lá
	public static void enviar(String caminhoLocal) throws DbxException, IOException {
		DbxClientV2 cliente = criarCliente();
		String destino = PASTA_DROPBOX + new File(caminhoLocal).getName();

		try (InputStream entrada = new FileInputStream(caminhoLocal)) {
			// OVERWRITE: substitui o arquivo, em vez de criar "dados (1).xml"
			cliente.files().uploadBuilder(destino).withMode(WriteMode.OVERWRITE).uploadAndFinish(entrada);
		}
	}

	// metodo que baixa a cópia do Dropbox pro caminho local
	public static void baixar(String caminhoLocal) throws DbxException, IOException {
		DbxClientV2 cliente = criarCliente();
		String origem = PASTA_DROPBOX + new File(caminhoLocal).getName();

		// baixa primeiro num arquivo temporário: se a internet cair no meio, o dados.xml não fica pela metade
		File temporario = new File(caminhoLocal + ".baixando");
		try (OutputStream saida = new FileOutputStream(temporario)) {
			cliente.files().downloadBuilder(origem).download(saida);
		}
		Files.move(temporario.toPath(), new File(caminhoLocal).toPath(), StandardCopyOption.REPLACE_EXISTING);
	}

	// metodo que lê o config.properties e monta o cliente do Dropbox
	private static DbxClientV2 criarCliente() throws IOException {
		Properties config = new Properties();
		try (InputStream entrada = new FileInputStream(CONFIG)) {
			config.load(entrada);
		}

		String appKey = config.getProperty("dropbox.appKey");
		String appSecret = config.getProperty("dropbox.appSecret");
		String refreshToken = config.getProperty("dropbox.refreshToken");

		if (appKey == null || appSecret == null || refreshToken == null) {
			throw new IOException("config.properties sem as chaves do Dropbox");
		}

		// com o refresh token o SDK pede um token novo sozinho (o token normal expira em 4h)
		// o primeiro token vem vazio e já "vencido" (0L), aí ele renova na primeira chamada
		DbxCredential credencial = new DbxCredential("", 0L, refreshToken, appKey, appSecret);
		DbxRequestConfig requisicao = DbxRequestConfig.newBuilder("projeto-forca").build();
		return new DbxClientV2(requisicao, credencial);
	}
}
