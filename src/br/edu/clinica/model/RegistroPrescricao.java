package br.edu.clinica.model;

import br.edu.clinica.visitor.RegistroClinicoVisitor;

/**
 * ConcreteElement representando um registro de prescrição médica.
 * Implementa aceitar(visitor) via Double Dispatch.
 */
public class RegistroPrescricao extends RegistroClinico {
    private final String medicamentoPrincipal;
    private final int quantidadeItens;
    private final double custoUnitarioInsumo;

    public RegistroPrescricao(String id) {
        this(id, "Amoxicilina 500mg", 3, 45.00);
    }

    public RegistroPrescricao(String id, String medicamentoPrincipal, int quantidadeItens, double custoUnitarioInsumo) {
        super(id);
        this.medicamentoPrincipal = medicamentoPrincipal;
        this.quantidadeItens = quantidadeItens;
        this.custoUnitarioInsumo = custoUnitarioInsumo;
    }

    public String getMedicamentoPrincipal() {
        return medicamentoPrincipal;
    }

    public int getQuantidadeItens() {
        return quantidadeItens;
    }

    public double getCustoUnitarioInsumo() {
        return custoUnitarioInsumo;
    }

    @Override
    public void aceitar(RegistroClinicoVisitor visitor) {
        visitor.visitarPrescricao(this);
    }
}
