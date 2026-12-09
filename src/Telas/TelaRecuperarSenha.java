package Telas;

import java.awt.BorderLayout;  

import java.awt.CardLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import jakarta.mail.MessagingException;
import java.io.IOException;

import Excecoes.CodigoInvalidoException;
import Excecoes.DadosInvalidosException;
import Excecoes.UsuarioNaoEncontradoException;

import Modelo.Central;
import Modelo.Usuario;
import Contas.ServicoSenha;
import Persistencia.Persistencia;

public class TelaRecuperarSenha extends JPanel {
	
	private JanelaPrincipal janela;
	private Central central; 
	private ServicoSenha servico;
	
	private CardLayout cardLayout;
	private JPanel painelEtapas;
	
	private JTextField campoEmail;
	private JTextField campoCodigo;
	private JPasswordField campoNovaSenha;
	
	private JButton botaoEnviarCodigo;
	private JButton botaoRedefinir;
	
	public TelaRecuperarSenha(JanelaPrincipal janela, Central central, Usuario logado) {
		this.janela = janela;
		this.central = central;
		this.servico = new ServicoSenha(central);
		
		setLayout(new BorderLayout());
		
		JLabel titulo = new JLabel(
				"Recuperação de senha",
				JLabel.CENTER);
		
		add(titulo, BorderLayout.NORTH);
		
		cardLayout = new CardLayout();
		painelEtapas = new JPanel(cardLayout);
		
		criarEtapaEmail();
		criarEtapaCodigo();
		
		add(painelEtapas, BorderLayout.CENTER);
		
		cardLayout.show(painelEtapas, "EMAIL");
	}
	
	private void criarEtapaEmail() {
		
		JPanel painel = new JPanel(new GridBagLayout());
		
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(10, 10, 10, 10);
		
		JLabel labelEmail = new JLabel("E-mail");
		
		campoEmail = new JTextField(20);
		
		botaoEnviarCodigo = new JButton("Enviar codigo");
		
		gbc.gridx = 0;
		gbc.gridy = 0;
		painel.add(labelEmail, gbc);
		
		gbc.gridx = 1;
		painel.add(campoEmail, gbc);
		
		gbc.gridx = 0;
		gbc.gridy = 1;
		gbc.gridwidth = 2;
		painel.add(botaoEnviarCodigo, gbc);
		
		botaoEnviarCodigo.addActionListener(e -> solicitarCodigo());
		
		JButton botaoVoltar = new JButton("Voltar");
		botaoVoltar.addActionListener(e -> janela.mostrarTela(new TelaLogin(janela, central)));
		gbc.gridy = 2;
		painel.add(botaoVoltar, gbc);
		
		painelEtapas.add(painel, "EMAIL");
	}
	
	private void criarEtapaCodigo() {
		JPanel painel = new JPanel(new GridBagLayout());
		
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(10, 10 , 10,10);
		
		JLabel labelCodigo = new JLabel("Código recebido: ");
		campoCodigo = new JTextField(20);
		
		JLabel labelSenha = new JLabel("Nova senha: ");
		campoNovaSenha = new JPasswordField(20);
		
		botaoRedefinir = new JButton("Redefinir senha");
		
		gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        painel.add(labelCodigo, gbc);

        gbc.gridx = 1;
        painel.add(campoCodigo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        painel.add(labelSenha, gbc);

        gbc.gridx = 1;
        painel.add(campoNovaSenha, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        painel.add(botaoRedefinir, gbc);

        botaoRedefinir.addActionListener(e -> redefinirSenha());
        JButton botaoVoltarEmail = new JButton("Voltar");
        botaoVoltarEmail.addActionListener(e -> cardLayout.show(painelEtapas, "EMAIL"));
        gbc.gridy = 3;
        painel.add(botaoVoltarEmail, gbc);

        painelEtapas.add(painel, "CODIGO");
	}
	
	private void solicitarCodigo(){
		
		String email = campoEmail.getText().trim();
		
		try {
			
			servico.solicitarRecuperacao(email);
			
			JOptionPane.showMessageDialog(this,
					"Código enviado para seu e-mail");
			
			cardLayout.show(painelEtapas, "CODIGO");
			
		} catch (UsuarioNaoEncontradoException e) {
			
			JOptionPane.showMessageDialog(this, e.getMessage());
			
		} catch (MessagingException | IOException e) {
			JOptionPane.showMessageDialog(this, "Não foi possível enviar o e-mail: " + e.getMessage());
		}
	}
	
	private void redefinirSenha() {
		
		String email = campoEmail.getText().trim();
		String codigo = campoCodigo.getText().trim();
		String novaSenha = new String(campoNovaSenha.getPassword());
		
		try {
			
			servico.redefinirSenha(email, codigo, novaSenha);
			
			Persistencia.salvar(central);
			
			JOptionPane.showMessageDialog(this,
					"Senha redefinida com sucesso");
			
			janela.mostrarTela(new TelaLogin(janela, central));
			
		} catch (UsuarioNaoEncontradoException | CodigoInvalidoException |
				DadosInvalidosException e) {
			
			JOptionPane.showMessageDialog(this, e.getMessage());
		}
	}
}
	

