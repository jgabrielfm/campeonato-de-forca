package Modelo;

public abstract class Usuario {
	
	private int id;
	private String nome;
	private String email;
	private String senha;
	private boolean ativo;
	private String codigoRecuperacao;
	
	public Usuario(int id, String nome, String email, String senha) {
		this.id = id;
		this.nome = nome;
		this.email = email;
		this.senha = senha;
		this.ativo = true;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	public int getId() {
		return id;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getNome() {
		return nome;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getEmail() {
		return email;
	}
	public void setSenha(String senha) {
		this.senha = senha;
	}
	public String getSenha() {
		return senha;
	}
	public void setAtivo(boolean ativo) {
		this.ativo = ativo;
	}
	public boolean isAtivo() {
		return ativo;
	}
	public String getCodigoRecuperacao() {
		return codigoRecuperacao;
	}
	public void setCodigoRecuperacao(String codigoRecuperacao) {
		this.codigoRecuperacao = codigoRecuperacao;
	}

	public String toString() {
		return ("Nome: " + nome + " Email: " + email);
	}
	
	
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		
		Usuario outro = (Usuario) obj;
		return this.id == outro.id;
	}
}
