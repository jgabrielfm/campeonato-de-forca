package Telas;

import java.awt.BorderLayout; 
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import Modelo.Central;
import Modelo.Jogador;
import Modelo.Usuario;
import Contas.ServicoAvisos;
import Excecoes.DadosInvalidosException;
import Persistencia.Persistencia;

// tela do admin pra mandar aviso pra todo mundo ou pra um jogador só
public class TelaEnviarAviso extends JPanel {

	private JanelaPrincipal janela;
	private Central central;
	private Usuario logado;

	private JTextField campoTitulo = new JTextField();
	private JTextArea campoMensagem = new JTextArea(6, 30);
	private JComboBox<String> comboDestinatario = new JComboBox<>();

	// jogadores ativos na MESMA ordem do combo (posição 0 do combo é "Todos")
	private ArrayList<Jogador> ativos = new ArrayList<>();

	public TelaEnviarAviso(JanelaPrincipal janela, Central central, Usuario logado) {
		this.janela = janela;
		this.central = central;
		this.logado = logado;

		setLayout(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		JLabel titulo = new JLabel("Enviar aviso");
		add(titulo, BorderLayout.NORTH);

		// monta o combo: primeiro "Todos", depois os ativos
		comboDestinatario.addItem("Todos os jogadores");
		for (Jogador j : central.listarJogadores()) {
			if (j.isAtivo()) {
				ativos.add(j);
				// texto montado na mão, senão aparecia Modelo.Jogador@6d06d69c
				comboDestinatario.addItem(j.getNome() + " (" + j.getLogin() + ")");
			}
		}

		campoMensagem.setLineWrap(true);
		campoMensagem.setWrapStyleWord(true);

		// meio: label em cima de cada campo
		JPanel campos = new JPanel(new BorderLayout(5, 5));
		JPanel topo = new JPanel(new GridLayout(4, 1, 5, 5));
		topo.add(new JLabel("Destinatário:"));
		topo.add(comboDestinatario);
		topo.add(new JLabel("Título:"));
		topo.add(campoTitulo);
		campos.add(topo, BorderLayout.NORTH);

		JPanel painelMensagem = new JPanel(new BorderLayout(5, 5));
		painelMensagem.add(new JLabel("Mensagem:"), BorderLayout.NORTH);
		painelMensagem.add(new JScrollPane(campoMensagem), BorderLayout.CENTER);
		campos.add(painelMensagem, BorderLayout.CENTER);

		add(campos, BorderLayout.CENTER);

		JButton botaoEnviar = new JButton("Enviar");
		botaoEnviar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				enviar();
			}
		});
		JPanel botoes = new JPanel();
		botoes.add(botaoEnviar);
		JButton botaoVoltar = new JButton("Voltar");
		botaoVoltar.addActionListener(e -> janela.mostrarMenu(logado));
		botoes.add(botaoVoltar);
		add(botoes, BorderLayout.SOUTH);
	}

	// metodo do clique no Enviar
	private void enviar() {

		// posição 0 = todos (null pro serviço); posição k = jogador k-1 da lista
		int posicao = comboDestinatario.getSelectedIndex();
		Jogador destinatario = null;
		if (posicao > 0) {
			destinatario = ativos.get(posicao - 1);
		}

		ServicoAvisos servico = new ServicoAvisos(central);

		// o serviço lança a exceção e a tela trata (mostra a mensagem pro usuário)
		try {
			int quantidade = servico.enviarAviso(campoTitulo.getText(), campoMensagem.getText(), destinatario);
			Persistencia.salvar(central);
			JOptionPane.showMessageDialog(this, quantidade + " aviso(s) enviado(s)");
			campoTitulo.setText("");
			campoMensagem.setText("");
		} catch (DadosInvalidosException e) {
			JOptionPane.showMessageDialog(this, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
		}
	}
}
