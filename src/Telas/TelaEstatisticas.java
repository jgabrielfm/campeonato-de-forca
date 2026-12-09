package Telas;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import Jogo.ServicoDashboard;
import Modelo.Central;
import Modelo.Usuario;

public class TelaEstatisticas extends JPanel {

	private JanelaPrincipal janela;
	private Central central;
	private Usuario logado;

	public TelaEstatisticas(JanelaPrincipal janela, Central central, Usuario logado) {
		this.janela = janela;
		this.central = central;
		this.logado = logado;
		setLayout(null);

		ServicoDashboard servico = new ServicoDashboard(central);
		servico.calcular();

		titulo();
		painelDeBarras(servico);
		taxaDeAcerto(servico);
		botaoVoltar();
	}

	private void titulo() {
		JLabel titulo = new JLabel("ESTATÍSTICAS");
		titulo.setBounds(330, 20, 300, 30);
		
		add(titulo);
	}

	private void painelDeBarras(ServicoDashboard servico) {
		PainelBarras painel = new PainelBarras(servico);
		painel.setBounds(50, 70, 800, 300);
		
		add(painel);
	}

	private void taxaDeAcerto(ServicoDashboard servico) {
		String texto = ("Taxa de acerto: " + servico.getTaxaDeAcertoGeral() + "%");
		JLabel taxa = new JLabel(texto);
		taxa.setBounds(50, 390, 400, 30);
		
		JLabel legenda = new JLabel("Azul: taxa de escolha da letra   |   Verde: taxa de vezes em que a letra estava na palavra");
		legenda.setBounds(50, 430, 800, 25);
		add(legenda);
		
		add(taxa);
	}

	private void botaoVoltar() {
		JButton voltar = new JButton("VOLTAR");
		voltar.setBounds(700, 390, 150, 35);
		voltar.addActionListener(e -> janela.mostrarMenu(logado));
		
		add(voltar);
	}
}