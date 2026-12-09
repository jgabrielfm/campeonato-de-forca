package Testes;

import Modelo.Aviso;
import Modelo.Central;
import Modelo.Jogador;
import Modelo.Palavra;
import Persistencia.Persistencia;

public class TestePersistencia {
	
	
	public static void main(String[] args) {
	
		
	Central original  = DadosDeTeste.criarCentral(); 
	
	Aviso aviso = new Aviso("Saudades", "Vamos nos encontrar", original.buscarJogadorAtivoPorLogin("ana"));
	original.adicionarAviso(aviso);
	Persistencia.salvar(original);
	Central carregada = Persistencia.carregar();
	
	System.out.println("Jogadores carregados:");
	for (Jogador j : carregada.listarJogadores()) {
		System.out.println("  " + j.getNome());
	}
	
	System.out.println("Palavras carregadas: " + carregada.getPalavras().size() + " (esperado 15)");
	
	for (Palavra p : carregada.getPalavras()) {
		if (p.getTexto().equals("computador")) {
			System.out.println("Dica de \"computador\": " + p.getDica());
		}
	}

	System.out.println("Próximo id na Central carregada: " + carregada.gerarNovoId() + " (esperado 5)");
	
	System.out.println("O destinatário do aviso é a mesma ana da lista? "
			+ (carregada.getAvisos().get(0).getDestinatario() == carregada.buscarJogadorAtivoPorLogin("ana")));
	
	}
}
