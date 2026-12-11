package com.example.oficinaimpossivel;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ArrayAdapter;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.oficinaimpossivel.databinding.ActivityMainBinding;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;

/** Tela 1 — Feira de Invenções: cadastro e lista/grade de protótipos. */
public class MainActivity extends AppCompatActivity
        implements InvencaoAdapter.OnInvencaoClickListener, InvencaoAdapter.OnInvencaoLongClickListener {

    private static final String TAG = "CicloVida";
    private static final int TAMANHO_MINIMO = 3;
    private static final int COLUNAS_GRADE = 2;
    private static final long DURACAO_ANIMACAO = 400;

    private static final String ESTADO_INVENCOES = "estado_invencoes";
    private static final String ESTADO_MODO_GRADE = "estado_modo_grade";
    private static final String ESTADO_ULTIMO_TESTE = "estado_ultimo_teste";

    private ActivityMainBinding binding;
    private ArrayList<Invencao> invencoes;
    private InvencaoAdapter adapter;
    private boolean modoGrade = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "MainActivity.onCreate");
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        Janela.aplicarMargens(binding.getRoot());

        restaurarEstado(savedInstanceState);
        configurarSpinner();
        configurarLista();

        binding.btnCadastrar.setOnClickListener(v -> cadastrarInvencao());
        binding.btnAlternarLayout.setOnClickListener(v -> alternarLayout());
    }

    // ===================== Ciclo de vida =====================

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "MainActivity.onResume");
        atualizarContador();
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "MainActivity.onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "MainActivity.onDestroy");
    }

    /** Chamado quando a Câmara de Testes volta com CLEAR_TOP | SINGLE_TOP. */
    @Override
    protected void onNewIntent(@NonNull Intent intent) {
        super.onNewIntent(intent);
        Log.d(TAG, "MainActivity.onNewIntent");
        setIntent(intent);
        mostrarUltimoTeste(intent);
    }

    private void mostrarUltimoTeste(Intent intent) {
        String nome = intent.getStringExtra(Extras.NOME);
        String resultado = intent.getStringExtra(Extras.RESULTADO);
        if (!Extras.textoValido(nome) || !Extras.textoValido(resultado)) {
            return;
        }
        binding.txtUltimoTeste.setText(getString(R.string.ultimo_teste, nome, resultado));
        binding.txtUltimoTeste.setVisibility(View.VISIBLE);
        binding.txtUltimoTeste.setAlpha(0f);
        binding.txtUltimoTeste.setTranslationY(-24f);
        binding.txtUltimoTeste.animate().alpha(1f).translationY(0f).setDuration(DURACAO_ANIMACAO).start();
    }

    // ===================== Estado (rotação da tela) =====================

    @SuppressWarnings({"unchecked", "deprecation"})
    private void restaurarEstado(Bundle estado) {
        if (estado != null && estado.getSerializable(ESTADO_INVENCOES) != null) {
            invencoes = (ArrayList<Invencao>) estado.getSerializable(ESTADO_INVENCOES);
            modoGrade = estado.getBoolean(ESTADO_MODO_GRADE);
            CharSequence ultimo = estado.getCharSequence(ESTADO_ULTIMO_TESTE);
            if (ultimo != null) {
                binding.txtUltimoTeste.setText(ultimo);
                binding.txtUltimoTeste.setVisibility(View.VISIBLE);
            }
        } else {
            invencoes = criarInvencoesIniciais();
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putSerializable(ESTADO_INVENCOES, invencoes);
        outState.putBoolean(ESTADO_MODO_GRADE, modoGrade);
        if (binding.txtUltimoTeste.getVisibility() == View.VISIBLE) {
            outState.putCharSequence(ESTADO_ULTIMO_TESTE, binding.txtUltimoTeste.getText());
        }
    }

    private ArrayList<Invencao> criarInvencoesIniciais() {
        String[] categorias = getResources().getStringArray(R.array.categorias);
        ArrayList<Invencao> lista = new ArrayList<>();
        lista.add(new Invencao(getString(R.string.inv1_nome), getString(R.string.inv1_inventor),
                categorias[2], getString(R.string.inv1_descricao), R.drawable.img_guarda_chuva));
        lista.add(new Invencao(getString(R.string.inv2_nome), getString(R.string.inv2_inventor),
                categorias[4], getString(R.string.inv2_descricao), R.drawable.img_torradeira));
        lista.add(new Invencao(getString(R.string.inv3_nome), getString(R.string.inv3_inventor),
                categorias[1], getString(R.string.inv3_descricao), R.drawable.img_meia));
        lista.add(new Invencao(getString(R.string.inv4_nome), getString(R.string.inv4_inventor),
                categorias[3], getString(R.string.inv4_descricao), R.drawable.img_liquidificador));
        lista.add(new Invencao(getString(R.string.inv5_nome), getString(R.string.inv5_inventor),
                categorias[5], getString(R.string.inv5_descricao), R.drawable.img_patins));
        return lista;
    }

    // ===================== Lista e grade =====================

    private void configurarLista() {
        adapter = new InvencaoAdapter(invencoes, this, this);
        aplicarModoLayout();
    }

    private void alternarLayout() {
        modoGrade = !modoGrade;
        aplicarModoLayout();
        // Microanimação: a lista reaparece suavemente no novo formato
        binding.recyclerInvencoes.setAlpha(0f);
        binding.recyclerInvencoes.animate().alpha(1f).setDuration(DURACAO_ANIMACAO).start();
    }

    private void aplicarModoLayout() {
        if (modoGrade) {
            binding.recyclerInvencoes.setLayoutManager(new GridLayoutManager(this, COLUNAS_GRADE));
            binding.btnAlternarLayout.setText(R.string.btn_ver_lista);
            binding.btnAlternarLayout.setIconResource(android.R.drawable.ic_menu_sort_by_size);
        } else {
            binding.recyclerInvencoes.setLayoutManager(new LinearLayoutManager(this));
            binding.btnAlternarLayout.setText(R.string.btn_ver_grade);
            binding.btnAlternarLayout.setIconResource(android.R.drawable.ic_dialog_dialer);
        }
        adapter.setModoGrade(modoGrade);
        // Reconectar o adapter recria os cartões com o layout do novo modo
        binding.recyclerInvencoes.setAdapter(adapter);
    }

    /** Clique simples: abre a ficha com uma Intent explícita. */
    @Override
    public void onInvencaoClick(Invencao invencao) {
        Intent intent = new Intent(this, FichaActivity.class);
        intent.putExtra(Extras.NOME, invencao.getNome());
        intent.putExtra(Extras.INVENTOR, invencao.getInventor());
        intent.putExtra(Extras.CATEGORIA, invencao.getCategoria());
        intent.putExtra(Extras.DESCRICAO, invencao.getDescricao());
        intent.putExtra(Extras.IMAGEM, invencao.getImagemResId());
        startActivity(intent);
    }

    /** Clique longo: confirma e remove. */
    @Override
    public void onInvencaoLongClick(Invencao invencao) {
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.dialogo_remover_titulo)
                .setMessage(getString(R.string.dialogo_remover_msg, invencao.getNome()))
                .setNegativeButton(R.string.dialogo_remover_nao, null)
                .setPositiveButton(R.string.dialogo_remover_sim, (dialogo, botao) -> removerInvencao(invencao))
                .show();
    }

    private void removerInvencao(Invencao invencao) {
        int posicao = invencoes.indexOf(invencao);
        if (posicao == -1) {
            return;
        }
        invencoes.remove(posicao);
        adapter.notifyItemRemoved(posicao);
        atualizarContador();
        mostrarMensagem(getString(R.string.msg_removida, invencao.getNome()));
    }

    // ===================== Cadastro =====================

    private void configurarSpinner() {
        ArrayAdapter<CharSequence> categorias = ArrayAdapter.createFromResource(
                this, R.array.categorias, R.layout.item_spinner_categoria);
        categorias.setDropDownViewResource(R.layout.item_spinner_categoria);
        binding.spinnerCategoria.setAdapter(categorias);
    }

    private void cadastrarInvencao() {
        if (!formularioValido()) {
            return;
        }
        String inventor = textoDe(binding.edtInventor);
        Invencao nova = new Invencao(
                textoDe(binding.edtNomeInvencao),
                inventor,
                binding.spinnerCategoria.getSelectedItem().toString(),
                getString(R.string.descricao_padrao, inventor),
                R.drawable.img_prototipo); // imagem padrão para cadastros do usuário

        invencoes.add(nova);
        int posicao = invencoes.size() - 1;
        adapter.notifyItemInserted(posicao);
        binding.recyclerInvencoes.smoothScrollToPosition(posicao);

        limparFormulario();
        atualizarContador();
        mostrarMensagem(getString(R.string.msg_cadastrada, nova.getNome()));
    }

    private boolean formularioValido() {
        limparErro(binding.tilNomeInvencao);
        limparErro(binding.tilInventor);
        binding.txtErroCategoria.setVisibility(View.GONE);

        if (textoDe(binding.edtNomeInvencao).length() < TAMANHO_MINIMO) {
            binding.tilNomeInvencao.setError(getString(R.string.erro_nome_curto));
            binding.edtNomeInvencao.requestFocus();
            return false;
        }
        if (textoDe(binding.edtInventor).length() < TAMANHO_MINIMO) {
            binding.tilInventor.setError(getString(R.string.erro_inventor_curto));
            binding.edtInventor.requestFocus();
            return false;
        }
        if (binding.spinnerCategoria.getSelectedItemPosition() == 0) { // posição 0 = "Selecione…"
            binding.txtErroCategoria.setVisibility(View.VISIBLE);
            return false;
        }
        return true;
    }

    private void limparFormulario() {
        binding.edtNomeInvencao.setText("");
        binding.edtInventor.setText("");
        binding.spinnerCategoria.setSelection(0);
        binding.edtNomeInvencao.clearFocus();
        binding.edtInventor.clearFocus();
        InputMethodManager imm = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
        if (imm != null) {
            imm.hideSoftInputFromWindow(binding.getRoot().getWindowToken(), 0);
        }
    }

    // ===================== Utilitários =====================

    /** No onResume e após cada mudança, mostra quantos protótipos existem. */
    private void atualizarContador() {
        int total = invencoes.size();
        binding.txtContador.setText(getResources().getQuantityString(R.plurals.contador_prototipos, total, total));
    }

    private void limparErro(TextInputLayout campo) {
        campo.setError(null);
        campo.setErrorEnabled(false);
    }

    private void mostrarMensagem(String mensagem) {
        Snackbar.make(binding.getRoot(), mensagem, Snackbar.LENGTH_SHORT).show();
    }

    private String textoDe(EditText campo) {
        Editable texto = campo.getText();
        return texto == null ? "" : texto.toString().trim();
    }
}
