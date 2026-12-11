package com.example.oficinaimpossivel;

import androidx.annotation.DrawableRes;

import java.io.Serializable;

/** Classe de modelo: um protótipo exposto na feira. */
public class Invencao implements Serializable {

    private final String nome;
    private final String inventor;
    private final String categoria;
    private final String descricao;
    @DrawableRes
    private final int imagemResId;

    public Invencao(String nome, String inventor, String categoria, String descricao, @DrawableRes int imagemResId) {
        this.nome = nome;
        this.inventor = inventor;
        this.categoria = categoria;
        this.descricao = descricao;
        this.imagemResId = imagemResId;
    }

    public String getNome() { return nome; }
    public String getInventor() { return inventor; }
    public String getCategoria() { return categoria; }
    public String getDescricao() { return descricao; }
    public int getImagemResId() { return imagemResId; }
}
