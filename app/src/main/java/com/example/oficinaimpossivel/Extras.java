package com.example.oficinaimpossivel;

import android.content.Context;
import android.content.res.Resources;

/** Chaves dos extras trocados entre as telas e validação dos valores recebidos. */
public final class Extras {

    public static final String NOME = "com.example.oficinaimpossivel.EXTRA_NOME";
    public static final String INVENTOR = "com.example.oficinaimpossivel.EXTRA_INVENTOR";
    public static final String CATEGORIA = "com.example.oficinaimpossivel.EXTRA_CATEGORIA";
    public static final String DESCRICAO = "com.example.oficinaimpossivel.EXTRA_DESCRICAO";
    public static final String IMAGEM = "com.example.oficinaimpossivel.EXTRA_IMAGEM";
    public static final String RESULTADO = "com.example.oficinaimpossivel.EXTRA_RESULTADO";

    private Extras() {
    }

    /** Texto obrigatório: não pode ser nulo nem vazio. */
    public static boolean textoValido(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }

    /** A imagem precisa ser um drawable que exista no app. */
    public static boolean imagemValida(Context context, int imagemResId) {
        if (imagemResId == 0) {
            return false;
        }
        try {
            return "drawable".equals(context.getResources().getResourceTypeName(imagemResId));
        } catch (Resources.NotFoundException e) {
            return false;
        }
    }
}
