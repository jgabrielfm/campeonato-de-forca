package Persistencia;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javax.swing.JOptionPane;

import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.XStreamException;
import com.thoughtworks.xstream.io.xml.DomDriver;

import Modelo.Central;

public class Persistencia {
	
	private static final String ARQUIVO = "dados.xml";
	private static final File ACTUALFILE = new File(ARQUIVO);
	private static final DateTimeFormatter FORMATO_BACKUP = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
	
	private static XStream criarXStream() {
		XStream xs = new XStream(new DomDriver());
		xs.allowTypesByWildcard(new String[] { "Modelo.**" });	
		return xs;
	}
	
	public static void salvar(Central central) {
		
		XStream xstream = criarXStream();
		String xml = xstream.toXML(central);
		
		try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(ARQUIVO), StandardCharsets.UTF_8))){
			writer.write(xml);
		} catch (IOException e) {
			JOptionPane.showMessageDialog(null, "Não foi possível salvar os dados: " + e.getMessage());
		}
		
	}
	
	public static Central carregar() {
		
		if (!ACTUALFILE.exists()) {
			return new Central();
		}
		
		try {
			XStream xstream = criarXStream();
			return (Central) xstream.fromXML(ACTUALFILE);
			
		} catch (XStreamException e) {
			String time = LocalDateTime.now().format(FORMATO_BACKUP);
			File backup = new File("dados-corrompidos-" + time + ".xml");
			boolean rename = ACTUALFILE.renameTo(backup);
			if (rename) {
				JOptionPane.showMessageDialog(null, "Não foi possível ler os dados salvos. O arquivo foi guardado como "
						+ backup.getName() + " e o sistema vai começar sem dados.");
			} else {
				JOptionPane.showMessageDialog(null, "Não foi possível ler os dados salvos nem renomear o arquivo " + ARQUIVO + ".");
			}
			return new Central();
		}
	}
}

