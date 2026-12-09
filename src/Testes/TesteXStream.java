package Testes;

import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;

import java.io.File;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;

import Modelo.Jogador;

public class TesteXStream {
	
	public static void main(String[] args) {
		
	Jogador bruno = new Jogador(5, "Brunó", "brunoyves", "bruno", "bruno");
	
	XStream xstream = new XStream(new DomDriver());
	xstream.allowTypesByWildcard(new String[] { "Modelo.**" });	
	String xml = xstream.toXML(bruno);
	
	try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream("jogador.xml"), StandardCharsets.UTF_8))){
		
		writer.write(xml);
		System.out.println("Arquivo salvo com sucesso!");
		
	} catch (IOException e) {
		System.out.println("Erro ao gravar o arquivo: " + e.getMessage());
	}
			
		
	File playerBruno = new File("jogador.xml");
	
	Object x = xstream.fromXML(playerBruno);
	
	Jogador y = (Jogador) x;
	System.out.println(y.getLogin() + " " + y.getNome());
	
	
	}
	
}
