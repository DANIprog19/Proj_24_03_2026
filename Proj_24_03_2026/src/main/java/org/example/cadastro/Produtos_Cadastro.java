package org.example.cadastro;

import java.util.ArrayList;
import java.util.List;

@Cadastro
public class Produtos_Cadastro {
    private final List<Produto> produto = new ArrayList<>();

    public Produtos_Cadastro(){
        produto.add(new Produto(1,"Celular", "Aparelho-telefone", 1418.90, 10));
    }

    public List <Produtos> listarTodos(){return produto;}

    public Produtos adicionar(Produtos produto){
        Long novoId = (long) (produto.size() + 1);
        produto.setId(novoId);
        produto.add(produto);
        return produto;
    }

}
