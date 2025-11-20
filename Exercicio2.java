// ==================== EXERCÍCIO 2 ====================
// Sistema de Comissão de Vendedores com Herança e Polimorfismo

// Classe abstrata Vendedor

import java.util.ArrayList;
import java.util.List;

abstract class Vendedor {
    protected String nome;
    protected String codigo;
    protected double totalVendas;
    
    public Vendedor(String nome, String codigo, double totalVendas) {
        this.nome = nome;
        this.codigo = codigo;
        this.totalVendas = totalVendas;
    }
    
    // Método abstrato para calcular comissão
    public abstract double calcularComissao();
    
    public void exibirInformacoes() {
        System.out.printf("Vendedor: %s | Código: %s | Vendas: R$ %.2f | Comissão: R$ %.2f\n", 
            nome, codigo, totalVendas, calcularComissao());
    }
    
    public String getNome() { return nome; }
    public double getTotalVendas() { return totalVendas; }
}

// Vendedor Júnior
class VendedorJunior extends Vendedor {
    private static final double TAXA_COMISSAO = 0.05; // 5%
    
    public VendedorJunior(String nome, String codigo, double totalVendas) {
        super(nome, codigo, totalVendas);
    }
    
    @Override
    public double calcularComissao() {
        return totalVendas * TAXA_COMISSAO;
    }
}

// Vendedor Sênior
class VendedorSenior extends Vendedor {
    private static final double TAXA_COMISSAO = 0.08; // 8%
    private static final double BONUS_META = 500.00;
    private static final double META = 10000.00;
    
    public VendedorSenior(String nome, String codigo, double totalVendas) {
        super(nome, codigo, totalVendas);
    }
    
    @Override
    public double calcularComissao() {
        double comissao = totalVendas * TAXA_COMISSAO;
        if (totalVendas > META) {
            comissao += BONUS_META;
        }
        return comissao;
    }
}

// Gerente Comercial
class GerenteComercial extends Vendedor {
    private double salarioFixo;
    private double totalVendasEquipe;
    private static final double TAXA_COMISSAO_EQUIPE = 0.02; // 2%
    
    public GerenteComercial(String nome, String codigo, double totalVendasEquipe) {
        super(nome, codigo, 0); // Gerente não tem vendas próprias
        this.salarioFixo = 3000.00;
        this.totalVendasEquipe = totalVendasEquipe;
    }
    
    @Override
    public double calcularComissao() {
        return salarioFixo + (totalVendasEquipe * TAXA_COMISSAO_EQUIPE);
    }
    
    @Override
    public void exibirInformacoes() {
        System.out.printf("Gerente: %s | Código: %s | Vendas Equipe: R$ %.2f | Total: R$ %.2f\n", 
            nome, codigo, totalVendasEquipe, calcularComissao());
    }
}

// Classe principal para teste
public class Exercicio2 {
    public static void main(String[] args) {
        // Lista polimórfica de vendedores
        List<Vendedor> vendedores = new ArrayList<>();
        
        vendedores.add(new VendedorJunior("Pedro Alves", "J001", 8000.00));
        vendedores.add(new VendedorJunior("Lucas Martins", "J002", 6500.00));
        vendedores.add(new VendedorSenior("Fernanda Rocha", "S001", 15000.00));
        vendedores.add(new VendedorSenior("Juliana Dias", "S002", 9500.00));
        
        // Calcula total de vendas da equipe para o gerente
        double totalEquipe = vendedores.stream()
            .mapToDouble(v -> v.getTotalVendas())
            .sum();
        
        vendedores.add(new GerenteComercial("Ricardo Ferreira", "G001", totalEquipe));
        
        System.out.println("=== SISTEMA DE COMISSÃO - COM POLIMORFISMO ===\n");
        double totalComissoes = 0;
        
        for (Vendedor v : vendedores) {
            v.exibirInformacoes();
            totalComissoes += v.calcularComissao();
        }
        
        System.out.printf("\nTotal em comissões: R$ %.2f\n", totalComissoes);
        
        System.out.println("\n--- VANTAGENS DO POLIMORFISMO ---");
        System.out.println("✓ Cálculo de comissão específico para cada tipo");
        System.out.println("✓ Fácil adicionar novos tipos de vendedores");
        System.out.println("✓ Código extensível e manutenível");
        System.out.println("✓ Encapsulamento das regras de negócio");
        System.out.println("✓ Tratamento uniforme de diferentes vendedores");
        
        System.out.println("\n--- ASPECTOS NEGATIVOS SEM POLIMORFISMO ---");
        System.out.println("✗ Múltiplos if/else para verificar tipo");
        System.out.println("✗ Código duplicado e difícil de manter");
        System.out.println("✗ Difícil adicionar novos tipos");
        System.out.println("✗ Violação do princípio Open/Closed");
    }
}