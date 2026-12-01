package br.edu.clinica.visitor;

import br.edu.clinica.model.RegistroConsulta;
import br.edu.clinica.model.RegistroPrescricao;

/**
 * Interface Visitor do padrão Visitor (GoF).
 * Declara métodos de visita específicos para cada elemento concreto da hierarquia RegistroClinico.
 */
public interface RegistroClinicoVisitor {
    void visitarConsulta(RegistroConsulta consulta);
    void visitarPrescricao(RegistroPrescricao prescricao);
}
