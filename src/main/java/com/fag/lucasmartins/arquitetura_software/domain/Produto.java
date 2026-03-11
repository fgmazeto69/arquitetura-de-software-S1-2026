package com.fag.lucasmartins.arquitetura_software.domain;

public class Produto {

    private String nome;
    private Integer estoque;
    private double preco;
    private double precoFinal;

    public Produto(String nome, Integer estoque, double preco) {
        this.nome = nome;
        this.estoque = estoque;
        this.preco = preco;
        calcularPrecoFinal();
    }

    private void calcularPrecoFinal() {

        if (nome != null && nome.toLowerCase().contains("premium") && preco < 100) {
            throw new RuntimeException("Produto premium não pode custar menos de 100");
        }

        if (estoque != null && estoque >= 50) {
            precoFinal = preco - (preco * 0.10);
        } else {
            precoFinal = preco;
        }
    }

    public String getNome() {
        return nome;
    }

    public Integer getEstoque() {
        return estoque;
    }

    public double getPreco() {
        return preco;
    }

    public double getPrecoFinal() {
        return precoFinal;
    }
}