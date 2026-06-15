package model;

import java.time.LocalDate;

public class Eleitor {
	protected Integer codEleitor;
	protected String nomeEleitor;
	protected LocalDate dataCadastro;
	
	public Eleitor(Integer codEleitor, String nomeEleitor, LocalDate dataCadastro) {
	
		this.codEleitor = codEleitor;
		this.nomeEleitor = nomeEleitor;
		this.dataCadastro = dataCadastro;
	}
	
}