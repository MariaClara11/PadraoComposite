package padroesestruturais.composite;

public class Menu {

    private ConteudoMenu secaoPrincipal;

    public void setSecaoPrincipal(ConteudoMenu secaoPrincipal) {
        this.secaoPrincipal = secaoPrincipal;
    }

    public String getMenuCompleto() {
        if (this.secaoPrincipal == null) {
            throw new NullPointerException("Menu sem seção principal definida");
        }
        return this.secaoPrincipal.getConteudo();
    }
}
