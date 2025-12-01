# 🧩 Padrão de Projeto Composite – Cardápio de Restaurante

## 👩‍💻 Autora

**Maria Clara Ribeiro de Menezes**

---

## 🏗️ Sobre o Projeto

Este projeto implementa o **padrão de projeto estrutural Composite**, cujo objetivo é **organizar objetos em estruturas hierárquicas**, permitindo tratar **objetos individuais** e **grupos de objetos** de maneira uniforme.

No contexto deste exemplo, o projeto simula um **cardápio de restaurante**, composto por:

- **Itens simples**, como pratos, bebidas ou sobremesas.
- **Seções compostas**, como Entradas, Pratos Principais e Sobremesas, que podem conter vários itens ou até outras seções.

O Composite permite montar **árvores de componentes**, onde cada seção pode conter outros elementos (simples ou compostos). Isso permite que todo o cardápio possa ser exibido chamando apenas **um único método**, sem que o cliente precise saber se está lidando com itens ou seções.

---

## 💡 Funcionamento

- **ItemDoMenu** é uma *folha*: possui apenas **descrição** e **preço**, não contém outros elementos.
- **SecaoDoMenu** é o *composite*: pode conter **itens** ou **outras seções**.
- O cliente (**Menu**) pode chamar um único método (`getMenuCompleto`) para obter a saída formatada de toda a estrutura.

--- 

## 📌 Diagrama de Classes

![Diagrama UML](DiagramaDeClasses.png)
