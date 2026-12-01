package br.edu.clinica.service;

import br.edu.clinica.model.RegistroClinico;
import br.edu.clinica.visitor.CalculoCustoVisitor;
import br.edu.clinica.visitor.ExportacaoAuditoriaVisitor;
import br.edu.clinica.visitor.RegistroClinicoVisitor;

import java.util.List;

/**
 * Serviço refatorado com o padrão Visitor, substituindo checagens instanceof
 * por Double Dispatch (r.aceitar(visitor)).
 */
public class VisitaService {

    public void aplicarVisitor(List<RegistroClinico> registros, RegistroClinicoVisitor visitor) {
        for (RegistroClinico r : registros) {
            r.aceitar(visitor);
        }
    }

    public void visitarRegistros(List<RegistroClinico> registros) {
        CalculoCustoVisitor custoVisitor = new CalculoCustoVisitor();
        aplicarVisitor(registros, custoVisitor);
        System.out.printf("[Service - Visitor] Faturamento total calculado (%d consultas, %d prescrições): R$ %.2f%n",
                custoVisitor.getTotalConsultas(),
                custoVisitor.getTotalPrescricoes(),
                custoVisitor.getCustoTotal());

        ExportacaoAuditoriaVisitor exportVisitor = new ExportacaoAuditoriaVisitor();
        aplicarVisitor(registros, exportVisitor);
    }
}
