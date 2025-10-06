package fag;

import java.util.Scanner;

import fag.objeto.Aluno;

public class Principal {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		Aluno alunoUm = new Aluno();
		Aluno alunoDois = new Aluno();

		System.out.println("Insira o nome do aluno um: ");
		alunoUm.setNome(scan.nextLine());
		System.out.println("Insira o nome do aluno dois: ");
		alunoDois.setNome(scan.nextLine());
		System.out.println("Insira a nota do aluno um: ");
		alunoUm.setNota(scan.nextDouble());
		System.out.println("Insira a nota do aluno dois: ");
		alunoDois.setNota(scan.nextDouble());
		
		System.out.printf("Aluno: %s, Nota: %.2f, foi aprovado?  %b.\n", alunoUm.getNome(), alunoUm.getNota(), alunoUm.isAprovado());
		System.out.printf("Aluno: %s, Nota: %.2f, foi aprovado?  %b.", alunoDois.getNome(), alunoDois.getNota(), alunoDois.isAprovado());
		
		if(alunoUm.getNota() >= 6) {
			System.out.println("Aluno aprovado");
		}else {
			System.out.println("Aluno reprovado");
		}
		
	}
	
}
