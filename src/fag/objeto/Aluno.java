package fag.objeto;

public class Aluno {

	private String nome;
	private double nota;

	public Aluno() {
		
	}
	
	public Aluno(String nome, double nota) {
		setNome(nome);
		setNota(nota);
	}
	
	public String getNome() {
		return this.nome;
	}
	
	public void setNome(String nome) {
		if(nome != null && !nome.isBlank()) {
			this.nome = nome;
		}
	}
	
	public double getNota() {
		return this.nota;
	}
	
	public void setNota(double nota) {
		if(nota >= 0 && nota <= 10) {
			this.nota = nota;
		}
	}
	
	public boolean isAprovado() {
		return nota >= 6;
	}
	
	
	
	
}
