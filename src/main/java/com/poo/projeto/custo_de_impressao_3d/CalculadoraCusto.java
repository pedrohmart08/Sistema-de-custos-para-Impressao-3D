package com.poo.projeto.custo_de_impressao_3d;

import com.poo.projeto.custo_de_impressao_3d.model.Impressora3D;
import com.poo.projeto.custo_de_impressao_3d.model.MaterialImpressao;

public class CalculadoraCusto {

    public double calcularCustoMaquina(Impressora3D impressora, double horasImpressao) {
    	double horas_vida_util= 2 * 365 * 8;
        double custoPorHora = impressora.getPreco() / horas_vida_util;
        return custoPorHora * horasImpressao;
    }

    public double calcularCustoMaterial(double gramasUsadas, MaterialImpressao material) {
        return gramasUsadas * material.getCustoPorGrama();
    }

    public double calcularCustoEnergia(Impressora3D impressora, double horasImpressao) {
    	double valorKwh = 1.05;
    	double energiaKwh = (impressora.getPotencia() / 1000.0) * horasImpressao;
        return energiaKwh * valorKwh;
    }

    public double calcularCustoMaoObra(double horasTrabalho, double valorHora) {
        return horasTrabalho * valorHora;
    }

    public double ajustarQuantidadePorFalha(double gramasUsadas) {
        return gramasUsadas * 1.10;
    }

    public double calcularCustoManutencao(double custoMaquina) {
        return custoMaquina * 0.10;
    }

    public double calcularCustoTotal(double custoMaterial, double custoEnergia,
                                      double custoMaquina, double custoMaoObra,
                                      double custoManutencao) {
        return custoMaterial + custoEnergia + custoMaquina + custoMaoObra + custoManutencao;
    }

    public double calcularValorVenda(double custoTotal, double porcentagemLucro) {
        return custoTotal * (1 + porcentagemLucro / 100.0);
    }
}