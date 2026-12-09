package Telas;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.io.File;
import java.io.IOException;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;

import Dados.ImportadorCSV;
import Dados.ResultadoImportacao;
import Modelo.Administrador;
import Modelo.Central;
import Modelo.Usuario;
import Persistencia.Persistencia;

public class TelaImportarCSV extends JPanel {
	
	private JanelaPrincipal janela;
	private Central central;
	private Usuario logado;
	
	private JButton botaoSelecionar;
	private JButton botaoVoltar;
	private JLabel labelAceitas;
	private JLabel labelArquivo;
	
	private JTable tabelaRejeitadas;
	private DefaultTableModel modelo;
	
	public TelaImportarCSV(JanelaPrincipal janela, Central central, Usuario logado) {
		this.janela = janela;
		this.central = central;
		this.logado = logado;
		
		if (!(logado instanceof Administrador)) {
			throw new SecurityException(
					"Apenas administradores podem acessar essa tela");
		}
		
		setLayout(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(20,  20,  20,  20));
		
		criarTopo();
		criarTabela();
	}
	
	private void criarTopo() {
		JPanel topo = new JPanel(new BorderLayout(10, 10));
		
		JLabel titulo = new JLabel("Importar CSV", SwingConstants.CENTER);
		
		JPanel painel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		
		botaoSelecionar = new JButton("Selecionar arquivo CSV");
		botaoVoltar = new JButton("Voltar");
		labelAceitas = new JLabel("Linhas aceitas: 0");
		labelArquivo = new JLabel("Nenhum arquivo selecionado");
		
		botaoSelecionar.addActionListener(e -> selecionarArquivo());
		botaoVoltar.addActionListener(e -> janela.mostrarMenu(logado));
		
		painel.add(botaoSelecionar);
		painel.add(labelAceitas);
		painel.add(labelArquivo);
		painel.add(botaoVoltar);
		
		topo.add(titulo, BorderLayout.NORTH);
		topo.add(painel, BorderLayout.CENTER);
		add(topo, BorderLayout.NORTH);
	}
	
	private void criarTabela() {
		String[] colunas = {"Nº", "Linha do arquivo", "Motivo da rejeição"};
		
		modelo = new DefaultTableModel(colunas, 0) {
			public boolean isCellEditable(int linha, int coluna) {
				return false;
			}
		};
		tabelaRejeitadas = new JTable(modelo);
		
		tabelaRejeitadas.setRowHeight(25);
		
		add(new JScrollPane(tabelaRejeitadas), BorderLayout.CENTER);
		
	}
	
	private void selecionarArquivo() {
		
		JFileChooser seletor = new JFileChooser();
		
		seletor.setDialogTitle("Selecionar arquivo CSV");
		
		FileNameExtensionFilter filtro = new FileNameExtensionFilter("Arquivos CSV (*.csv)", "csv");
		
		seletor.setFileFilter(filtro);
		
		int resultado = seletor.showOpenDialog(this);
		
		if (resultado == JFileChooser.APPROVE_OPTION) {
			
			File arquivo = seletor.getSelectedFile();
			
			processarArquivo(arquivo);
		}
	}
	
	private void processarArquivo(File arquivo) {
		modelo.setRowCount(0);
		
		try {
			ImportadorCSV importador = new ImportadorCSV(central);
			ResultadoImportacao resultado = importador.importar(arquivo.getAbsolutePath());
			
			int numero = 1;
			for (String rejeitada : resultado.getLinhasRejeitadas()) {
				int posicao = rejeitada.lastIndexOf(" -> ");
				String linha = rejeitada.substring(0, posicao);
				String motivo = rejeitada.substring(posicao + 4);
				modelo.addRow(new Object[] {numero, linha, motivo});
				numero++;
			}
			
			Persistencia.salvar(central);
			
			labelAceitas.setText("Linhas aceitas: " + resultado.getLinhasAceitas());
			labelArquivo.setText("Arquivo: " + arquivo.getName());
			
			JOptionPane.showMessageDialog(this, "Importação finalizada.\nLinhas aceitas: " + resultado.getLinhasAceitas() + "\nLinhas rejeitadas: " + modelo.getRowCount());
			
		} catch (IOException e) {
			JOptionPane.showMessageDialog(this, "Erro ao ler arquivo: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
		}
	}
}
