package Telas;

import java.awt.BorderLayout; 
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import Modelo.Central;
import Modelo.Jogador;
import Modelo.Partida;
import Modelo.Usuario;
import Dados.ServicoHistorico;

// tela do jogador com as partidas dele; clique duplo abre o detalhe
public class TelaHistorico extends JPanel {

	private JanelaPrincipal janela;
	private Central central;
	private Usuario logado;

	// a linha da tabela é a posição nessa lista
	private ArrayList<Partida> partidasNaTabela = new ArrayList<>();

	private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

	public TelaHistorico(JanelaPrincipal janela, Central central, Usuario logado) {
		this.janela = janela;
		this.central = central;
		this.logado = logado;

		setLayout(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		if (!(logado instanceof Jogador)) {
			add(new JLabel("Essa tela é só pra jogador."), BorderLayout.CENTER);
			return;
		}
		Jogador jogador = (Jogador) logado;

		partidasNaTabela = new ServicoHistorico(central).historicoDoJogador(jogador);

		add(new JLabel("Meu histórico: " + partidasNaTabela.size() + " partida(s)"), BorderLayout.NORTH);

		DefaultTableModel modelo = new DefaultTableModel(new String[] { "Data", "Tipo", "Resultado", "Pontos" }, 0) {
			public boolean isCellEditable(int linha, int coluna) {
				return false;
			}
		};

		// for pra jogar cada partida numa linha
		for (Partida p : partidasNaTabela) {
			modelo.addRow(new Object[] { p.getDataHora().format(FORMATO), p.getTipo(), p.getResultado(),
					p.getPontuacao(jogador) });
		}

		JTable tabela = new JTable(modelo);
		JPanel essaTela = this; // guardo pra passar como "tela anterior" pro detalhe

		tabela.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() == 2 && tabela.getSelectedRow() >= 0) {
					Partida escolhida = partidasNaTabela.get(tabela.getSelectedRow());
					janela.mostrarTela(new TelaDetalhePartida(janela, central, logado, escolhida, essaTela));
				}
			}
		});

		add(new JScrollPane(tabela), BorderLayout.CENTER);
		JButton botaoVoltar = new JButton("Voltar");
		botaoVoltar.addActionListener(e -> janela.mostrarMenu(logado));
		JPanel rodape = new JPanel(new BorderLayout());
		rodape.add(new JLabel("Clique duas vezes numa partida pra ver o detalhe."), BorderLayout.WEST);
		rodape.add(botaoVoltar, BorderLayout.EAST);
		add(rodape, BorderLayout.SOUTH);
	}
}
