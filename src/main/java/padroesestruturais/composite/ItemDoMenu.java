package padroesestruturais.composite;

public class ItemDoMenu extends ConteudoMenu {

    private double preco;

    public ItemDoMenu(String descricao, double preco) {
        super(descricao);
        this.preco = preco;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    @Override
    public String getConteudo() {
        return "Item: " + this.getDescricao() + " - preço: R$ " + String.format("%.2f", this.preco) + "\n";
    }
}
