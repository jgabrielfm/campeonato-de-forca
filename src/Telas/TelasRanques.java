package Telas;

import java.awt.BorderLayout; 
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import Modelo.Central;
import Modelo.Jogador;
import Modelo.Usuario;

public class TelasRanques extends JPanel{
	
	private JanelaPrincipal janela;
	private Central central;
	private Usuario logado;
	
	public TelasRanques(JanelaPrincipal janela, Central central, Usuario logado) {
		this.janela = janela;
		this.central = central;
		this.logado = logado;
		
		setLayout(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		
		JLabel titulo = new JLabel("Ranques", SwingConstants.CENTER);
		
		JPanel centro = new JPanel(new GridLayout(1, 2, 10, 0));
		centro.add(criarPainel("Ranque solo", false));
		centro.add(criarPainel("Ranque competitivo", true));
		
		JButton voltar = new JButton("Voltar");
		voltar.addActionListener(e -> janela.mostrarMenu(logado));
		JPanel rodape = new JPanel();
		rodape.add(voltar);
		
		add(centro, BorderLayout.CENTER);
		add(rodape, BorderLayout.SOUTH);
		add(titulo, BorderLayout.NORTH);
	}
	
	private JScrollPane criarPainel(String nome, boolean competitivo) {
		JScrollPane rolagem = new JScrollPane(criarTabela(competitivo));
		rolagem.setBorder(BorderFactory.createTitledBorder(nome));
		return rolagem;
	}
	
	private JTable criarTabela(boolean competitivo) {
		ArrayList<Jogador> jogadores = central.listarJogadores();
		
		jogadores.sort((a, b) -> {
			int pontosA = competitivo ? a.getPontosCompetitivos() : a.getPontosSolo();
			int pontosB = competitivo ? b.getPontosCompetitivos() : b.getPontosSolo();
			if (pontosA != pontosB) {
				return Integer.compare(pontosB, pontosA);
			}
			return a.getLogin().compareTo(b.getLogin());		
	});
		
		String[] colunas = { "Posição", "Login", "Pontos", "Situação" };
		DefaultTableModel modelo = new DefaultTableModel(colunas, 0) {
			
			public boolean isCellEditable(int linha, int coluna) {
				return false;
			}
		};
		
		int posicao = 1;
		for (Jogador j : jogadores) {
			int pontos = competitivo ? j.getPontosCompetitivos() : j.getPontosSolo();
			String situacao = j.isAtivo() ? "Ativo" : "Inativo";
			modelo.addRow(new Object[] { posicao, j.getLogin(), pontos, situacao });
			posicao++;
		}
		
		return new JTable(modelo);
	}
}
