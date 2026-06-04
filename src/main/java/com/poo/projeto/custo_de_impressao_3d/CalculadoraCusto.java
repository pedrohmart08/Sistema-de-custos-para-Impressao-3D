package com.poo.projeto.custo_de_impressao_3d;

import com.poo.projeto.custo_de_impressao_3d.model.Impressora3D;
import com.poo.projeto.custo_de_impressao_3d.model.MaterialImpressao;

public class CalculadoraCusto {

    public double calcularCustoMaterial(double gramasUsadas, MaterialImpressao material) {
        return gramasUsadas * material.getCustoPorGrama();
    }

    public double calcularCustoEnergia(Impressora3D impressora, double horasImpressao, double valorKwh) {

        double energiaKwh = (impressora.getPotencia() / 1000.0) * horasImpressao;

        return energiaKwh * valorKwh;
    }

    public double calcularCustoMaquina(Impressora3D impressora, double horasUsoPorDia) {

        double horasTotais = 2 * 365 * horasUsoPorDia;

        return impressora.getPreco() / horasTotais;
    }

    public double calcularCustoMaoObra(double horasTrabalho, double valorHora) {

        return horasTrabalho * valorHora;
    }

    public double calcularCustoTotal(double custoMaterial, double custoEnergia, double custoMaquina, double custoMaoObra, double manutencao) {

        return custoMaterial + custoEnergia + custoMaquina + custoMaoObra + manutencao;
    }

    public double calcularMargemLucro(double custoTotal, double porcentagemLucro) {

        return custoTotal * (1 + porcentagemLucro / 100.0);
    }

}