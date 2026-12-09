package Modelo;

import java.util.ArrayList;

public class Central {

    private ArrayList<Usuario> usuarios = new ArrayList<>();
    private ArrayList<Palavra> palavras = new ArrayList<>();
    private ArrayList<Partida> partidas = new ArrayList<>();
    private ArrayList<Aviso> avisos = new ArrayList<>();
    private int proximoId = 0;

    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }

    public ArrayList<Palavra> getPalavras() {
        return palavras;
    }

    public ArrayList<Partida> getPartidas() {
        return partidas;
    }

    public ArrayList<Aviso> getAvisos() {
        return avisos;
    }
    
    public int gerarNovoId() {
    	return ++proximoId;
    }
    
    public void adicionarUsuario(Usuario usuario) {
    	usuarios.add(usuario);
    }
    
    public void adicionarPalavra(Palavra palavra) {
    	palavras.add(palavra);
    }
    
    public void adicionarPartida(Partida partida) {
    	partidas.add(partida);
    }
    
    public void adicionarAviso(Aviso aviso) {
    	avisos.add(aviso);
    }
    
    public void removerPalavra(Palavra palavra) {
    	palavras.remove(palavra);
    }
    
    public Jogador buscarJogadorAtivoPorLogin(String login) {
    	
    	for (Usuario u : usuarios) {
    		
    		if(u instanceof Jogador) {
    			
    			Jogador j = (Jogador) u;
    			
    			if (j.isAtivo() && j.getLogin().equals(login)) {
    				return j;
    			}
    		}
    	}
    	return null;
    }
    
    public Usuario buscarUsuarioPorEmail(String email) {
    	
    	for(Usuario u : usuarios) {
    		
    			if (email.equalsIgnoreCase(u.getEmail())) {
    				return u;
    			}
    		}
    		return null;
    }
    
    public Palavra buscarPalavra(String palavra) {
    	
    	for(Palavra p : palavras) {
    		if(palavra.equalsIgnoreCase(p.getTexto())) {
    			return p;
    		}
    	}
    	return null;
    }
    
    public Usuario buscarUsuarioPorId(int id) {
        for (Usuario u : usuarios) {
            if (u.getId() == id) {
                return u;
            }
        }
        return null;
    }
    
    public ArrayList<Jogador> listarJogadores() {
    	
    	ArrayList<Jogador> jogadores = new ArrayList<>();
    	for (Usuario u : usuarios) {
    		if (u instanceof Jogador) {
    			
    			Jogador j = (Jogador) u;
    			jogadores.add(j);
    		}
    	}
    	return jogadores;
    }
    
    public boolean existeUsuarioCadastrado() {
    	return !usuarios.isEmpty();
    }
    
}