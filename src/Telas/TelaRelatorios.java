package Telas;

import java.io.File;
import java.io.IOException;

import javax.swing.JButton; 
import javax.swing.JFileChooser;
import javax.swing.JLabel;  
import javax.swing.JOptionPane;  
import javax.swing.JPanel;

import Dados.GeradorPDF;
import Dados.RelatorioPalavras;
import Modelo.Central;
import Modelo.Usuario;

public class TelaRelatorios extends JPanel{
	private JanelaPrincipal janela;
	private Central central;
	private Usuario logado;
	private JFileChooser escolher;
	
	public TelaRelatorios(JanelaPrincipal janela, Central central, Usuario logado) {
		super();
		this.janela = janela;
		this.central = central;
		this.logado = logado;
		this.escolher = new JFileChooser();
		setLayout(null);
		botoes();
	}
	
	private void botoes() {
		JLabel titulo = new JLabel("RELATÓRIOS", JLabel.CENTER);
		titulo.setBounds(300, 60, 300, 40);

		JButton gerar = new JButton("GERAR RELATÓRIO PDF");
		gerar.setBounds(300, 160, 300, 40);
		gerar.addActionListener(e -> gerar());

		JButton voltar = new JButton("VOLTAR");
		voltar.setBounds(300, 230, 300, 40);
		voltar.addActionListener(e -> janela.mostrarMenu(logado));

		add(titulo);
		add(gerar);
		add(voltar);
	}
	
	private void gerar() {
		escolher.setSelectedFile(new File("relatorio.pdf"));
		int resposta = escolher.showSaveDialog(this);

		if (resposta != JFileChooser.APPROVE_OPTION) {
			return;
		}

		String caminho = escolher.getSelectedFile().getAbsolutePath();
		if (!caminho.toLowerCase().endsWith(".pdf")) {
			caminho = caminho + ".pdf";
		}

		try {
			RelatorioPalavras relatorio = new RelatorioPalavras(central);
			GeradorPDF gerador = new GeradorPDF();
			gerador.gerarRelatorioPalavras(caminho, relatorio.maisAcertadas(), relatorio.maisErradas());
			JOptionPane.showMessageDialog(this, "Relatório criado em:\n" + caminho);
		} catch (IOException e) {
			JOptionPane.showMessageDialog(this, "Não foi possível salvar o relatório: " + e.getMessage());
		}
	}
}
