package Telas;

import java.awt.BorderLayout; 
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import Modelo.Aviso;
import Modelo.Central;
import Modelo.Jogador;
import Modelo.StatusAviso;
import Modelo.Usuario;
import Contas.ServicoAvisos;
import Persistencia.Persistencia;

// tela do jogador com os avisos dele (os não lidos ficam em cima)
public class TelaMeusAvisos extends JPanel {

	private JanelaPrincipal janela;
	private Central central;
	private Usuario logado;

	private Jogador jogador;
	private ServicoAvisos servico;

	private JLabel contador = new JLabel();
	private DefaultTableModel modelo;

	// a linha 2 da tabela é o aviso 2 dessa lista
	private ArrayList<Aviso> avisosNaTabela = new ArrayList<>();

	private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

	public TelaMeusAvisos(JanelaPrincipal janela, Central central, Usuario logado) {
		this.janela = janela;
		this.central = central;
		this.logado = logado;
		this.servico = new ServicoAvisos(central);

		setLayout(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		// o logado chega como Usuario: só jogador tem avisos
		if (!(logado instanceof Jogador)) {
			add(new JLabel("Essa tela é só pra jogador."), BorderLayout.CENTER);
			return;
		}
		jogador = (Jogador) logado;

		add(contador, BorderLayout.NORTH);

		// modelo da tabela com o isCellEditable false pra ninguém editar as células
		modelo = new DefaultTableModel(new String[] { "Título", "Enviado em", "Status" }, 0) {
			public boolean isCellEditable(int linha, int coluna) {
				return false;
			}
		};
		JTable tabela = new JTable(modelo);

		// clique duplo abre o aviso e marca como lido
		tabela.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() == 2) {
					int linha = tabela.getSelectedRow();
					if (linha >= 0) {
						abrirAviso(avisosNaTabela.get(linha));
					}
				}
			}
		});

		// JScrollPane pra ter barra de rolagem e mostrar o cabeçalho
		add(new JScrollPane(tabela), BorderLayout.CENTER);
		JButton botaoVoltar = new JButton("Voltar");
		botaoVoltar.addActionListener(e -> janela.mostrarMenu(logado));
		JPanel rodape = new JPanel(new BorderLayout());
		rodape.add(new JLabel("Clique duas vezes num aviso pra ler."), BorderLayout.WEST);
		rodape.add(botaoVoltar, BorderLayout.EAST);
		add(rodape, BorderLayout.SOUTH);

		atualizarTabela();
	}

	// metodo que mostra a mensagem inteira e marca o aviso como lido
	private void abrirAviso(Aviso aviso) {
		JOptionPane.showMessageDialog(this, aviso.getMensagem(), aviso.getTitulo(), JOptionPane.INFORMATION_MESSAGE);
		servico.marcarComoLido(aviso);
		Persistencia.salvar(central);
		atualizarTabela();
	}

	// metodo que apaga as linhas e preenche de novo
	private void atualizarTabela() {

		avisosNaTabela = servico.listarAvisos(jogador);

		// dois critérios: primeiro o status (ENVIADO vem antes de LIDO no enum), depois o mais novo
		avisosNaTabela.sort(Comparator.comparing(Aviso::getStatus)
				.thenComparing(Comparator.comparing(Aviso::getDataEnvio).reversed()));

		modelo.setRowCount(0);
		for (Aviso a : avisosNaTabela) {
			String status = a.getStatus() == StatusAviso.ENVIADO ? "Não lido" : "Lido";
			modelo.addRow(new Object[] { a.getTitulo(), a.getDataEnvio().format(FORMATO), status });
		}

		contador.setText("Você tem " + servico.contarNaoLidos(jogador) + " aviso(s) não lido(s)");
	}
}
