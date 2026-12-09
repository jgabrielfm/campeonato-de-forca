package Telas;

import java.awt.BorderLayout; 
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import Modelo.Central;
import Modelo.Usuario;
import Jogo.ServicoDashboard;

// tela com a tabela das 26 letras (serve pro admin e pro jogador)
public class TelaDashboard extends JPanel {

	private JanelaPrincipal janela;
	private Central central;
	private Usuario logado;

	private ServicoDashboard dashboard;
	private DefaultTableModel modelo;
	private JLabel total = new JLabel();

	public TelaDashboard(JanelaPrincipal janela, Central central, Usuario logado) {
		this.janela = janela;
		this.central = central;
		this.logado = logado;
		this.dashboard = new ServicoDashboard(central);

		setLayout(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		add(total, BorderLayout.NORTH);

		String[] colunas = { "Letra", "Escolhida", "Escolha %", "Presente", "Ausente", "Acerto %" };
		modelo = new DefaultTableModel(colunas, 0) {
			public boolean isCellEditable(int linha, int coluna) {
				return false;
			}
		};
		add(new JScrollPane(new JTable(modelo)), BorderLayout.CENTER);

		// botão pra recalcular se jogaram partida nova com a tela aberta
		JButton atualizar = new JButton("Atualizar");
		atualizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				atualizarTabela();
			}
		});
		JPanel botoes = new JPanel();
		botoes.add(atualizar);
		JButton botaoVoltar = new JButton("Voltar");
		botaoVoltar.addActionListener(e -> janela.mostrarMenu(logado));
		botoes.add(botaoVoltar);
		add(botoes, BorderLayout.SOUTH);

		atualizarTabela();
	}

	// metodo que calcula de novo e preenche as 26 linhas
	private void atualizarTabela() {
		dashboard.calcular();
		modelo.setRowCount(0);

		// for de 0 a 25: a letra da linha i é 'a' + i (com cast pra char, senão sai 97, 98...)
		for (int i = 0; i < 26; i++) {
			char letra = (char) ('a' + i);
			modelo.addRow(new Object[] { letra, dashboard.getVezesEscolhida(letra),
					String.format("%.1f%%", dashboard.getTaxaDeEscolha(letra)), dashboard.getVezesPresente(letra),
					dashboard.getVezesAusente(letra), String.format("%.1f%%", dashboard.getTaxaDeAcerto(letra)) });
		}
		total.setText("Total de palpites registrados: " + dashboard.getTotalPalpites());
	}
}
