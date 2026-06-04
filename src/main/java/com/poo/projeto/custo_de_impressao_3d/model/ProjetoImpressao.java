package com.poo.projeto.custo_de_impressao_3d.model;

public class ProjetoImpressao {
	private String caminhoModelo;
	private String descricao;
	
	
	
	public ProjetoImpressao() {
		
	}

	public ProjetoImpressao(String caminhoModelo, String descricao) {
		this.caminhoModelo = caminhoModelo;
		this.descricao = descricao;
	}
	
	public String getCaminhoModelo() {
		return caminhoModelo;
	}
	public void setCaminhoModelo(String caminhoModelo) {
		this.caminhoModelo = caminhoModelo;
	}
	public String getDescricao() {
		return descricao;
	}
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	
	

}
