package com.poo.projeto.custo_de_impressao_3d.model;

public class MaterialImpressao {
	private String material;
	private String densidade;
	private double custoPorGrama;
	
	
	
	public MaterialImpressao() {
	}
	public MaterialImpressao(String material, String densidade, double custoPorGrama) {
		this.material = material;
		this.densidade = densidade;
		this.custoPorGrama = custoPorGrama;
	}
	public String getMaterial() {
		return material;
	}
	public void setMaterial(String material) {
		this.material = material;
	}
	public String getDensidade() {
		return densidade;
	}
	public void setDensidade(String densidade) {
		this.densidade = densidade;
	}
	public double getCustoPorGrama() {
		return custoPorGrama;
	}
	public void setCustoPorGrama(double custoPorGrama) {
		this.custoPorGrama = custoPorGrama;
	}
	@Override
	public String toString() {
		
		return material;
	}
	
	
}
