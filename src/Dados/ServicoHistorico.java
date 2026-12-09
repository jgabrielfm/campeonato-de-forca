package Dados;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;

import Modelo.Central;
import Modelo.Jogador;
import Modelo.Palavra;
import Modelo.Partida;

public class ServicoHistorico {

	private Central central;

	private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

	public ServicoHistorico(Central central) {
		this.central = central;
	}

	// metodo que devolve as partidas de um jogador, da mais nova pra mais antiga
	public ArrayList<Partida> historicoDoJogador(Jogador jogador) {

		ArrayList<Partida> historico = new ArrayList<>();

		// for pra percorrer todas as partidas da central
		for (Partida p : central.getPartidas()) {
			// quem responde se o jogador tá na partida é a própria partida (polimorfismo: serve pra solo e confronto)
			if (p.envolveJogador(jogador)) {
				historico.add(p);
			}
		}
		ordenarMaisNovaPrimeiro(historico);
		return historico;
	}

	// metodo dos filtros do admin: campo vazio (null ou "") não filtra nada
	public ArrayList<Partida> filtrarPartidas(LocalDate inicio, LocalDate fim, String nome) {

		// monta a lista de "portões" (Strategy): só entra o filtro que foi preenchido
		ArrayList<FiltroPartida> filtros = new ArrayList<>();

		if (inicio != null || fim != null) {
			filtros.add(new FiltroPeriodo(inicio, fim));
		}
		if (nome != null && !nome.isBlank()) {
			filtros.add(new FiltroJogador(jogadoresPorNome(nome)));
		}

		ArrayList<Partida> resultado = new ArrayList<>();

		// for pra passar cada partida por todos os portões
		for (Partida p : central.getPartidas()) {
			boolean passou = true;
			for (FiltroPartida filtro : filtros) {
				if (!filtro.aceita(p)) {
					passou = false;
				}
			}
			if (passou) {
				resultado.add(p);
			}
		}
		ordenarMaisNovaPrimeiro(resultado);
		return resultado;
	}

	// metodo que monta o texto do detalhe da partida (usa só métodos da Partida, então serve pros dois tipos)
	public String gerarDetalhe(Partida p) {

		// StringBuilder pra não ficar criando String nova a cada +
		StringBuilder texto = new StringBuilder();

		texto.append("Partida de ").append(p.getDataHora().format(FORMATO))
				.append(" · ").append(p.getTipo()).append("\n");

		texto.append("Jogadores: ").append(juntarNomes(jogadoresDaPartida(p))).append("\n");

		// palavras com a dificuldade do lado
		texto.append("Palavras: ");
		for (int i = 0; i < p.getPalavras().size(); i++) {
			Palavra palavra = p.getPalavras().get(i);
			if (i > 0) {
				texto.append(", ");
			}
			texto.append(palavra.getTexto()).append(" (").append(palavra.getDificuldade()).append(")");
		}
		texto.append("\n");

		texto.append("Resultado: ").append(p.getResultado()).append("\n");
		texto.append("Pontos: ").append(juntarPontos(p)).append("\n");

		texto.append("Logs:\n");
		for (String log : p.getLogs()) {
			texto.append("  ").append(log).append("\n");
		}

		return texto.toString();
	}

	// metodo pra achar os jogadores da central que tão numa partida
	public ArrayList<Jogador> jogadoresDaPartida(Partida p) {
		ArrayList<Jogador> envolvidos = new ArrayList<>();
		for (Jogador j : central.listarJogadores()) {
			if (p.envolveJogador(j)) {
				envolvidos.add(j);
			}
		}
		return envolvidos;
	}

	// junta os nomes assim: "Ana Lima (ana), Bruno Costa (bruno)"
	public String juntarNomes(ArrayList<Jogador> jogadores) {
		StringBuilder nomes = new StringBuilder();
		for (int i = 0; i < jogadores.size(); i++) {
			if (i > 0) {
				nomes.append(", ");
			}
			nomes.append(jogadores.get(i).getNome()).append(" (").append(jogadores.get(i).getLogin()).append(")");
		}
		return nomes.toString();
	}

	// junta os pontos assim: "ana = 300" ou "ana = 450, bruno = 425" (usado no detalhe e na tela de partidas)
	public String juntarPontos(Partida p) {
		StringBuilder pontos = new StringBuilder();
		ArrayList<Jogador> envolvidos = jogadoresDaPartida(p);
		for (int i = 0; i < envolvidos.size(); i++) {
			if (i > 0) {
				pontos.append(", ");
			}
			Jogador j = envolvidos.get(i);
			pontos.append(j.getLogin()).append(" = ").append(p.getPontuacao(j));
		}
		return pontos.toString();
	}

	// jogadores cujo nome ou login tem o texto, sem ligar pra maiúscula
	private ArrayList<Jogador> jogadoresPorNome(String nome) {
		String procurado = nome.trim().toLowerCase();
		ArrayList<Jogador> achados = new ArrayList<>();
		for (Jogador j : central.listarJogadores()) {
			if (j.getNome().toLowerCase().contains(procurado) || j.getLogin().toLowerCase().contains(procurado)) {
				achados.add(j);
			}
		}
		return achados;
	}

	// ordena a lista NOVA (nunca a da central) pela data, mais nova primeiro
	private void ordenarMaisNovaPrimeiro(ArrayList<Partida> lista) {
		lista.sort(Comparator.comparing(Partida::getDataHora).reversed());
	}
}
