package br.edu.clinica.visitor;

import br.edu.clinica.model.RegistroConsulta;
import br.edu.clinica.model.RegistroPrescricao;

/**
 * ConcreteVisitor que calcula o faturamento/custo total de diferentes registros clínicos
 * usando Double Dispatch, sem verificações de tipo com instanceof.
 */
public class CalculoCustoVisitor implements RegistroClinicoVisitor {
    private double custoTotal = 0.0;
    private int totalConsultas = 0;
    private int totalPrescricoes = 0;

    @Override
    public void visitarConsulta(RegistroConsulta consulta) {
        double valor = consulta.getValorBase();
        custoTotal += valor;
        totalConsultas++;
        System.out.printf("[Visitor - Custo] Consulta %s (%s): R$ %.2f%n",
                consulta.getId(), consulta.getEspecialidade(), valor);
    }

    @Override
    public void visitarPrescricao(RegistroPrescricao prescricao) {
        double subtotal = prescricao.getQuantidadeItens() * prescricao.getCustoUnitarioInsumo();
        custoTotal += subtotal;
        totalPrescricoes++;
        System.out.printf("[Visitor - Custo] Prescrição %s (%s, %dx): R$ %.2f%n",
                prescricao.getId(), prescricao.getMedicamentoPrincipal(),
                prescricao.getQuantidadeItens(), subtotal);
    }

    public double getCustoTotal() {
        return custoTotal;
    }

    public int getTotalConsultas() {
        return totalConsultas;
    }

    public int getTotalPrescricoes() {
        return totalPrescricoes;
    }
}
