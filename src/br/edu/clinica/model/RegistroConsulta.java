package br.edu.clinica.model;

import br.edu.clinica.visitor.RegistroClinicoVisitor;

/**
 * ConcreteElement representando um registro de consulta médica.
 * Implementa aceitar(visitor) via Double Dispatch.
 */
public class RegistroConsulta extends RegistroClinico {
    private final String especialidade;
    private final double valorBase;

    public RegistroConsulta(String id) {
        this(id, "Clínica Geral", 250.00);
    }

    public RegistroConsulta(String id, String especialidade, double valorBase) {
        super(id);
        this.especialidade = especialidade;
        this.valorBase = valorBase;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public double getValorBase() {
        return valorBase;
    }

    @Override
    public void aceitar(RegistroClinicoVisitor visitor) {
        visitor.visitarConsulta(this);
    }
}
