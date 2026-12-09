package Telas;

import java.awt.BorderLayout; 
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.HashMap;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import Dados.ServicoRanque;
import Modelo.Administrador;
import Modelo.Central;
import Modelo.Jogador;
import Modelo.Usuario;

public class TelasJogadores extends JPanel {
	
	private JanelaPrincipal janela;
	private Central central;
	private Usuario usuarioLogado;
	
	private JTextField campoFiltro;
	private JTable tabela;
	private DefaultTableModel modelo;
	private TableRowSorter<DefaultTableModel> ordenador;
	
	private ArrayList<Jogador> jogadoresExibidos;
	
	public TelasJogadores(JanelaPrincipal janela, Central central, Usuario usuarioLogado) {
		this.janela = janela;
		this.central = central;
		this.usuarioLogado = usuarioLogado;
		
		setLayout(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		
		criarTopo();
		criarTabela();
		criarRodape();
		carregarJogadores();
		configurarFiltro();
		configurarDuploClique();
	}
	
	private void criarTopo() {
		JPanel topo = new JPanel(new BorderLayout(10, 10));
		
		JLabel titulo = new JLabel("Jogadores", JLabel.CENTER);
		topo.add(titulo, BorderLayout.NORTH);
		
		JPanel painelFiltro = new JPanel(new BorderLayout(10, 10));
		JLabel labelFiltro = new JLabel("Pesquisar Jogador: ");
		campoFiltro = new JTextField();
		painelFiltro.add(labelFiltro, BorderLayout.WEST);
		painelFiltro.add(campoFiltro, BorderLayout.CENTER);
		topo.add(painelFiltro, BorderLayout.CENTER);
		
		add(topo, BorderLayout.NORTH);
	}
	
	private void criarRodape() {
		JButton voltar = new JButton("Voltar");
		voltar.addActionListener(e -> janela.mostrarMenu(usuarioLogado));
		JPanel rodape = new JPanel();
		rodape.add(voltar);
		add(rodape, BorderLayout.SOUTH);
	}
	
	private void criarTabela() {
		
		String[] colunas = {
				"Login",
				"Nome",
				"Situação",
				"Posição Solo",
				"Posição Competitivo"
		};
		
		modelo = new DefaultTableModel(colunas, 0) {
			
			public boolean isCellEditable(int linha, int coluna) {
	              	return false;
	            }
		};
		
		tabela = new JTable(modelo);

		tabela.setRowHeight(25);
		
		ordenador = new TableRowSorter<>(modelo);
		tabela.setRowSorter(ordenador);
		
		add(new JScrollPane(tabela), BorderLayout.CENTER);
	}
	
	private void carregarJogadores() {
		
		modelo.setRowCount(0);
		
		jogadoresExibidos = central.listarJogadores();
		
		ServicoRanque servicoRanque = new ServicoRanque(central);
		
		ArrayList<Jogador> rankingSolo = servicoRanque.rankingSolo();
		
		ArrayList<Jogador> rankingCompetitivo = servicoRanque.rankingCompetitivo();
		
		HashMap<Integer, Integer> posicoesSolo = new HashMap<>();
		HashMap<Integer, Integer> posicoesCompetitivo = new HashMap<>();
		
		for (int i = 0; i < rankingCompetitivo.size(); i++) {
			posicoesCompetitivo.put(rankingCompetitivo.get(i).getId(), i + 1);
		}
		
		for (int i = 0; i < rankingSolo.size(); i++) {
			posicoesSolo.put(rankingSolo.get(i).getId(), i + 1);
		}
		
		for (Jogador jogador : jogadoresExibidos) {
			
			String situacao = jogador.isAtivo() ? "Ativo" : "Inativo";
			
			int posicaoSolo = posicoesSolo.getOrDefault(jogador.getId(), 0);
			
			int posicaoCompetitivo = posicoesCompetitivo.getOrDefault(jogador.getId(), 0);
			
			modelo.addRow(new Object[] {
					jogador.getLogin(),
					jogador.getNome(),
					situacao,
					posicaoSolo,
					posicaoCompetitivo
			});
		}
	}
	
	private void configurarFiltro() {
		
		campoFiltro.getDocument().addDocumentListener(new DocumentListener() { 
		
			public void insertUpdate(DocumentEvent e) {
				filtrar();
			}
			
			public void removeUpdate(DocumentEvent e) {
				filtrar();
			}
			
			public void changedUpdate(DocumentEvent e) {
				filtrar();
			}
		}
	);
}
		
	private void filtrar() {

	    String texto = campoFiltro.getText().trim();

	    if (texto.isEmpty()) {
	        ordenador.setRowFilter(null);
	    } else {
	        ordenador.setRowFilter(
	            RowFilter.regexFilter(
	                "(?i)" + java.util.regex.Pattern.quote(texto))
	        );
	    }
	}
	
	private void configurarDuploClique() {

        tabela.addMouseListener(new MouseAdapter() {

            
            public void mouseClicked(MouseEvent e) {

                if (e.getClickCount() == 2 && usuarioLogado instanceof Administrador) {

                    int linhaSelecionada = tabela.getSelectedRow();

                    if (linhaSelecionada == -1) {
                        return;
                    }

                    int linhaModelo =
                        tabela.convertRowIndexToModel(linhaSelecionada);

                    Jogador jogadorSelecionado = jogadoresExibidos.get(linhaModelo);

                    janela.mostrarTela(new TelaPerfilJogador(janela,central,usuarioLogado,jogadorSelecionado));
                }
            }
        });
    }
}
