package br.edu.clinica.test;

import br.edu.clinica.model.RegistroClinico;
import br.edu.clinica.model.RegistroConsulta;
import br.edu.clinica.model.RegistroPrescricao;
import br.edu.clinica.service.VisitaService;
import br.edu.clinica.visitor.CalculoCustoVisitor;
import br.edu.clinica.visitor.ExportacaoAuditoriaVisitor;

import java.util.List;

/**
 * Testes do padrão Visitor.
 * Executar: java -cp out br.edu.clinica.test.VisitorTest
 */
public class VisitorTest {

    private static int testes = 0;

    public static void main(String[] args) {
        System.out.println("=== TESTES - PADRÃO VISITOR ===");
        List<RegistroClinico> registros = List.of(
                new RegistroConsulta("c-001", "Cardiologia", 320.00),
                new RegistroPrescricao("p-010", "Amoxicilina 500mg", 2, 45.00),
                new RegistroConsulta("c-002", "Pediatria", 250.00)
        );

        VisitaService visitaService = new VisitaService();
        CalculoCustoVisitor custo = new CalculoCustoVisitor();
        ExportacaoAuditoriaVisitor exportacao = new ExportacaoAuditoriaVisitor();

        visitaService.aplicarVisitor(registros, custo);
        visitaService.aplicarVisitor(registros, exportacao);

        // 320 + (2 x 45) + 250 = 660
        verificar("Custo total = R$ 660,00", Math.abs(custo.getCustoTotal() - 660.00) < 0.001);
        verificar("2 consultas contabilizadas", custo.getTotalConsultas() == 2);
        verificar("1 prescrição contabilizada", custo.getTotalPrescricoes() == 1);
        verificar("Exportação gerou 3 linhas", exportacao.getLinhasExportadas().size() == 3);

        System.out.println("\n=== " + testes + " TESTES DO VISITOR PASSARAM ===");
    }

    private static void verificar(String descricao, boolean condicao) {
        testes++;
        if (!condicao) throw new AssertionError("FALHOU: " + descricao);
        System.out.println("  [OK] " + descricao);
    }
}
