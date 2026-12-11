package com.example.oficinaimpossivel;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.oficinaimpossivel.databinding.ItemInvencaoGradeBinding;
import com.example.oficinaimpossivel.databinding.ItemInvencaoListaBinding;

/** Guarda as views de um cartão, seja do layout de lista ou do de grade. */
public class InvencaoViewHolder extends RecyclerView.ViewHolder {

    private final View cartao;
    private final ImageView imagem;
    private final TextView nome;
    private final TextView categoria;

    private InvencaoViewHolder(View raiz, View cartao, ImageView imagem, TextView nome, TextView categoria) {
        super(raiz);
        this.cartao = cartao;
        this.imagem = imagem;
        this.nome = nome;
        this.categoria = categoria;
    }

    public static InvencaoViewHolder deLista(@NonNull ItemInvencaoListaBinding b) {
        return new InvencaoViewHolder(b.getRoot(), b.cardInvencao, b.imgInvencao, b.txtNomeInvencao, b.txtCategoriaInvencao);
    }

    public static InvencaoViewHolder deGrade(@NonNull ItemInvencaoGradeBinding b) {
        return new InvencaoViewHolder(b.getRoot(), b.cardInvencao, b.imgInvencao, b.txtNomeInvencao, b.txtCategoriaInvencao);
    }

    public void bind(Invencao invencao,
                     InvencaoAdapter.OnInvencaoClickListener cliqueListener,
                     InvencaoAdapter.OnInvencaoLongClickListener cliqueLongoListener) {
        imagem.setImageResource(invencao.getImagemResId());
        imagem.setContentDescription(itemView.getContext()
                .getString(R.string.cd_invencao, invencao.getNome()));
        nome.setText(invencao.getNome());
        categoria.setText(invencao.getCategoria());

        cartao.setOnClickListener(v -> cliqueListener.onInvencaoClick(invencao));
        cartao.setOnLongClickListener(v -> {
            cliqueLongoListener.onInvencaoLongClick(invencao);
            return true;
        });
    }
}
