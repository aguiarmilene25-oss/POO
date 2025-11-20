// ==================== EXERCÍCIO 1 ====================
// Sistema de Pagamento de Professores com Herança e Polimorfismo

import java.util.ArrayList;
import java.util.List;

// Classe abstrata Professor
abstract class Professor {
    protected String nome;
    protected String matricula;
    
    public Professor(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
    }
    
    // Método abstrato para calcular pagamento
    public abstract double calcularPagamento();
    
    public void exibirInformacoes() {
        System.out.printf("Professor: %s | Matrícula: %s | Pagamento: R$ %.2f\n", 
            nome, matricula, calcularPagamento());
    }
    
    public String getNome() { return nome; }
    public String getMatricula() { return matricula; }
}

// Professor Horista
class ProfessorHorista extends Professor {
    private int horasAula;
    private static final double VALOR_HORA = 85.00;
    private static final int MAX_HORAS_MES = 160;
    
    public ProfessorHorista(String nome, String matricula, int horasAula) {
        super(nome, matricula);
        this.horasAula = Math.min(horasAula, MAX_HORAS_MES);
    }
    
    @Override
    public double calcularPagamento() {
        return horasAula * VALOR_HORA;
    }
}

// Professor Dedicação Exclusiva
class ProfessorDedicacaoExclusiva extends Professor {
    private boolean temMestradoOuDoutorado;
    private static final double SALARIO_FIXO = 8000.00;
    private static final double ADICIONAL_TITULACAO = 1500.00;
    
    public ProfessorDedicacaoExclusiva(String nome, String matricula, boolean temMestradoOuDoutorado) {
        super(nome, matricula);
        this.temMestradoOuDoutorado = temMestradoOuDoutorado;
    }
    
    @Override
    public double calcularPagamento() {
        double pagamento = SALARIO_FIXO;
        if (temMestradoOuDoutorado) {
            pagamento += ADICIONAL_TITULACAO;
        }
        return pagamento;
    }
}

// Professor Pesquisador
class ProfessorPesquisador extends Professor {
    private int projetosAtivos;
    private static final double SALARIO_BASE = 5000.00;
    private static final double BOLSA_POR_PROJETO = 2000.00;
    
    public ProfessorPesquisador(String nome, String matricula, int projetosAtivos) {
        super(nome, matricula);
        this.projetosAtivos = projetosAtivos;
    }
    
    @Override
    public double calcularPagamento() {
        return SALARIO_BASE + (projetosAtivos * BOLSA_POR_PROJETO);
    }
}

// Classe principal para teste
public class Exercicio1 {
    public static void main(String[] args) {
        // Lista polimórfica heterogênea
        List<Professor> professores = new ArrayList<>();
        
        professores.add(new ProfessorHorista("João Silva", "H001", 120));
        professores.add(new ProfessorHorista("Maria Santos", "H002", 80));
        professores.add(new ProfessorDedicacaoExclusiva("Carlos Oliveira", "D001", true));
        professores.add(new ProfessorDedicacaoExclusiva("Ana Costa", "D002", false));
        professores.add(new ProfessorPesquisador("Roberto Lima", "P001", 3));
        professores.add(new ProfessorPesquisador("Paula Souza", "P002", 1));
        
        System.out.println("=== SISTEMA DE PAGAMENTO - COM POLIMORFISMO ===\n");
        double totalFolha = 0;
        
        for (Professor prof : professores) {
            prof.exibirInformacoes();
            totalFolha += prof.calcularPagamento();
        }
        
        System.out.printf("\nTotal da folha de pagamento: R$ %.2f\n", totalFolha);
        
        System.out.println("\n--- VANTAGENS DO POLIMORFISMO ---");
        System.out.println("✓ Código mais limpo e organizado");
        System.out.println("✓ Fácil adicionar novos tipos de professores");
        System.out.println("✓ Lista heterogênea com tipos diferentes");
        System.out.println("✓ Manutenção simplificada");
        System.out.println("✓ Reutilização de código através de herança");
    }
}