import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class SistemaEstoque {

    private static List<Produto> estoque = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");
            System.out.println();
            switch (opcao) {
                case 1 -> cadastrarProduto();
                case 2 -> listar();
                case 3 -> filtrarPorCategoria();
                case 4 -> ordenar();
                case 5 -> removerElemento();
                case 6 -> atualizarPreco();
                case 7 -> listagemComSubtotal();
                case 0 -> System.out.println("Encerrando o sistema. Até logo!");
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
            System.out.println();
        } while (opcao != 0);
    }

    // ─────────────────────────────────────────────────────────
    // Menu
    // ─────────────────────────────────────────────────────────
    private static void exibirMenu() {

        System.out.println("      SISTEMA DE CONTROLE DE ESTOQUE     ");
        System.out.println("  1 - Cadastrar produto                   ");
        System.out.println("  2 - Listar                              ");
        System.out.println("  3 - Filtrar por categoria               ");
        System.out.println("  4 - Ordenar                             ");
        System.out.println("  5 - Remover elemento                    ");
        System.out.println("  6 - Atualizar preço                     ");
        System.out.println("  7 - Listagem com subtotal por categoria ");
        System.out.println("  0 - Sair                                ");
    }

    // 1 - Cadastrar (apenas 1 produto por vez)
    private static void cadastrarProduto() {
        System.out.println("=== CADASTRAR PRODUTO ===");
        System.out.print("Nome: ");
        String nome = scanner.nextLine().trim();

        // Verifica duplicidade
        for (Produto p : estoque) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                System.out.println("Produto já cadastrado com esse nome!");
                return;
            }
        }

        System.out.print("Descrição: ");
        String descricao = scanner.nextLine().trim();

        int qtd = lerInteiro("Quantidade em estoque: ");
        double preco = lerDouble("Preço unitário (R$): ");

        System.out.print("Categoria: ");
        String categoria = scanner.nextLine().trim();

        int qtdMin = lerInteiro("Quantidade mínima: ");

        estoque.add(new Produto(nome, descricao, qtd, preco, categoria, qtdMin));
        System.out.println("Produto \"" + nome + "\" cadastrado com sucesso!");
    }


    // 2 - Listar todos
    private static void listar() {
        System.out.println("=== LISTA DE PRODUTOS ===");
        if (estoque.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }
        cabecalho();
        for (Produto p : estoque) {
            System.out.println(p);
        }
        System.out.println("Total de produtos: " + estoque.size());
    }


    // 3 - Filtrar por categoria
    private static void filtrarPorCategoria() {
        System.out.println("=== FILTRAR POR CATEGORIA ===");
        System.out.print("Informe a categoria: ");
        String cat = scanner.nextLine().trim();

        List<Produto> resultado = new ArrayList<>();
        for (Produto p : estoque) {
            if (p.getCategoria().equalsIgnoreCase(cat)) {
                resultado.add(p);
            }
        }

        if (resultado.isEmpty()) {
            System.out.println("Nenhum produto encontrado na categoria \"" + cat + "\".");
            return;
        }
        cabecalho();
        for (Produto p : resultado) {
            System.out.println(p);
        }
        System.out.println("Total encontrado: " + resultado.size());
    }

    // 4 - Ordenar
    private static void ordenar() {
        System.out.println("=== ORDENAR PRODUTOS ===");
        System.out.println("Ordenar por:");
        System.out.println("  1 - Nome");
        System.out.println("  2 - Preço unitário");
        System.out.println("  3 - Quantidade em estoque");
        System.out.println("  4 - Categoria");
        int op = lerInteiro("Opção: ");

        Comparator<Produto> comp = switch (op) {
            case 1 -> Comparator.comparing(p -> p.getNome().toLowerCase());
            case 2 -> Comparator.comparingDouble(Produto::getPrecoUnitario);
            case 3 -> Comparator.comparingInt(Produto::getQtdEstoque);
            case 4 -> Comparator.comparing(p -> p.getCategoria().toLowerCase());
            default -> {
                System.out.println("Opção inválida.");
                yield null;
            }
        };

        if (comp == null) return;
        estoque.sort(comp);
        System.out.println("Produtos ordenados com sucesso!");
        listar();
    }

    // 5 - Remover elemento
    private static void removerElemento() {
        System.out.println("=== REMOVER PRODUTO ===");
        System.out.print("Informe o nome do produto a remover: ");
        String nome = scanner.nextLine().trim();

        Produto encontrado = null;
        for (Produto p : estoque) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                encontrado = p;
                break;
            }
        }

        if (encontrado == null) {
            System.out.println("Produto \"" + nome + "\" não encontrado.");
            return;
        }

        estoque.remove(encontrado);
        System.out.println("Produto \"" + nome + "\" removido com sucesso!");
    }

    // 6 - Atualizar preço
    private static void atualizarPreco() {
        System.out.println("=== ATUALIZAR PREÇO ===");
        System.out.print("Informe o nome do produto: ");
        String nome = scanner.nextLine().trim();

        Produto encontrado = null;
        for (Produto p : estoque) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                encontrado = p;
                break;
            }
        }

        if (encontrado == null) {
            System.out.println("Produto \"" + nome + "\" não encontrado.");
            return;
        }

        System.out.printf("Preço atual: R$ %.2f%n", encontrado.getPrecoUnitario());
        double novoPreco = lerDouble("Novo preço (R$): ");
        encontrado.setPrecoUnitario(novoPreco);
        System.out.printf("Preço atualizado para R$ %.2f com sucesso!%n", novoPreco);
    }

    // 7 - Listagem com subtotal por categoria (ordenado por categoria)
    private static void listagemComSubtotal() {
        System.out.println("=== LISTAGEM COM SUBTOTAL POR CATEGORIA ===");
        if (estoque.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }

        // Agrupa por categoria em ordem alfabética
        Map<String, List<Produto>> porCategoria = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        for (Produto p : estoque) {
            porCategoria.computeIfAbsent(p.getCategoria(), k -> new ArrayList<>()).add(p);
        }

        double totalGeral = 0;

        for (Map.Entry<String, List<Produto>> entry : porCategoria.entrySet()) {
            System.out.println("\n┌─────────────────────────────────────────────");
            System.out.println("│ Categoria: " + entry.getKey());
            System.out.println("├─────────────────────────────────────────────");

            double subtotal = 0;
            for (Produto p : entry.getValue()) {
                System.out.printf("│  %-20s | Qtd: %4d | Preço: R$ %8.2f | Subtotal: R$ %10.2f%n",
                        p.getNome(), p.getQtdEstoque(), p.getPrecoUnitario(), p.getSubtotal());
                subtotal += p.getSubtotal();
            }

            System.out.println("├─────────────────────────────────────────────");
            System.out.printf("│  SUBTOTAL: R$ %.2f%n", subtotal);
            System.out.println("└─────────────────────────────────────────────");
            totalGeral += subtotal;
        }

        System.out.printf("%n══════════════════════════════════════════════%n");
        System.out.printf("  TOTAL GERAL: R$ %.2f%n", totalGeral);
        System.out.printf("══════════════════════════════════════════════%n");
    }

    // Helpers
    private static void cabecalho() {
        System.out.println("─".repeat(100));
        System.out.printf("%-20s | %-20s | %-8s | %-14s | %-15s | %s%n",
                "Nome", "Descrição", "Qtd", "Preço Unit.", "Categoria", "Qtd Min");
        System.out.println("─".repeat(100));
    }

    private static int lerInteiro(String msg) {
        while (true) {
            System.out.print(msg);
            String linha = scanner.nextLine().trim();
            try {
                return Integer.parseInt(linha);
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Informe um número inteiro.");
            }
        }
    }

    private static double lerDouble(String msg) {
        while (true) {
            System.out.print(msg);
            String linha = scanner.nextLine().trim().replace(",", ".");
            try {
                return Double.parseDouble(linha);
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Informe um número decimal.");
            }
        }
    }
}
