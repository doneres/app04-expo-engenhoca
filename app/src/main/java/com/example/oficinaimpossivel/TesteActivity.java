package com.example.oficinaimpossivel;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;

import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.example.oficinaimpossivel.databinding.ActivityTesteBinding;

/** Tela 3 — Câmara de Testes. */
public class TesteActivity extends AppCompatActivity {

    private static final String TAG = "CicloVida";
    private static final int TAMANHO_MINIMO_OBSERVACAO = 10;
    private static final long DURACAO_SELO = 600;
    private static final float ESCALA_INICIAL_SELO = 0.3f;

    private ActivityTesteBinding binding;
    private String nome;
    /** Resultado confirmado; null enquanto o teste não for confirmado. */
    private String resultadoConfirmado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "TesteActivity.onCreate");
        binding = ActivityTesteBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        Janela.aplicarMargens(binding.getRoot());

        Intent intent = getIntent();
        nome = intent.getStringExtra(Extras.NOME);
        String categoria = intent.getStringExtra(Extras.CATEGORIA);
        int imagemResId = intent.getIntExtra(Extras.IMAGEM, 0);

        if (!Extras.textoValido(nome) || !Extras.textoValido(categoria)
                || !Extras.imagemValida(this, imagemResId)) {
            Toast.makeText(this, R.string.erro_dados_invalidos, Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        binding.imgInvencaoTeste.setImageResource(imagemResId);
        binding.imgInvencaoTeste.setContentDescription(getString(R.string.cd_invencao, nome));
        binding.txtNomeTeste.setText(nome);
        binding.txtCategoriaTeste.setText(categoria);

        binding.btnConfirmarTeste.setOnClickListener(v -> confirmarTeste());
        binding.btnReverFicha.setOnClickListener(v -> finish());
        binding.btnEncerrar.setOnClickListener(v -> encerrarAvaliacao());
    }

    private void confirmarTeste() {
        binding.txtErroResultado.setVisibility(View.GONE);
        binding.tilObservacao.setError(null);
        binding.tilObservacao.setErrorEnabled(false);

        int selecionado = binding.radioResultado.getCheckedRadioButtonId();
        if (selecionado == View.NO_ID) {
            binding.txtErroResultado.setVisibility(View.VISIBLE);
            return;
        }
        Editable obs = binding.edtObservacao.getText();
        if (obs == null || obs.toString().trim().length() < TAMANHO_MINIMO_OBSERVACAO) {
            binding.tilObservacao.setError(getString(R.string.erro_observacao, TAMANHO_MINIMO_OBSERVACAO));
            binding.edtObservacao.requestFocus();
            return;
        }

        if (selecionado == binding.rbAprovada.getId()) {
            mostrarSelo(R.string.resultado_aprovada, R.drawable.ic_selo_aprovada,
                    R.string.cd_selo_aprovada, R.color.resultado_aprovada);
        } else if (selecionado == binding.rbAjustes.getId()) {
            mostrarSelo(R.string.resultado_ajustes, R.drawable.ic_selo_ajustes,
                    R.string.cd_selo_ajustes, R.color.resultado_ajustes);
        } else {
            mostrarSelo(R.string.resultado_reprovada, R.drawable.ic_selo_reprovada,
                    R.string.cd_selo_reprovada, R.color.resultado_reprovada);
        }
        esconderTeclado();
    }

    /** Selo com ViewPropertyAnimator: cresce (escala) e aparece (transparência). */
    private void mostrarSelo(@StringRes int resultado, @DrawableRes int icone,
                             @StringRes int descricaoIcone, @ColorRes int cor) {
        resultadoConfirmado = getString(resultado);

        binding.imgSelo.setImageResource(icone);
        binding.imgSelo.setContentDescription(getString(descricaoIcone));
        binding.txtSelo.setText(resultadoConfirmado);
        binding.txtSelo.setTextColor(ContextCompat.getColor(this, cor));

        View selo = binding.layoutSelo;
        selo.animate().cancel();
        selo.setVisibility(View.VISIBLE);
        selo.setAlpha(0f);
        selo.setScaleX(ESCALA_INICIAL_SELO);
        selo.setScaleY(ESCALA_INICIAL_SELO);
        selo.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(DURACAO_SELO)
                .setInterpolator(new OvershootInterpolator())
                .start();
    }

    /** Volta à tela inicial removendo Ficha e Testes da pilha, sem criar outra MainActivity. */
    private void encerrarAvaliacao() {
        if (resultadoConfirmado == null) {
            Toast.makeText(this, R.string.erro_encerrar_sem_teste, Toast.LENGTH_SHORT).show();
            return;
        }
        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        intent.putExtra(Extras.NOME, nome);
        intent.putExtra(Extras.RESULTADO, resultadoConfirmado);
        startActivity(intent);
    }

    private void esconderTeclado() {
        InputMethodManager imm = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
        if (imm != null) {
            imm.hideSoftInputFromWindow(binding.getRoot().getWindowToken(), 0);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "TesteActivity.onResume");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "TesteActivity.onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "TesteActivity.onDestroy");
    }
}
