public class Produto {
    private String nome;
    private String descricao;
    private int qtdEstoque;
    private double precoUnitario;
    private String categoria;
    private int qtdMinima;

    public Produto(String nome, String descricao, int qtdEstoque, double precoUnitario, String categoria, int qtdMinima) {
        this.nome = nome;
        this.descricao = descricao;
        this.qtdEstoque = qtdEstoque;
        this.precoUnitario = precoUnitario;
        this.categoria = categoria;
        this.qtdMinima = qtdMinima;
    }

    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public int getQtdEstoque() { return qtdEstoque; }
    public double getPrecoUnitario() { return precoUnitario; }
    public String getCategoria() { return categoria; }
    public int getQtdMinima() { return qtdMinima; }

    public void setPrecoUnitario(double preco) { this.precoUnitario = preco; }
    public void setQtdEstoque(int qtd) { this.qtdEstoque = qtd; }

    public double getSubtotal() {
        return qtdEstoque * precoUnitario;
    }

    @Override
    public String toString() {
        return String.format("%-20s | %-20s | Qtd: %4d | Preço: R$ %8.2f | Categoria: %-15s | Qtd Min: %d",
                nome, descricao, qtdEstoque, precoUnitario, categoria, qtdMinima);
    }
}
