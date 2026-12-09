package Telas;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import Modelo.Central;
import Modelo.Jogador;

public class TelaResultado extends JPanel {

    private JanelaPrincipal janela;
    private Central central;
    private Jogador jogador;

    public TelaResultado(JanelaPrincipal janela, Central central, Jogador jogador, boolean venceu, int pontosPalavra, int bonusEficiencia, int bonusTempo, int total) {
        this.janela = janela;
        this.central = central;
        this.jogador = jogador;
        
        this.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));       
        JLabel texto = new JLabel(venceu ? "Vitória" : "Derrota");
        JLabel lblPontosPalavra = new JLabel("Pontos da palavra: " + pontosPalavra);
        JLabel lblBonusEficiencia = new JLabel("Bônus de eficiência: " + bonusEficiencia);
        JLabel lblBonusTempo = new JLabel("Bônus de tempo: " + bonusTempo);
        JLabel lblTotal = new JLabel("Total Pontos: " + total);
        
       //Criação dos botões com ação
        JButton jogarNovamente = new JButton("Jogar Novamente");
    	jogarNovamente.addActionListener(new ActionListener() {
    		public void actionPerformed(ActionEvent e) {
    			janela.mostrarTela(new TelaNovaPartidaSolo(janela, central, jogador));
    		}
    	});
    	
    	JButton voltarMenu = new JButton("Voltar ao MENU");
    	voltarMenu.addActionListener(new ActionListener() {
    		public void actionPerformed(ActionEvent e) {
    			janela.mostrarMenu(jogador);
    		}
    	});
    	
        texto.setAlignmentX(CENTER_ALIGNMENT);
        lblPontosPalavra.setAlignmentX(CENTER_ALIGNMENT);
        lblBonusTempo.setAlignmentX(CENTER_ALIGNMENT);
        lblBonusEficiencia.setAlignmentX(CENTER_ALIGNMENT);
        lblTotal.setAlignmentX(CENTER_ALIGNMENT);
        jogarNovamente.setAlignmentX(CENTER_ALIGNMENT);
        voltarMenu.setAlignmentX(CENTER_ALIGNMENT);
    	
        this.add(texto);
        this.add(Box.createVerticalStrut(20));
        this.add(lblPontosPalavra);
        this.add(lblBonusEficiencia);
        this.add(lblBonusTempo);
        this.add(Box.createVerticalStrut(20));
        this.add(lblTotal);    
        this.add(Box.createVerticalStrut(10));
    	this.add(jogarNovamente);
    	this.add(voltarMenu);
    	
        
        }
}	