package Telas;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

import Excecoes.ContaInativaException;
import Excecoes.CredenciaisInvalidasException;
import Excecoes.DadosInvalidosException;
import Excecoes.SemPalavrasDisponiveisException;
import Jogo.ControleConfronto;
import Jogo.ServicoConfronto;
import Modelo.Central;
import Modelo.Jogador;
import Modelo.Usuario;
import Persistencia.Persistencia;

public class TelaEscolherOponente extends JPanel{
	private JanelaPrincipal janela;
	private Central central;
	private Usuario logado;

	private JTextField campoEmail;
	private JPasswordField campoSenha;

	public TelaEscolherOponente(JanelaPrincipal janela, Central central, Usuario logado) {
		super();
		this.janela = janela;
		this.central = central;
		this.logado = logado;
		setLayout(null);
		desenhar();
	}
	
	public void desenhar() {
		lista();
		formulario();
	}
	
	private void lista() {
		JLabel titulo = new JLabel("JOGADORES ATIVOS");
		titulo.setBounds(50, 40, 300, 30);

		JPanel painelBotoes = new JPanel(new GridLayout(0, 1, 0, 10));

		for (Jogador j : central.listarJogadores()) {
			if (j.isAtivo() && !j.equals(logado)) {
				JButton botao = new JButton(j.getNome() + " (" + j.getLogin() + ")");
				botao.addActionListener(e -> campoEmail.setText(j.getEmail()));
				painelBotoes.add(botao);
			}
		}

		JPanel topo = new JPanel(new BorderLayout());
		topo.add(painelBotoes, BorderLayout.NORTH);

		JScrollPane rolagem = new JScrollPane(topo);
		rolagem.setBounds(50, 80, 300, 400);
		
		add(titulo);
		add(rolagem);
	}
	
	private void formulario() {
		JLabel titulo = new JLabel("LOGIN DO OPONENTE");
		titulo.setBounds(500, 40, 300, 30);

		JLabel labelEmail = new JLabel("E-mail");
		labelEmail.setBounds(500, 90, 300, 25);

		campoEmail = new JTextField();
		campoEmail.setBounds(500, 115, 300, 30);

		JLabel labelSenha = new JLabel("Senha");
		labelSenha.setBounds(500, 160, 300, 25);

		campoSenha = new JPasswordField();
		campoSenha.setBounds(500, 185, 300, 30);

		JButton confirmar = new JButton("CONFIRMAR E JOGAR");
		confirmar.setBounds(500, 250, 300, 40);
		confirmar.addActionListener(e -> confirmar());

		JButton voltar = new JButton("VOLTAR");
		voltar.setBounds(500, 310, 300, 40);
		voltar.addActionListener(e -> janela.mostrarMenu(logado));
		
		add(titulo);
		add(labelEmail);
		add(campoEmail);
		add(labelSenha);
		add(campoSenha);
		add(confirmar);
		add(voltar);
	}
	
	private void confirmar() {
		try {
			Jogador j1 = (Jogador) logado;
			ServicoConfronto servico = new ServicoConfronto(central);

			String email = campoEmail.getText().trim();
			String senha = new String(campoSenha.getPassword());

			Jogador j2 = servico.autenticarAdversario(email, senha, j1);  
			ControleConfronto controle = servico.iniciarConfronto(j1, j2); 
			Persistencia.salvar(central);  

			janela.mostrarTela(new TelaPartidaCompetitiva(janela, central, logado, controle));
			
		} catch (CredenciaisInvalidasException | ContaInativaException | DadosInvalidosException | SemPalavrasDisponiveisException ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage());
		}
	}
	
}
