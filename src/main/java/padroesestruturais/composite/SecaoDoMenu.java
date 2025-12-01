package padroesestruturais.composite;

import java.util.ArrayList;
import java.util.List;

public class SecaoDoMenu extends ConteudoMenu {

    private List<ConteudoMenu> itens;

    public SecaoDoMenu(String descricao) {
        super(descricao);
        this.itens = new ArrayList<ConteudoMenu>();
    }

    public void addConteudo(ConteudoMenu conteudo) {
        this.itens.add(conteudo);
    }

    @Override
    public String getConteudo() {
        String saida = "Seção: " + this.getDescricao() + "\n";
        for (ConteudoMenu conteudo : itens) {
            saida += conteudo.getConteudo();
        }
        return saida;
    }
}
