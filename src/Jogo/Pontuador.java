package Jogo;
import Modelo.Palavra;
import Modelo.Dificuldade;

public class Pontuador {
	public static int pontosPalavra(Palavra p) {
		float multiplicador = 0;
		if(p.getDificuldade() == Dificuldade.FACIL){
			multiplicador = 1.0f;
		}else if(p.getDificuldade() == Dificuldade.NORMAL){
			multiplicador = 1.5f;
		} else if(p.getDificuldade() == Dificuldade.DIFICIL){
			multiplicador = 2.0f;
		}
		
		int pontosBase;
		if (p.getQuantidadeLetras() >= 3 && p.getQuantidadeLetras() <= 4) {
			pontosBase = 100;
		} else if (p.getQuantidadeLetras() >= 5 && p.getQuantidadeLetras() <= 6) {
			pontosBase = 150;
		} else if (p.getQuantidadeLetras() >= 7 && p.getQuantidadeLetras() <= 8) {
			pontosBase = 200;
		} else {
			pontosBase = 300;
		}
		
		return (int) (pontosBase * multiplicador);
	}

	public static int bonusEficiencia(int erros) {
		if (erros == 0) {
			return 100;
		}else if (erros == 1) {
			return 75;
		}else if (erros == 2) {
			return 50;
		}else if (erros == 3) {
			return 25;
		}else {
			return 0;
		}
	}
	
	public static int calcularTotal(int pontosPalavra, int bonusEficiencia, int bonusTempo, boolean venceu) {
	    if (venceu) {
	        return pontosPalavra + bonusEficiencia + bonusTempo;
	    } else {
	        return -100;
	    }
	}
}
