package br.edu.clinica.visitor;

import br.edu.clinica.model.RegistroConsulta;
import br.edu.clinica.model.RegistroPrescricao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * ConcreteVisitor que exporta um relatório estruturado de auditoria clínica
 * para cada tipo de RegistroClinico visitado.
 */
public class ExportacaoAuditoriaVisitor implements RegistroClinicoVisitor {
    private final List<String> linhasExportadas = new ArrayList<>();

    @Override
    public void visitarConsulta(RegistroConsulta consulta) {
        String linha = String.format("EXPORT_CONSULTA{id='%s', especialidade='%s', valor=%.2f}",
                consulta.getId(), consulta.getEspecialidade(), consulta.getValorBase());
        linhasExportadas.add(linha);
        System.out.println("[Visitor - Exportação] " + linha);
    }

    @Override
    public void visitarPrescricao(RegistroPrescricao prescricao) {
        String linha = String.format("EXPORT_PRESCRICAO{id='%s', medicamento='%s', doses=%d}",
                prescricao.getId(), prescricao.getMedicamentoPrincipal(), prescricao.getQuantidadeItens());
        linhasExportadas.add(linha);
        System.out.println("[Visitor - Exportação] " + linha);
    }

    public List<String> getLinhasExportadas() {
        return Collections.unmodifiableList(linhasExportadas);
    }
}
