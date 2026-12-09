package Telas;

import javax.swing.JLabel;
import javax.swing.Timer;

public class Relogio extends JLabel{
	
	private int pontosRestantes;
	private Timer timer;
	
	public Relogio() {
		pontosRestantes = 120;
		setText("Tempo: " + pontosRestantes);
		
		timer = new Timer(1000, e -> {
			pontosRestantes--;
			setText("Tempo: " + pontosRestantes);
			
			if (pontosRestantes <= 0) {
				pontosRestantes = 0;
				parar();
			}
		});
	}
	
	public void iniciar() {
		if (pontosRestantes > 0) {
			timer.start();
		}
	}
	
	public void parar() {
		timer.stop();
	}
	
	public int getPontosRestantes() {
		return pontosRestantes;
	}
}
