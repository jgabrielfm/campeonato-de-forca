package Telas;

import java.awt.BorderLayout; 
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import Modelo.Central;
import Modelo.Usuario;
import Dados.ExportadorPlanilha;

// tela do admin com o botão que gera a planilha .xls dos jogadores
public class TelaExportarPlanilha extends JPanel {

	private JanelaPrincipal janela;
	private Central central;
	private Usuario logado;

	public TelaExportarPlanilha(JanelaPrincipal janela, Central central, Usuario logado) {
		this.janela = janela;
		this.central = central;
		this.logado = logado;

		setLayout(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		add(new JLabel("Exporta todos os jogadores (ativos e inativos) com os pontos pra uma planilha .xls"),
				BorderLayout.NORTH);

		JButton exportar = new JButton("Exportar planilha");
		exportar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				exportar();
			}
		});
		JPanel meio = new JPanel();
		meio.add(exportar);
		add(meio, BorderLayout.CENTER);
		
		JButton botaoVoltar = new JButton("Voltar");
		botaoVoltar.addActionListener(e -> janela.mostrarMenu(logado));
		JPanel rodape = new JPanel();
		rodape.add(botaoVoltar);
		add(rodape, BorderLayout.SOUTH);
	}

	// metodo do clique no botão
	private void exportar() {

		JFileChooser escolher = new JFileChooser();
		escolher.setSelectedFile(new File("jogadores.xls"));

		// se cancelar, para aqui (senão o arquivo vinha null)
		if (escolher.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
			return;
		}

		String caminho = escolher.getSelectedFile().getAbsolutePath();
		if (!caminho.toLowerCase().endsWith(".xls")) {
			caminho += ".xls";
		}

		// se já existe, pergunta antes de sobrescrever
		if (new File(caminho).exists()) {
			int resposta = JOptionPane.showConfirmDialog(this, "Esse arquivo já existe. Substituir?", "Confirmar",
					JOptionPane.YES_NO_OPTION);
			if (resposta != JOptionPane.YES_OPTION) {
				return;
			}
		}

		// o ExportadorPlanilha repassou a IOException: aqui é a última parada dela
		try {
			ExportadorPlanilha.exportar(central.listarJogadores(), caminho);
			JOptionPane.showMessageDialog(this, "Planilha salva em:\n" + caminho);
		} catch (IOException e) {
			JOptionPane.showMessageDialog(this,
					"Não deu pra salvar a planilha (ela tá aberta no Excel?)\n" + e.getMessage(), "Erro",
					JOptionPane.ERROR_MESSAGE);
		}
	}
}
