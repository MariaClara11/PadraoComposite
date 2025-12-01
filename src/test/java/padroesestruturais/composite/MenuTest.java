package padroesestruturais.composite;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MenuTest {

    @Test
    void deveRetornarMenuCompleto() {
        SecaoDoMenu entradas = new SecaoDoMenu("Entradas");
        entradas.addConteudo(new ItemDoMenu("Bruschetta", 18.90));
        entradas.addConteudo(new ItemDoMenu("Salada Verde", 12.50));

        SecaoDoMenu principais = new SecaoDoMenu("Pratos Principais");
        principais.addConteudo(new ItemDoMenu("Filé à Parmegiana", 42.00));
        principais.addConteudo(new ItemDoMenu("Risoto de Cogumelos", 38.00));

        SecaoDoMenu sobremesas = new SecaoDoMenu("Sobremesas");
        sobremesas.addConteudo(new ItemDoMenu("Pudim", 14.00));
        sobremesas.addConteudo(new ItemDoMenu("Torta de Limão", 16.00));

        SecaoDoMenu menuCompleto = new SecaoDoMenu("Menu Completo");
        menuCompleto.addConteudo(entradas);
        menuCompleto.addConteudo(principais);
        menuCompleto.addConteudo(sobremesas);

        Menu menu = new Menu();
        menu.setSecaoPrincipal(menuCompleto);

        assertEquals(
                "Seção: Menu Completo\n" +
                        "Seção: Entradas\n" +
                        "Item: Bruschetta - preço: R$ 18,90\n" +
                        "Item: Salada Verde - preço: R$ 12,50\n" +
                        "Seção: Pratos Principais\n" +
                        "Item: Filé à Parmegiana - preço: R$ 42,00\n" +
                        "Item: Risoto de Cogumelos - preço: R$ 38,00\n" +
                        "Seção: Sobremesas\n" +
                        "Item: Pudim - preço: R$ 14,00\n" +
                        "Item: Torta de Limão - preço: R$ 16,00\n",
                menu.getMenuCompleto()
        );
    }

    @Test
    void deveRetornarExcecaoMenuSemSecaoPrincipal() {
        try {
            Menu menu = new Menu();
            menu.getMenuCompleto();
            fail();
        } catch (NullPointerException e) {
            assertEquals("Menu sem seção principal definida", e.getMessage());
        }
    }
}
