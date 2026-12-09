package Telas;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class PainelForca extends JPanel {

    private int erros;

    public PainelForca() {
        setPreferredSize(new Dimension(200, 250));
    }

    public void setErros(int erros) {
        this.erros = erros;
        repaint();
    }
    
    public int getErros() {
    	return erros;
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawLine(20, 230, 120, 230);  // base
        g.drawLine(50, 230, 50, 20);    // poste
        g.drawLine(50, 20, 140, 20);    // viga
        g.drawLine(140, 20, 140, 50);   // corda (termina em x = 140, y = 50)
        
        if (erros >= 1) {
        	g.drawOval(125, 50, 30, 30);
        }
        if (erros >= 2) {
        	g.drawLine(140, 80, 140, 150);
        }
        if (erros >= 3) {
        	g.drawLine(140, 100, 115, 120);
        }
        if (erros >= 4) {
        	g.drawLine(140, 100, 165, 120);
        }
        if (erros >= 5) {
        	g.drawLine(140, 150, 120, 170);
        }
        if (erros >= 6) {
        	g.drawLine(140, 150, 160, 170);
        }
    }

    public static void main(String []args) {
    	
    	PainelForca forca = new PainelForca();
    	
    	JanelaPrincipal janela = new JanelaPrincipal();
    	
    	JPanel painelDeFora = new JPanel();
    	
    	JButton erro = new JButton("+1 erro");
    	erro.addActionListener(new ActionListener() {
    		public void actionPerformed(ActionEvent e) {
    			forca.setErros(forca.getErros() + 1);
    		}});
    	
    	painelDeFora.setLayout(new BorderLayout());
    	
    	painelDeFora.add(forca, BorderLayout.CENTER);
    	painelDeFora.add(erro, BorderLayout.SOUTH);
    	
    	janela.setVisible(true);
    	janela.mostrarTela(painelDeFora);
    	
    }
}
