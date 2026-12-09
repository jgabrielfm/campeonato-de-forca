package Telas;

import javax.swing.JButton;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import Excecoes.SemPalavrasDisponiveisException;
import Jogo.ServicoPartidaSolo;
import Modelo.Central;
import Modelo.Dificuldade;
import Modelo.Jogador;
import Modelo.PartidaSolo;
import Modelo.Usuario;

public class TelaNovaPartidaSolo extends JPanel{

	JanelaPrincipal janela;
	Central central;
	Usuario logado;
	
	public TelaNovaPartidaSolo(JanelaPrincipal janela, Central central, Usuario logado) {
		super();
		this.janela = janela;
		this.central = central;
		this.logado = logado;
		setLayout(null);
		desenhar();
	}
	
	public void desenhar() {
		botoes();
	}
	
	public void botoes() {
		JLabel dificuldade = new JLabel("ESCOLHA A DIFICULDADE", JLabel.CENTER);
		dificuldade.setBounds(300, 60, 300, 40);
		
		JButton facil = new JButton("FACIL");
		facil.setBounds(375, 160, 150, 40);
		facil.addActionListener(e -> iniciar(Dificuldade.FACIL));
		
		JButton normal = new JButton("NORMAL");
		normal.setBounds(375, 230, 150, 40);
		normal.addActionListener(e -> iniciar(Dificuldade.NORMAL));
		
		JButton dificil = new JButton("DIFICIL");
		dificil.setBounds(375, 300, 150, 40);
		dificil.addActionListener(e -> iniciar(Dificuldade.DIFICIL));
		
		JButton voltar = new JButton("VOLTAR");
		voltar.setBounds(375, 400, 150, 40);
		voltar.addActionListener(e -> janela.mostrarMenu(logado));
		
		add(dificuldade);
		add(facil);
		add(normal);
		add(dificil);
		add(voltar);
	}
	
	private void iniciar(Dificuldade d) {
		try {
			Jogador jogador = (Jogador) logado;

			ServicoPartidaSolo servico = new ServicoPartidaSolo(central);
			
			PartidaSolo partida = servico.iniciarPartida(jogador, d);

			janela.mostrarTela(new TelaPartida(janela, central, partida));

		} catch (SemPalavrasDisponiveisException e) {
			JOptionPane.showMessageDialog(this, e.getMessage());
		}
	}
	
}
