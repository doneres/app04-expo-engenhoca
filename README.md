# Expo Engenhoca: Oficina Impossível

App Android em Java para a atividade **APP 04 – Oficina Impossível**.

Uma feira de invenções malucas: cadastre protótipos, veja a ficha de cada um e teste-os na Câmara de Testes.

📦 **APK:** [`apk/ExpoEngenhoca.apk`](apk/ExpoEngenhoca.apk)

## Autoria

| | |
|---|---|
| **Aluno** | Douglas Neres Cavalcanti |
| **Matrícula** | 20242012000180 |
| **Disciplina** | DESENVOLVIMENTO DE APLICATIVOS P DISPOSITIVOS MOVÉIS - 2026/2 C01 |
| **Professor** | [Fernando Gonçalves Abadia](https://github.com/ferdinandiz) |
| **Entrega** | 11 de Dezembro de 2026 |

## As 3 telas

| Tela | O que faz |
|---|---|
| **1. Feira** (`MainActivity`) | Cadastro, lista ou grade, remoção com confirmação |
| **2. Ficha** (`FichaActivity`) | Detalhes da invenção, com animação de entrada |
| **3. Câmara de Testes** (`TesteActivity`) | Resultado do teste com selo animado |

**Fluxo:** Feira → Ficha → Câmara de Testes → *Encerrar avaliação* volta à Feira.

## Como usar

1. **Cadastrar:** nome e inventor (mínimo de 3 letras) e uma categoria.
2. **Tocar** num cartão abre a ficha. **Segurar** remove o cartão, depois de confirmar.
3. O botão **Grade/Lista** troca a visualização.
4. Na ficha, toque em **Testar protótipo**, escolha o resultado, escreva a observação e confirme.
5. **Encerrar avaliação** volta à feira e mostra *"Último teste: invenção – resultado"*.

## Invenções iniciais

Guarda-chuva Antigravidade · Torradeira Temporal · Meia Localizadora de Pares · Liquidificador de Ideias · Patins de Escada

As invenções cadastradas pelo usuário recebem uma imagem padrão (uma engrenagem com "?").

## O que foi usado

- RecyclerView com `LinearLayoutManager` e `GridLayoutManager`
- Adapter, ViewHolder, modelo `Invencao` e View Binding
- Intents explícitas com chaves constantes (`Extras.java`), validadas na chegada
- `finish()`, `FLAG_ACTIVITY_CLEAR_TOP | FLAG_ACTIVITY_SINGLE_TOP` e `onNewIntent()`
- Animação XML (`res/anim/entrada_ficha.xml`) e `.animate()` no selo (escala e transparência)
- `Log.d()` com a tag **`CicloVida`** em `onCreate`, `onResume`, `onStop` e `onDestroy`

## Ver o ciclo de vida no Logcat

No Android Studio, abra o **Logcat** e filtre por `tag:CicloVida`. Pelo terminal:
```
adb logcat -s CicloVida
```

## Como rodar

Abra a pasta no **Android Studio** e clique em **Run ▶**. Ou pelo terminal:
```
.\gradlew.bat installDebug
```
