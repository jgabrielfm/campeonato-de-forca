package Telas;

import java.awt.BorderLayout; 
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import Modelo.Central;
import Modelo.Jogador;
import Modelo.Partida;
import Modelo.Usuario;
import Dados.ServicoHistorico;

// tela do admin: lista todas as partidas com filtro de data e de nome
public class TelaPartidas extends JPanel {

	private JanelaPrincipal janela;
	private Central central;
	private Usuario logado;

	private ServicoHistorico servico;
	private DefaultTableModel modelo;
	private ArrayList<Partida> partidasNaTabela = new ArrayList<>();

	private JTextField campoInicio = new JTextField(8);
	private JTextField campoFim = new JTextField(8);
	private JTextField campoNome = new JTextField(10);

	private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
	// "d/M/yyyy" aceita 1/11/2026 e 01/11/2026
	private static final DateTimeFormatter FORMATO_DIGITADO = DateTimeFormatter.ofPattern("d/M/yyyy");

	public TelaPartidas(JanelaPrincipal janela, Central central, Usuario logado) {
		this.janela = janela;
		this.central = central;
		this.logado = logado;
		this.servico = new ServicoHistorico(central);

		setLayout(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		// em cima: os filtros
		JPanel filtros = new JPanel();
		filtros.add(new JLabel("Data inicial:"));
		filtros.add(campoInicio);
		filtros.add(new JLabel("Data final:"));
		filtros.add(campoFim);
		filtros.add(new JLabel("Nome:"));
		filtros.add(campoNome);
		JButton botaoFiltrar = new JButton("Filtrar");
		filtros.add(botaoFiltrar);
		add(filtros, BorderLayout.NORTH);

		// no meio: a tabela
		modelo = new DefaultTableModel(new String[] { "Data", "Tipo", "Jogadores", "Resultado", "Pontos" }, 0) {
			public boolean isCellEditable(int linha, int coluna) {
				return false;
			}
		};
		JTable tabela = new JTable(modelo);
		add(new JScrollPane(tabela), BorderLayout.CENTER);
		
		JButton botaoVoltar = new JButton("Voltar");
		botaoVoltar.addActionListener(e -> janela.mostrarMenu(logado));
		
		JPanel rodape = new JPanel(new BorderLayout());
		rodape.add(new JLabel("Datas no formato dd/mm/aaaa. Clique duas vezes numa partida pra ver o detalhe."),BorderLayout.WEST);
		rodape.add(botaoVoltar, BorderLayout.EAST);
		add(rodape, BorderLayout.SOUTH);

		botaoFiltrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				filtrar();
			}
		});

		JPanel essaTela = this;
		tabela.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() == 2 && tabela.getSelectedRow() >= 0) {
					Partida escolhida = partidasNaTabela.get(tabela.getSelectedRow());
					janela.mostrarTela(new TelaDetalhePartida(janela, central, logado, escolhida, essaTela));
				}
			}
		});

		// ao abrir mostra tudo (filtros vazios)
		filtrar();
	}

	// metodo do botão Filtrar
	private void filtrar() {
		// a data digitada errada lança DateTimeParseException: trato aqui e aviso o formato
		try {
			LocalDate inicio = lerData(campoInicio.getText());
			LocalDate fim = lerData(campoFim.getText());

			if (inicio != null && fim != null && inicio.isAfter(fim)) {
				JOptionPane.showMessageDialog(this, "A data inicial tá depois da final.", "Erro",
						JOptionPane.ERROR_MESSAGE);
				return;
			}

			partidasNaTabela = servico.filtrarPartidas(inicio, fim, campoNome.getText());
			atualizarTabela();

		} catch (DateTimeParseException e) {
			JOptionPane.showMessageDialog(this, "Data inválida. Use dd/mm/aaaa, com o ano de 4 dígitos (ex: 05/11/2026).",
					"Erro", JOptionPane.ERROR_MESSAGE);
		}
	}

	// campo vazio vira null (o filtro ignora); senão converte o texto em data
	private LocalDate lerData(String texto) {
		if (texto == null || texto.isBlank()) {
			return null;
		}
		return LocalDate.parse(texto.trim(), FORMATO_DIGITADO);
	}

	// metodo que apaga e preenche a tabela de novo
	private void atualizarTabela() {
		modelo.setRowCount(0);
		for (Partida p : partidasNaTabela) {
			String jogadores = "";
			for (Jogador j : servico.jogadoresDaPartida(p)) {
				jogadores += jogadores.isEmpty() ? j.getLogin() : ", " + j.getLogin();
			}
			modelo.addRow(new Object[] { p.getDataHora().format(FORMATO), p.getTipo(), jogadores, p.getResultado(),
					servico.juntarPontos(p) });
		}
	}
}
