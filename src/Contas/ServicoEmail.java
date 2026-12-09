package Contas;
import jakarta.mail.*;

import jakarta.mail.internet.*;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ServicoEmail {
	
	public void enviarEmail(String destinatario, String assunto, String texto) throws MessagingException, IOException {
		
		Properties config = new Properties();
		
		FileInputStream arquivo = new FileInputStream("config.properties");
		
		config.load(arquivo);
		arquivo.close();
		
		String usuario = config.getProperty("email.usuario");
		String senha = config.getProperty("email.senha");
		
		Properties propriedades = new Properties();
		
		propriedades.put("mail.smtp.auth", "true");
	    propriedades.put("mail.smtp.starttls.enable", "true");
	    propriedades.put("mail.smtp.host", "smtp.gmail.com");
	    propriedades.put("mail.smtp.port", "587");
	    
	    Session sessao = Session.getInstance(propriedades, new Authenticator() {
	    	public PasswordAuthentication getPasswordAuthentication() {
	    		return new PasswordAuthentication(usuario, senha);
	    		}
	    	}
	    );
	    
	    Message mensagem = new MimeMessage(sessao);

	    mensagem.setFrom(new InternetAddress(usuario));

	    mensagem.setRecipients(
	        Message.RecipientType.TO,
	        InternetAddress.parse(destinatario)
	    );

	    mensagem.setSubject(assunto);
	    mensagem.setContent(texto, "text/plain; charset=UTF-8");

	    Transport.send(mensagem);

	    System.out.println("E-mail enviado com sucesso!");
	}
	
}
