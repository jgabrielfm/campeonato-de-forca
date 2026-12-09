package Dados;

import Excecoes.LinhaInvalidaException;
import Modelo.Central;
import Modelo.Dificuldade;
import Modelo.Palavra;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ImportadorCSV {

	private Central central;
	
	public ImportadorCSV(Central central) {
		this.central = central;
	}
	
	public void processarLinha(String linha) throws LinhaInvalidaException {
		if (linha == null) {
			throw new LinhaInvalidaException("A linha não tem as 4 informações");
		} 
		
		String[] partes = linha.split(",", 4);
		
		if (partes.length < 4) {
			throw new LinhaInvalidaException("A linha não tem as 4 informações");
		}
		
		for (int i = 0; i < partes.length; i++) {
			partes[i] = partes[i].trim();
		}
		
		int operacao = lerCodigo(partes[0], "Operação", 2);
		String texto = partes[1].toLowerCase();
		int codigoDificuldade = lerCodigo(partes[2], "Dificuldade", 2);
		String dica = partes[3];
		
		validarPalavra(texto);
		
		if (dica.isEmpty()) {
			throw new LinhaInvalidaException("A dica está vazia");
		}
		
		Dificuldade dificuldade = Dificuldade.values()[codigoDificuldade];
		Palavra existente = central.buscarPalavra(texto);
		
		if (operacao == 0) {
			if (existente != null) {
				throw new LinhaInvalidaException("Palavra já cadastrada");
			}
			central.adicionarPalavra(new Palavra(texto, dificuldade, dica));	
		}
		
		else if (operacao == 1) {
			
			if (existente == null) {
				throw new LinhaInvalidaException("Palavra não cadastrada");
			}
			
			if (existente.getDificuldade() != dificuldade) {
				throw new LinhaInvalidaException("A edição não pode mudar a dificuldade da palavra");
			}
			existente.setDica(dica);
			
		} else {
			
			if (existente == null) {
				throw new LinhaInvalidaException("Palavra não cadastrada");
			}
			central.removerPalavra(existente);
		}
	}
	
	private int lerCodigo(String valor, String campo, int max)
			throws LinhaInvalidaException {
		int numero;
		try {
			numero = Integer.parseInt(valor);
		} catch (NumberFormatException e) {
			throw new LinhaInvalidaException(campo + " não é um número válido");
		} 
		
		if (numero < 0 || numero > max) {
			throw new LinhaInvalidaException(campo + " deve ser entre 0 e " + max);
		}
		return numero;
	}
	
	private void validarPalavra(String texto) 
			throws LinhaInvalidaException {
		if (texto.length() < 3) {
			throw new LinhaInvalidaException("a palavra deve ter pelo menos 3 letras");
		}
		for (int i = 0; i < texto.length(); i++) {
			char c = texto.charAt(i);
			if (c < 'a' || c > 'z') {
				throw new LinhaInvalidaException("a palavra so pode ter letras de a a z");
			}
		}
	}
	
	public ResultadoImportacao importar(String caminho) throws IOException {
			ResultadoImportacao resultado = new ResultadoImportacao();
				
				try (BufferedReader leitor = new BufferedReader(new FileReader(caminho))) {
					String linha;
					while ((linha = leitor.readLine()) != null) {
						
						if (linha.trim().isEmpty()) {
							continue;
						}
						
						try {
							processarLinha(linha);
							resultado.contarAceitar();
						} catch (LinhaInvalidaException e) {
							resultado.adicionarRejeitada(linha, e.getMessage());
						}
					}
				}
				
				return resultado;
		}				
	}

