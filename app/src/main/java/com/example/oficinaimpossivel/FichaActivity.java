package com.example.oficinaimpossivel;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.animation.AnimationUtils;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.oficinaimpossivel.databinding.ActivityFichaBinding;

/** Tela 2 — Ficha da Invenção. */
public class FichaActivity extends AppCompatActivity {

    private static final String TAG = "CicloVida";

    private ActivityFichaBinding binding;

    private String nome;
    private String inventor;
    private String categoria;
    private String descricao;
    private int imagemResId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "FichaActivity.onCreate");
        binding = ActivityFichaBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        Janela.aplicarMargens(binding.getRoot());

        if (!lerExtras()) {
            Toast.makeText(this, R.string.erro_dados_invalidos, Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        exibirFicha();
        // Animação de entrada definida em res/anim/entrada_ficha.xml
        binding.conteudoFicha.startAnimation(AnimationUtils.loadAnimation(this, R.anim.entrada_ficha));

        binding.btnVoltarFeira.setOnClickListener(v -> finish());
        binding.btnTestar.setOnClickListener(v -> abrirCamaraDeTestes());
    }

    /** Lê e valida os extras. Retorna false se algum dado obrigatório for inválido. */
    private boolean lerExtras() {
        Intent intent = getIntent();
        nome = intent.getStringExtra(Extras.NOME);
        inventor = intent.getStringExtra(Extras.INVENTOR);
        categoria = intent.getStringExtra(Extras.CATEGORIA);
        descricao = intent.getStringExtra(Extras.DESCRICAO);
        imagemResId = intent.getIntExtra(Extras.IMAGEM, 0);

        return Extras.textoValido(nome)
                && Extras.textoValido(inventor)
                && Extras.textoValido(categoria)
                && Extras.textoValido(descricao)
                && Extras.imagemValida(this, imagemResId);
    }

    private void exibirFicha() {
        binding.imgInvencaoFicha.setImageResource(imagemResId);
        binding.imgInvencaoFicha.setContentDescription(getString(R.string.cd_invencao, nome));
        binding.txtNomeFicha.setText(nome);
        binding.txtCategoriaFicha.setText(categoria);
        binding.txtInventorFicha.setText(getString(R.string.inventor_ficha, inventor));
        binding.txtDescricaoFicha.setText(descricao);
    }

    private void abrirCamaraDeTestes() {
        Intent intent = new Intent(this, TesteActivity.class);
        intent.putExtra(Extras.NOME, nome);
        intent.putExtra(Extras.CATEGORIA, categoria);
        intent.putExtra(Extras.IMAGEM, imagemResId);
        startActivity(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "FichaActivity.onResume");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "FichaActivity.onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "FichaActivity.onDestroy");
    }
}
