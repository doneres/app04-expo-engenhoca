package com.example.oficinaimpossivel;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.oficinaimpossivel.databinding.ItemInvencaoGradeBinding;
import com.example.oficinaimpossivel.databinding.ItemInvencaoListaBinding;

import java.util.List;

/** Adapter das invenções: usa um layout de cartão para lista e outro para grade. */
public class InvencaoAdapter extends RecyclerView.Adapter<InvencaoViewHolder> {

    public interface OnInvencaoClickListener {
        void onInvencaoClick(Invencao invencao);
    }

    public interface OnInvencaoLongClickListener {
        void onInvencaoLongClick(Invencao invencao);
    }

    private static final int TIPO_LISTA = 0;
    private static final int TIPO_GRADE = 1;

    private final List<Invencao> invencoes;
    private final OnInvencaoClickListener cliqueListener;
    private final OnInvencaoLongClickListener cliqueLongoListener;
    private boolean modoGrade = false;

    public InvencaoAdapter(List<Invencao> invencoes,
                           OnInvencaoClickListener cliqueListener,
                           OnInvencaoLongClickListener cliqueLongoListener) {
        this.invencoes = invencoes;
        this.cliqueListener = cliqueListener;
        this.cliqueLongoListener = cliqueLongoListener;
    }

    /** Define qual cartão será usado. A Activity reconecta o adapter para recriar os cartões. */
    public void setModoGrade(boolean modoGrade) {
        this.modoGrade = modoGrade;
    }

    @Override
    public int getItemViewType(int position) {
        return modoGrade ? TIPO_GRADE : TIPO_LISTA;
    }

    @NonNull
    @Override
    public InvencaoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        if (viewType == TIPO_GRADE) {
            return InvencaoViewHolder.deGrade(ItemInvencaoGradeBinding.inflate(inflater, parent, false));
        }
        return InvencaoViewHolder.deLista(ItemInvencaoListaBinding.inflate(inflater, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull InvencaoViewHolder holder, int position) {
        holder.bind(invencoes.get(position), cliqueListener, cliqueLongoListener);
    }

    @Override
    public int getItemCount() {
        return invencoes.size();
    }
}
