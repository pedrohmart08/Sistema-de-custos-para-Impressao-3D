package com.poo.projeto.custo_de_impressao_3d.model;

public class Impressora3D {
	private String modelo;
	private double preco;
	private double potencia;
	private String caminhoImagem;
	private String descricao;
	
	
	
	public Impressora3D() {
	}
	public Impressora3D(String modelo, double preco, double potencia, String caminhoImagem, String descricao) {
		this.modelo = modelo;
		this.preco = preco;
		this.potencia = potencia;
		this.caminhoImagem = caminhoImagem;
		this.descricao = descricao;
	}
	public String getModelo() {
		return modelo;
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public double getPreco() {
		return preco;
	}
	public void setPreco(double preco) {
		this.preco = preco;
	}
	public double getPotencia() {
		return potencia;
	}
	public void setPotencia(double potencia) {
		this.potencia = potencia;
	}
	public String getCaminhoImagem() {
		return caminhoImagem;
	}
	public void setCaminhoImagem(String caminhoImagem) {
		this.caminhoImagem = caminhoImagem;
	}
	public String getDescricao() {
		return descricao;
	}
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	
	@Override
	public String toString() {
		return modelo;
	}
}
