package Telas;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import Modelo.Central;
import Modelo.Jogador;
import Modelo.Usuario;

public class JanelaPrincipal extends JFrame {
	
	private Central central;
	
	public JanelaPrincipal() {
		setTitle("Janela Principal");
		setSize(900, 650);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
	}
	
	public void setCentral(Central central) {
		this.central = central;
	}
	
	public void mostrarTela(JPanel painel) {
		setContentPane(painel);
		revalidate();
		repaint();
	}
	
	public void mostrarMenu(Usuario usuario) {
		JPanel menu = new JPanel();
		menu.setLayout(null);
		
		JLabel titulo = new JLabel("MENU PRINCIPAL", JLabel.CENTER);
		titulo.setBounds(300, 60, 300, 40);
		
		JLabel ola = new JLabel("Bem-vindo, " + usuario.getNome() + "!", JLabel.CENTER);
		ola.setBounds(300, 110, 300, 30);
		
		int y = 140;
		
		if (usuario instanceof Jogador) {
			y = botao(menu, "JOGAR PARTIDA SOLO", y, () -> mostrarTela(new TelaNovaPartidaSolo(this, central, usuario)));
			y = botao(menu, "JOGAR CONTRA OUTRO JOGADOR", y, () -> mostrarTela(new TelaEscolherOponente(this, central, usuario)));
			y = botao(menu, "RANQUES", y, () -> mostrarTela(new TelasRanques(this, central, usuario)));
			y = botao(menu, "JOGADORES", y, () -> mostrarTela(new TelasJogadores(this, central, usuario)));
			y = botao(menu, "ESTATÍSTICAS", y, () -> mostrarTela(new TelaEstatisticas(this, central, usuario)));
			y = botao(menu, "MEU HISTÓRICO", y, () -> mostrarTela(new TelaHistorico(this, central, usuario)));
			y = botao(menu, "MEUS AVISOS", y, () -> mostrarTela(new TelaMeusAvisos(this, central, usuario)));
		} else {
			y = botao(menu, "JOGADORES", y, () -> mostrarTela(new TelasJogadores(this, central, usuario)));
			y = botao(menu, "RANQUES", y, () -> mostrarTela(new TelasRanques(this, central, usuario)));
			y = botao(menu, "ESTATÍSTICAS", y, () -> mostrarTela(new TelaEstatisticas(this, central, usuario)));
			y = botao(menu, "IMPORTAR PALAVRAS (CSV)", y, () -> mostrarTela(new TelaImportarCSV(this, central, usuario)));
			y = botao(menu, "RELATÓRIO DE PALAVRAS (PDF)", y, () -> mostrarTela(new TelaRelatorios(this, central, usuario)));
			y = botao(menu, "PARTIDAS", y, () -> mostrarTela(new TelaPartidas(this, central, usuario)));
			y = botao(menu, "DASHBOARD DE LETRAS", y, () -> mostrarTela(new TelaDashboard(this, central, usuario)));
			y = botao(menu, "ENVIAR AVISO", y, () -> mostrarTela(new TelaEnviarAviso(this, central, usuario)));
			y = botao(menu, "EXPORTAR PLANILHA (XLS)", y, () -> mostrarTela(new TelaExportarPlanilha(this, central, usuario)));
		}
		
		y = botao(menu, "SAIR DA CONTA", y, () -> mostrarTela(new TelaLogin(this, central)));
		
		menu.add(titulo);
		menu.add(ola);
		mostrarTela(menu);
	}
	
	private int botao(JPanel menu, String texto, int y, Runnable acao) {
		JButton botao = new JButton(texto);
		botao.setBounds(300, y, 300, 35);
		botao.addActionListener(e -> acao.run());
		menu.add(botao);
		return y + 42;
	}
}