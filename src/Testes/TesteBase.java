package Testes;

import Modelo.Central;


public class TesteBase {
	
	public static void main(String[] args) {
		
		Central central = DadosDeTeste.criarCentral();
		
		System.out.println("usuários: " + central.getUsuarios().size());
		System.out.println("palavras: " + central.getPalavras().size());
		System.out.println("carla ativa? " + central.buscarUsuarioPorEmail("carla@forca.com").isAtivo());
		System.out.println(central.buscarJogadorAtivoPorLogin("carla"));
		System.out.println(central.buscarJogadorAtivoPorLogin("bruno").getNome());
		System.out.println(central.buscarUsuarioPorEmail("CARLA@forca.com").getNome());
		System.out.println(central.buscarPalavra("dinossauro").getTexto());
		System.out.println(central.buscarUsuarioPorId(99));
		System.out.println(central.existeUsuarioCadastrado());
		System.out.println("proximo id: " + (central.getUsuarios().size() + 1));
	}
	
}
