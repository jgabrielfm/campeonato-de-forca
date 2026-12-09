package Testes;

import Modelo.Administrador;
import Modelo.Central;
import Modelo.Dificuldade;
import Modelo.Jogador;
import Modelo.Palavra;
import Modelo.Palpite;
import Modelo.PartidaSolo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DadosDeTeste {
	
	// metodo static que fabrica uma central pronta pra teste: 1 admin, 3 jogadores (carla inativa), 15 palavras
	public static Central criarCentral() {
	
		Central central = new Central();
		
		Administrador u1 = new Administrador(central.gerarNovoId(), "Admin Forca", "admin@forca.com", "admin123");
		Jogador u2 = new Jogador(central.gerarNovoId(), "Ana Lima", "ana@forca.com", "ana123", "ana");
		Jogador u3 = new Jogador(central.gerarNovoId(), "Bruno Costa", "bruno@forca.com", "bruno123", "bruno");
		Jogador u4 = new Jogador(central.gerarNovoId(), "Carla Dias", "carla@forca.com", "carla123", "carla");
		u4.setAtivo(false);
		
		central.adicionarUsuario(u1);
		central.adicionarUsuario(u2);
		central.adicionarUsuario(u3);
		central.adicionarUsuario(u4);
		
		central.adicionarPalavra(new Palavra("bola", Dificuldade.FACIL, "objeto usado em atividades esportivas"));
        central.adicionarPalavra(new Palavra("gato", Dificuldade.FACIL, "animal que mia"));
        central.adicionarPalavra(new Palavra("casa", Dificuldade.FACIL, "lugar onde se mora"));
        central.adicionarPalavra(new Palavra("girafa", Dificuldade.FACIL, "animal de pescoço longo"));
        central.adicionarPalavra(new Palavra("sapato", Dificuldade.FACIL, "vai no pé"));

        central.adicionarPalavra(new Palavra("cavalo", Dificuldade.NORMAL, "animal que relincha"));
        central.adicionarPalavra(new Palavra("janela", Dificuldade.NORMAL, "abertura na parede"));
        central.adicionarPalavra(new Palavra("abacaxi", Dificuldade.NORMAL, "fruta tropical"));
        central.adicionarPalavra(new Palavra("teclado", Dificuldade.NORMAL, "usado para digitar"));
        central.adicionarPalavra(new Palavra("computador", Dificuldade.NORMAL, "máquina que processa dados"));

        central.adicionarPalavra(new Palavra("cachorro", Dificuldade.DIFICIL, "animal de estimação"));
        central.adicionarPalavra(new Palavra("elefante", Dificuldade.DIFICIL, "maior animal terrestre"));
        central.adicionarPalavra(new Palavra("pinguim", Dificuldade.DIFICIL, "ave que não voa"));
        central.adicionarPalavra(new Palavra("borboleta", Dificuldade.DIFICIL, "inseto de asas coloridas"));
        central.adicionarPalavra(new Palavra("dinossauro", Dificuldade.DIFICIL, "réptil extinto"));
		
		return central;
	}

	// metodo que pega a central de teste e coloca as 5 partidas inventadas do guia
	// (os números do histórico, do dashboard e da planilha foram calculados com elas)
	public static Central criarCentralComPartidas() {

		Central central = criarCentral();

		Jogador ana = central.buscarJogadorAtivoPorLogin("ana");
		Jogador bruno = central.buscarJogadorAtivoPorLogin("bruno");

		// P1 a P5: quem, palavra, data, letras na ordem que foram chutadas, pontos
		adicionarPartida(central, ana, "bola", LocalDateTime.of(2026, 11, 1, 10, 0), "boela", 175);
		adicionarPartida(central, ana, "cavalo", LocalDateTime.of(2026, 11, 5, 15, 30), "aecvlo", 300);
		adicionarPartida(central, ana, "cachorro", LocalDateTime.of(2026, 11, 10, 20, 15), "eiustm", -100);
		adicionarPartida(central, bruno, "gato", LocalDateTime.of(2026, 11, 3, 9, 0), "gato", 200);
		adicionarPartida(central, bruno, "janela", LocalDateTime.of(2026, 11, 12, 18, 45), "aeijnl", 300);

		return central;
	}

	// metodo que monta uma partida solo "na mão", como se tivesse sido jogada
	private static void adicionarPartida(Central central, Jogador jogador, String texto, LocalDateTime quando,
			String letras, int pontos) {

		DateTimeFormatter hora = DateTimeFormatter.ofPattern("HH:mm");
		Palavra palavra = central.buscarPalavra(texto);

		PartidaSolo partida = new PartidaSolo(central.gerarNovoId(), jogador, palavra);
		partida.setDataHora(quando); // sem isso todas ficavam com a data de agora
		partida.registrarLog(quando.format(hora) + " Partida iniciada");

		// for pra cada letra chutada: acertou se a letra tá na palavra
		for (char letra : letras.toCharArray()) {
			boolean acertou = texto.indexOf(letra) >= 0;
			partida.adicionarPalpite(new Palpite(jogador, letra, acertou));
			partida.registrarLog(quando.format(hora) + " " + jogador.getLogin() + " tentou a letra "
					+ Character.toUpperCase(letra) + (acertou ? " e acertou" : " e errou"));
		}

		// venceu = errou menos de 6 vezes
		partida.setVenceu(partida.getErros() < 6);
		partida.setPontuacao(pontos);
		partida.registrarLog(quando.format(hora) + " Fim: " + partida.getResultado() + " com " + pontos + " pontos");

		// soma os pontos no jogador, igual o serviço do Ryan faria
		jogador.adicionarPontosSolo(pontos);
		jogador.registrarPalavraVista(texto);

		central.adicionarPartida(partida);
	}
}
