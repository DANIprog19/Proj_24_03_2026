package org.example.models;

public class Produtos {
    private Long id;
    private int codigo;
    private String nome;
    private String descricao;
    private float preco;
    private int qtd_estoque;

    public Produtos(){

    }
    public Produtos(Long id, int codigo,String nome,String descricao,Float preco,int  qtd_estoque){
        this.id = id;
        this.codigo = codigo;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.qtd_estoque = qtd_estoque;

    }

    public Long getId(){return id;}
    public void setId(Long id){this.id = id;}

    public int getCodigo(){return codigo;}
    public void setCodigo(int codigo){this.codigo = codigo;}

    public String getNome(){return nome;}
    public void setNome(String nome){this.nome = nome;}

    public String getDescricao(){return descricao;}
    public void setDescricao(String descricao){this.descricao = descricao;}

    public float getPreco(){return preco;}
    public void setPreco(float preco){this.preco = preco;}

    public int getQtd_estoque(){return qtd_estoque;}
    public void setQtd_estoque(int qtd_estoque){this.qtd_estoque = qtd_estoque;}



}
