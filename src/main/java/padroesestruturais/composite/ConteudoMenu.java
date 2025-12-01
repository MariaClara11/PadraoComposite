package padroesestruturais.composite;

public abstract class ConteudoMenu {

    private String descricao;

    public ConteudoMenu(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public abstract String getConteudo();
}
