package com.poo.projeto.custo_de_impressao_3d.model;

public class ProjetoImpressao {
	private String caminhoModelo;
	private String descricao;
	private Impressora3D impressoraUsada;
	private MaterialImpressao materialUsado;
	private double quantidadeMaterial;
    private double horasImpressao;
    private double valorMaoDeObra;
    private double margemDeLucro;
	
	
	
	public ProjetoImpressao() {
	}
	public ProjetoImpressao(String caminhoModelo, String descricao, Impressora3D impressoraUsada,
			MaterialImpressao materialUsado) {
		this.caminhoModelo = caminhoModelo;
		this.descricao = descricao;
		this.impressoraUsada = impressoraUsada;
		this.materialUsado = materialUsado;
	}
	
	public double getQuantidadeMaterial() {
		return quantidadeMaterial;
	}
	public void setQuantidadeMaterial(double quantidadeMaterial) {
		this.quantidadeMaterial = quantidadeMaterial;
	}
	public double getHorasImpressao() {
		return horasImpressao;
	}
	public void setHorasImpressao(double horasImpressao) {
		this.horasImpressao = horasImpressao;
	}
	public double getValorMaoDeObra() {
		return valorMaoDeObra;
	}
	public void setValorMaoDeObra(double valorMaoDeObra) {
		this.valorMaoDeObra = valorMaoDeObra;
	}
	public double getMargemDeLucro() {
		return margemDeLucro;
	}
	public void setMargemDeLucro(double margemDeLucro) {
		this.margemDeLucro = margemDeLucro;
	}
	public Impressora3D getImpressoraUsada() {
		return impressoraUsada;
	}
	public void setImpressoraUsada(Impressora3D impressoraUsada) {
		this.impressoraUsada = impressoraUsada;
	}
	public MaterialImpressao getMaterialUsado() {
		return materialUsado;
	}
	public void setMaterialUsado(MaterialImpressao materialUsado) {
		this.materialUsado = materialUsado;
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
