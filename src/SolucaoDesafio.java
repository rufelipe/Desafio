import com.google.gson.Gson;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.UUID;

public class SolucaoDesafio {

    private static final Gson gson = new Gson();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("      INICIANDO SOLUÇÃO DOS DESAFIOS     ");
        System.out.println("=========================================");

        calcularComissoes();

        System.out.println("\nPressione ENTER para ir para o Desafio 2...");
        scanner.nextLine();

        movimentarEstoque();

        System.out.println("\nPressione ENTER para ir para o Desafio 3...");
        scanner.nextLine();

        calcularJuros();

        System.out.println("\n--- FIM DOS DESAFIOS ---");
        scanner.close();
    }

    private static void calcularComissoes() {
        System.out.println("\n>>> 1. RELATÓRIO DE COMISSÕES");

        String jsonVendas = """
        {
          "vendas": [
            { "vendedor": "João Silva", "valor": 1200.50 },
            { "vendedor": "João Silva", "valor": 950.75 },
            { "vendedor": "João Silva", "valor": 1800.00 },
            { "vendedor": "João Silva", "valor": 1400.30 },
            { "vendedor": "João Silva", "valor": 1100.90 },
            { "vendedor": "João Silva", "valor": 1550.00 },
            { "vendedor": "João Silva", "valor": 1700.80 },
            { "vendedor": "João Silva", "valor": 250.30 },
            { "vendedor": "João Silva", "valor": 480.75 },
            { "vendedor": "João Silva", "valor": 320.40 },
           
            { "vendedor": "Maria Souza", "valor": 2100.40 },
            { "vendedor": "Maria Souza", "valor": 1350.60 },
            { "vendedor": "Maria Souza", "valor": 950.20 },
            { "vendedor": "Maria Souza", "valor": 1600.75 },
            { "vendedor": "Maria Souza", "valor": 1750.00 },
            { "vendedor": "Maria Souza", "valor": 1450.90 },
            { "vendedor": "Maria Souza", "valor": 400.50 },
            { "vendedor": "Maria Souza", "valor": 180.20 },
            { "vendedor": "Maria Souza", "valor": 90.75 },
           
            { "vendedor": "Carlos Oliveira", "valor": 800.50 },
            { "vendedor": "Carlos Oliveira", "valor": 1200.00 },
            { "vendedor": "Carlos Oliveira", "valor": 1950.30 },
            { "vendedor": "Carlos Oliveira", "valor": 1750.80 },
            { "vendedor": "Carlos Oliveira", "valor": 1300.60 },
            { "vendedor": "Carlos Oliveira", "valor": 300.40 },
            { "vendedor": "Carlos Oliveira", "valor": 500.00 },
            { "vendedor": "Carlos Oliveira", "valor": 125.75 },
           
            { "vendedor": "Ana Lima", "valor": 1000.00 },
            { "vendedor": "Ana Lima", "valor": 1100.50 },
            { "vendedor": "Ana Lima", "valor": 1250.75 },
            { "vendedor": "Ana Lima", "valor": 1400.20 },
            { "vendedor": "Ana Lima", "valor": 1550.90 },
            { "vendedor": "Ana Lima", "valor": 1650.00 },
            { "vendedor": "Ana Lima", "valor": 75.30 },
            { "vendedor": "Ana Lima", "valor": 420.90 },
            { "vendedor": "Ana Lima", "valor": 315.40 }
          ]
        }
        """;

        DadosVendas dados = gson.fromJson(jsonVendas, DadosVendas.class);
        Map<String, Double> totalComissoes = new HashMap<>();

        for (Venda v : dados.vendas) {
            double comissao = 0.0;

            if (v.valor < 100) {
                comissao = 0.0;
            } else if (v.valor < 500) {
                comissao = v.valor * 0.01;
            } else {
                comissao = v.valor * 0.05;
            }

            totalComissoes.put(v.vendedor, totalComissoes.getOrDefault(v.vendedor, 0.0) + comissao);
        }

        System.out.println("-----------------------------------------");
        for (Map.Entry<String, Double> entrada : totalComissoes.entrySet()) {
            System.out.printf("Vendedor: %-15s | Total Comissão: R$ %.2f%n",
                    entrada.getKey(), entrada.getValue());
        }
        System.out.println("-----------------------------------------");
    }

    private static void movimentarEstoque() {
        System.out.println("\n>>> 2. CONTROLE DE ESTOQUE");

        // JSON exato do enunciado
        String jsonEstoque = """
        {
            "estoque":
            [
              { "codigoProduto": 101, "descricaoProduto": "Caneta Azul", "estoque": 150 },
              { "codigoProduto": 102, "descricaoProduto": "Caderno Universitário", "estoque": 75 },
              { "codigoProduto": 103, "descricaoProduto": "Borracha Branca", "estoque": 200 },
              { "codigoProduto": 104, "descricaoProduto": "Lápis Preto HB", "estoque": 320 },
              { "codigoProduto": 105, "descricaoProduto": "Marcador de Texto Amarelo", "estoque": 90 }
            ]
        }
        """;

        DadosEstoque dados = gson.fromJson(jsonEstoque, DadosEstoque.class);

        System.out.println("Produtos disponíveis: 101, 102, 103, 104, 105");

        String idMovimentacao = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        System.out.println("Gerando protocolo único... ID: " + idMovimentacao);

        System.out.print("Digite o Código do Produto para alterar: ");
        int codigoProduto = scanner.nextInt();

        System.out.println("Qual o tipo de movimentação?");
        System.out.println("[1] Entrada (Adicionar ao estoque)");
        System.out.println("[2] Saída (Retirar do estoque)");
        System.out.print("Opção: ");
        int tipoMovimento = scanner.nextInt();

        System.out.print("Digite a Quantidade (apenas números): ");
        int quantidade = Math.abs(scanner.nextInt());
        scanner.nextLine();

        boolean encontrado = false;
        String descricao = "";

        System.out.println("\n...Processando movimentação...");

        for (Produto p : dados.estoque) {
            if (p.codigoProduto == codigoProduto) {
                int estoqueAnterior = p.estoque;

                if (tipoMovimento == 1) {
                    p.estoque += quantidade;
                    descricao = "Entrada de Mercadoria";
                } else if (tipoMovimento == 2) {
                    p.estoque -= quantidade;
                    descricao = "Saída de Mercadoria";
                } else {
                    System.out.println("Opção inválida! Nenhuma alteração feita.");
                    return;
                }

                encontrado = true;

                System.out.println("=========================================");
                System.out.println("      COMPROVANTE DE MOVIMENTAÇÃO        ");
                System.out.println("=========================================");
                System.out.println("ID Movimentação : " + idMovimentacao);
                System.out.println("Descrição       : " + descricao);
                System.out.println("Produto         : " + p.descricaoProduto);
                System.out.println("Estoque Anterior: " + estoqueAnterior);
                System.out.println("Qtd Movimentada : " + (tipoMovimento == 1 ? "+" : "-") + quantidade);
                System.out.println("-----------------------------------------");
                System.out.println("ESTOQUE FINAL   : " + p.estoque);
                System.out.println("=========================================");
                break;
            }
        }

        if (!encontrado) {
            System.out.println("ERRO: Produto " + codigoProduto + " não encontrado na lista.");
        }
    }

    private static void calcularJuros() {
        System.out.println("\n>>> 3. CÁLCULO DE JUROS POR ATRASO");

        double valorBoleto = 1000.00;

        LocalDate dataVencimento = LocalDate.of(2025, 10, 30);

        LocalDate dataHoje = LocalDate.now();

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("Valor do Boleto : R$ " + valorBoleto);
        System.out.println("Vencimento      : " + dataVencimento.format(fmt));
        System.out.println("Data de Hoje    : " + dataHoje.format(fmt));

        if (dataHoje.isAfter(dataVencimento)) {
            long diasAtraso = ChronoUnit.DAYS.between(dataVencimento, dataHoje);

            double taxaDiaria = 0.025;
            double valorJuros = valorBoleto * taxaDiaria * diasAtraso;
            double valorTotal = valorBoleto + valorJuros;

            System.out.println("\n--- RESULTADO ---");
            System.out.println("Dias de Atraso  : " + diasAtraso + " dias");
            System.out.printf("Juros (2,5%%/dia): R$ %.2f%n", valorJuros);
            System.out.printf("TOTAL A PAGAR   : R$ %.2f%n", valorTotal);
        } else {
            System.out.println("\nO boleto não está vencido!");
        }
    }

    static class DadosVendas {
        List<Venda> vendas;
    }
    static class Venda {
        String vendedor;
        double valor;
    }
    static class DadosEstoque {
        List<Produto> estoque;
    }
    static class Produto {
        int codigoProduto;
        String descricaoProduto;
        int estoque;
    }
}