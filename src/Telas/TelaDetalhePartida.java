package Telas;

import java.awt.BorderLayout;  
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import Modelo.Central;
import Modelo.Partida;
import Modelo.Usuario;
import Dados.ServicoHistorico;

// tela que mostra o texto do gerarDetalhe; serve pro histórico e pra lista do admin
public class TelaDetalhePartida extends JPanel {

	private JanelaPrincipal janela;
	private Central central;
	private Usuario logado;
	private Partida partida;
	// recebe a tela de onde veio pra voltar pra ela do jeito que tava (não cria outra)
	private JPanel telaAnterior;

	public TelaDetalhePartida(JanelaPrincipal janela, Central central, Usuario logado, Partida partida,
			JPanel telaAnterior) {
		this.janela = janela;
		this.central = central;
		this.logado = logado;
		this.partida = partida;
		this.telaAnterior = telaAnterior;

		setLayout(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		JTextArea texto = new JTextArea(new ServicoHistorico(central).gerarDetalhe(partida));
		texto.setEditable(false);
		add(new JScrollPane(texto), BorderLayout.CENTER);

		JButton voltar = new JButton("Voltar");
		voltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				janela.mostrarTela(telaAnterior);
			}
		});
		JPanel botoes = new JPanel();
		botoes.add(voltar);
		add(botoes, BorderLayout.SOUTH);
	}
}
