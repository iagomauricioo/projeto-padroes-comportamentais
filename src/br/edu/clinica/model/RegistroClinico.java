package br.edu.clinica.model;

import br.edu.clinica.visitor.RegistroClinicoVisitor;

/**
 * Elemento abstrato (Visitable) da hierarquia de registros clínicos para o padrão Visitor.
 */
public abstract class RegistroClinico {
    private final String id;

    protected RegistroClinico(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public abstract void aceitar(RegistroClinicoVisitor visitor);
}
