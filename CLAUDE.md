# Random Prints 2.0 — app de gestão (Android)

App de celular da **Random Prints Personalizados** (Rio de Janeiro – RJ), empresa de produtos personalizados: camisetas e vestuário (DTF), canecas/copos/garrafas (sublimação e DTF UV), eco bags, peças impressas em 3D (Bambu Lab A1, PLA/PETG/ABS/TPU) e outros. Dono: Lucas. Ele usa o app no celular Android, fala português do Brasil e não é programador: explique em linguagem simples, sem jargão, e entregue sempre um APK novo para instalar.

**Toda a interface, mensagens e textos são em português do Brasil.**

## Estado atual

- **Branch:** este trabalho fica na branch **`versao-2.0`** (com login e sincronização). A `main` é a versão estável 1.x, sem contas de usuário — não misture as duas; mudanças do 2.0 vão só nesta branch.

- Versão **2.0**, app separado da linha 1.x: `appId` **`br.com.randomprints.gestao2`**, nome "Random Prints 2.0" (`capacitor.config.json`). Não volte para `br.com.randomprints.gestao` (é o app antigo, que continua instalado no celular dele).
- O número da versão fica no arquivo `VERSION` (hoje `2.0`); o `versionCode` é o número do build do GitHub Actions.
- Os dados do app antigo passam para o 2.0 por Ajustes → Exportar/Importar backup (JSON).

## Estrutura do repositório

| Caminho | O que é |
|---|---|
| `www/index.html` | **O app inteiro**: um único HTML (~325 KB) com CSS e JS embutidos. É aqui que quase tudo muda. |
| `www/vendor/` | Gerado no build (`scripts/prepare-www.sh`): html2canvas, jsPDF, Firebase compat (app/auth/firestore), fontes. Não versionado. |
| `native/MainActivity.java`, `native/RPNativePlugin.java` | Plugin nativo `RPNative` (pacote `br.com.randomprints.gestao2`): `saveFile` (salva em Downloads/Random Prints via MediaStore), `shareFile`, `shareWhatsApp` (com `jid` e app `com.whatsapp`/`com.whatsapp.w4b`), `listWhatsApp`, `exitApp`. MainActivity registra o plugin e manda o botão Voltar como evento JS `rpback`. |
| `native/file_paths.xml`, `native/res/drawable-*/ic_stat_rp.png` | FileProvider e ícone das notificações. |
| `scripts/prepare-www.sh` | Copia bibliotecas e fontes de `node_modules` para `www/vendor`. |
| `scripts/patch-android.sh` | Ajusta o projeto Android gerado: copia os .java, permissões (WRITE_EXTERNAL_STORAGE maxSdk 28, POST_NOTIFICATIONS), `<queries>` do WhatsApp, cores, versionCode/versionName, keystore de debug fixa (`keystore/debug.keystore`, para atualizar sem perder dados). |
| `assets/` | Ícone e splash (gerados com `@capacitor/assets`, fundo #24433F). |
| `.github/workflows/build-apk.yml` | **Build do APK na nuvem**: npm install → prepare-www → `cap add android` → assets → patch → `cap sync` → `gradlew assembleDebug` → release `v<VERSION>.<run>` com `RandomPrints-<VERSION>.apk`. |
| `.github/workflows/build-financas.yml` | Outro app do Lucas (finanças). **Não mexer.** |
| `web/index.html` | Cópia de referência da versão web (página publicada no Claude, salva no banco do Claude). Mesmo JS/CSS do `www/index.html`, muda só o `<head>`. Não é usada no APK. |
| `tests/` | `mockfb.js` (Firebase falso em memória/localStorage) e `sync.test.js` (teste com Playwright de dois "aparelhos"). |

Stack: Capacitor 6.1.2, `@capacitor/local-notifications`, html2canvas 1.4.1, jsPDF 2.5.1, Firebase 10.14.1 (compat), fontes Plus Jakarta Sans, Pixelify Sans, Press Start 2P (@fontsource).

## Como gerar e entregar o APK

O build roda no GitHub Actions a cada push na branch `versao-2.0` (o ambiente local pode não ter Android SDK). Depois do push:
1. Acompanhe o workflow "Gerar APK" até terminar (`gh run watch` ou API).
2. Baixe `RandomPrints-<VERSION>.apk` da release criada e entregue ao Lucas.
3. Atualizações do 2.0 instalam por cima sem perder dados (mesma assinatura e mesmo appId).

## Funcionalidades (todas já existem — preserve)

**Orçamentos → Pedidos**
- Orçamento com número sequencial (sem prefixo "ORC"), datas de emissão, validade e entrega, cliente (nome, telefone/WhatsApp, empresa/evento), vendedor, itens, desconto (% ou R$), frete, sinal, prazo, pagamento (só Pix), observações, mockups (imagens com legenda).
- Status do orçamento: rascunho, enviado, aguardando sinal, aprovado, recusado, vencido. "Em aberto" agrupa rascunho/enviado/aguardando. Ao mudar para **Aprovado** cria automaticamente um **pedido idêntico**. Orçamento vence sozinho (status "vencido") após a validade; aviso 4 dias antes.
- Pedido: status de produção (em produção, pronto p/ entrega, entregue, cancelado) + pagamento separado (sem pagamento, sinal pago, pago). Filtros por produção e pagamento. Aviso 3 dias antes da entrega / atrasado.
- Lista com busca (cliente, número, vendedor, data "25/11"), filtros de status em faixa que desliza, **filtro por data** (emissão ou entrega; hoje, 7 dias, este mês, mês passado, De/Até). Os quadrados de resumo no topo filtram a lista ao tocar.
- Lixeira: excluídos vão para a lixeira; dá para abrir e ver completo antes de restaurar ou apagar de vez.
- Cada item do orçamento tem cor própria (azul, verde, roxo, laranja, petróleo, rosa, ciclando), etiqueta "ITEM N" em destaque.

**Documento do cliente (PDF/PNG)**
- Cabeçalho igual ao papel timbrado da empresa (logo à esquerda; nome, CNPJ, endereço, CEP, cidade, telefone, Instagram e e-mail com ícones à direita). Cores e fontes do documento são fixas (não mudam com o tema do app).
- Página dos mockups. Observações em negrito 14,5px; frase do rodapé ("Produção iniciada após aprovação da arte e pagamento do sinal." / no pedido "Pedido confirmado conforme o orçamento Nº …") no mesmo tamanho e negrito. Vendedor aparece no documento.
- Botões PDF, PNG e **enviar pelo WhatsApp** do cliente (texto + PNG, escolhendo WhatsApp normal ou Business).

**Custos e margem (só o dono vê)**
- Por item: custo da peça lisa + custo da estampa calculado = "custo unit. total".
- **Cálculo da estampa**: área da estampa sobre a folha. DTF comprado **por metro** (folha 57×100 cm, preço por faixas de metragem: acima de 10 m fica mais barato). **DTF UV comprado por folha** (A4 21×29,7 R$ 15; A3 29,7×42 R$ 25), técnica "DTF UV" troca o material sozinha. Vários tamanhos de estampa por item, espaço entre estampas.
- Frete da folha (moto Uber) **proporcional à área da estampa** (padrão R$ 17 no DTF). Em "Outros custos do pedido", custos com nome moto/uber/motoboy vêm marcados "proporcional ao tamanho da estampa" (e então o frete do material não é somado de novo).
- **Impressão 3D**: técnicas/materiais PLA, PETG, ABS, TPU (filamentos editáveis com preço do kg). Calculadora por item: preço do filamento (R$/kg, opcional, senão usa o padrão), gramas, tempo de impressão (h+min), tempo de limpeza (min). Custo = filamento + energia (W × tarifa) + desgaste opcional da impressora + limpeza × valor da hora.
- **Insumos por categoria** (por peça): Camisas personalizadas R$ 3, Canecas personalizadas R$ 3, Impressão 3D R$ 1,50, Outros R$ 3 — editáveis; categoria escolhida pelo nome do produto e ajustável no item.
- Lucro e margem do pedido; resumo de custos detalhado.

**Relatórios**
- Período escolhido, faturamento, por produto, por técnica/material, melhores clientes, **por vendedor**, gráfico. "Balanço do período": faturamento − custos dos pedidos = lucro bruto − **despesas fixas do mês** (Claude, DAS do MEI, Canva… cadastradas em Ajustes, não afetam orçamentos) = lucro líquido. Exporta PDF e planilha CSV.

**Ajustes** (seções que abrem/fecham; o app lembra quais ficaram abertas)
- Sincronizar aparelhos, Vendedores (lista pré-cadastrada, "quem usa este aparelho", cadastrar vendedor direto no orçamento), Clientes (cadastro automático a partir dos orçamentos, edição, exclusão), Sua empresa (dados e logo do documento), Aparência, Produtos e técnicas (produto = nome + descrição + categoria de insumos; produto criado em "+ Outro" vira atalho salvo), Estampa (materiais por metro/folha, faixas, frete), Impressão 3D, Insumos por peça, Despesas fixas do mês, WhatsApp, Notificações, Backup (exportar/importar JSON), Lixeira.

**Clientes no orçamento**: sugestões aparecem como botões pequenos **abaixo** do campo nome, só após 2 letras, no máximo 3, nunca cobrindo a digitação; tocar preenche nome, telefone e empresa. No telefone não abre lista (só completa o nome se o número já for conhecido).

**Notificações push** (local-notifications): orçamento perto de vencer e pedido perto de atrasar.

**Aparência**
- Modo claro/escuro/automático; temas: Random Prints (verde, padrão), Lavanda, Azul marinho, Grafite, Vinho, Preto e laranja, **Pixel art** (muda o app inteiro), **Vidro** (glassmorphism leve: desfoque só nas barras fixas, fundo parado). Tamanho do texto Normal/Grande/Maior (por aparelho).
- Legibilidade é prioridade do Lucas: textos grandes, contraste alto, pouco texto em MAIÚSCULAS, espaço entre blocos, layout calmo. **Botões de excluir/remover/apagar sempre em vermelho.** Nada pode estourar a largura da tela (teste em 360px).
- Cores como tokens CSS em `:root`, com variantes escuras.

## Armazenamento e sincronização

Uma camada `repo` (função `initRepo`) com a mesma interface em todos os modos (`put`, `del`, `putCompany`, `putTrash`, `delTrash` + `onSnapshot` das coleções `quotes`, `orders`, `trash` e do doc `settings/company`):
1. **Página no Claude** (`window.claude.use("db")`): banco do Claude. Só na versão web.
2. **Firebase** (`cloudConnect()`): se houver configuração salva (`localStorage rp_cloud_cfg`) e o usuário entrar com e-mail/senha. Firestore compat com `ignoreUndefinedProperties`, `experimentalAutoDetectLongPolling` e persistência offline. Imagens dos mockups ficam na coleção `assets` como data URL reduzida (< ~850 KB). Coleção `members` (id = e-mail em minúsculas) define quem tem acesso; só o **dono** (e-mail fixado nas regras) libera/remove. A tela "Sincronizar aparelhos" gera as regras com o e-mail do dono, aceita o `firebaseConfig` colado ou um código `RP1:…` (config em base64) que o dono manda ao vendedor, lista a equipe e tem "Enviar dados deste celular para a nuvem" (migra dados locais sem duplicar).
3. **Local** (padrão do APK): `localStorage` (chave `rp_gestao_v1`) + imagens no IndexedDB `rp_assets`.

Regras do Firestore (com o e-mail do dono): leitura/escrita em quotes, orders, trash, assets, settings para dono ou e-mail presente em `members`; `members` só o dono escreve.

**Pendente**: o Lucas ainda vai criar o projeto Firebase real (Authentication e-mail/senha, Firestore em southamerica-east1, modo produção, colar as regras, registrar app Web, colar o firebaseConfig no app). A sincronização foi testada só com o Firebase simulado (`tests/mockfb.js`); quando ele conectar o real, verificar login, regras, envio dos dados antigos e mockups.

## Como trabalhar neste projeto

- Mudanças vão em `www/index.html`. Siga os padrões existentes (funções `render*`, `$()`, `esc()` para todo texto vindo de dados, `brl()` para dinheiro, `num()`, `ls.get/set`, `toast()`, `persist()`); não introduza frameworks nem build de JS.
- Se a mudança também valer para a versão web, aplique o mesmo trecho em `web/index.html` (só o `<head>` difere).
- Teste antes de entregar: abra `www/index.html` no Playwright (Chromium) em 390×844 e 360px, modo claro e escuro, alguns temas (Vidro, Pixel, Preto e laranja), e confira: sem erros no console, nada passando da largura (`document.documentElement.scrollWidth`), fluxo mexido funcionando. Para sincronização use `tests/sync.test.js`.
- Commits pequenos e descritivos em português; push na branch `versao-2.0` gera o APK 2.0 (release `v2.0.<build>`).
- Ao responder ao Lucas: diga o que mudou e como usar, em poucas frases simples, e entregue o APK.
