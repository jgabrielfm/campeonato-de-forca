package Telas;

import java.awt.Color;
import java.awt.Graphics;

import javax.swing.JPanel;

import Jogo.ServicoDashboard;

public class PainelBarras extends JPanel {

	private ServicoDashboard servico;

	public PainelBarras(ServicoDashboard servico) {
		this.servico = servico;
	}

	protected void paintComponent(Graphics g) {
		super.paintComponent(g);

		float maior = 0;
		for (char letra = 'a'; letra <= 'z'; letra++) {
			if (servico.getTaxaDeEscolha(letra) > maior) {
				maior = servico.getTaxaDeEscolha(letra);
			}
		}

		int larguraBarra = getWidth() / 26;
		int larguraMeia = (larguraBarra - 4) / 2;
		int alturaMaxima = getHeight() - 30;

		for (int i = 0; i < 26; i++) {
			char letra = (char) ('a' + i);
			
			int alturaEscolha = 0;
			if (maior > 0) {
				alturaEscolha = (int) (servico.getTaxaDeEscolha(letra) / maior * alturaMaxima);
			}
			
			int alturaPresenca = (int) (servico.getTaxaDeAcerto(letra) / 100 * alturaMaxima);
			
			int x = i * larguraBarra;

			g.setColor(Color.BLUE);
			g.fillRect(x + 2, alturaMaxima - alturaEscolha, larguraBarra - 4, alturaEscolha);
			
			g.setColor(Color.GREEN);
			g.fillRect(x + 2 + larguraMeia, alturaMaxima - alturaPresenca, larguraMeia, alturaPresenca);

			g.setColor(Color.BLACK);
			g.drawString(String.valueOf(letra), x + larguraBarra / 2 - 3, getHeight() - 10);
		}
	}
}