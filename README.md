<p align="center">
  <img src="docs/screenshots/banner.jpg" alt="Random Prints Personalizados — app de gestão" width="100%">
</p>

<h1 align="center">Random Prints 2.0 · App de gestão</h1>

<p align="center">
  <b>Orçamentos, pedidos, custos e relatórios de uma empresa de produtos personalizados — no celular, sincronizados entre a equipe.</b><br>
  Feito para a <b>Random Prints Personalizados</b> (Rio de Janeiro – RJ): camisetas em DTF, canecas e copos, DTF UV, eco bags e impressão 3D.
</p>

<p align="center">
  <img alt="Android" src="https://img.shields.io/badge/Android-APK-3DDC84?logo=android&logoColor=white">
  <img alt="Versão 2.0" src="https://img.shields.io/badge/vers%C3%A3o-2.0-24433F">
  <img alt="Sincronização" src="https://img.shields.io/badge/sincroniza-entre%20aparelhos-FFCA28?logo=firebase&logoColor=white">
  <img alt="Capacitor" src="https://img.shields.io/badge/Capacitor-6.1-119EFF?logo=capacitor&logoColor=white">
  <img alt="Idioma" src="https://img.shields.io/badge/idioma-portugu%C3%AAs-7266A4">
  <img alt="Funciona offline" src="https://img.shields.io/badge/funciona-offline-3E6A64">
</p>

---

## Sumário

- [Destaques](#destaques)
- [As telas do app](#as-telas-do-app)
  - [Orçamentos](#1-orçamentos)
  - [Editor de orçamento: status, vendedor e cliente](#2-editor-de-orçamento-status-vendedor-e-cliente)
  - [Itens e cálculo da estampa](#3-itens-e-cálculo-da-estampa)
  - [Impressão 3D](#4-impressão-3d)
  - [Custos e lucro](#5-custos-e-lucro)
  - [Documento para o cliente (PDF, PNG e WhatsApp)](#6-documento-para-o-cliente-pdf-png-e-whatsapp)
  - [Pedidos](#7-pedidos)
  - [Busca e filtro por data](#8-busca-e-filtro-por-data)
  - [Relatórios e balanço do mês](#9-relatórios-e-balanço-do-mês)
  - [Ajustes](#10-ajustes)
  - [Temas e aparência](#11-temas-e-aparência)
  - [Login e sincronização entre aparelhos](#12-login-e-sincronização-entre-aparelhos)
- [Instalar no celular](#instalar-no-celular)
- [Versões (branches)](#versões-branches)
- [Seus dados](#seus-dados)
- [Para quem desenvolve](#para-quem-desenvolve)

---

## Destaques

| | |
|---|---|
| 🧾 **Orçamento em 1 minuto** | Atalhos de produto, cliente que se preenche sozinho, documento com o timbrado da empresa. |
| 🔁 **Aprovou, virou pedido** | Mudar o orçamento para *Aprovado* cria o pedido idêntico, com status de produção e de pagamento. |
| 🎨 **Custo real da estampa** | Calcula pela área da estampa na folha de DTF (por metro) ou DTF UV (folha A4/A3), com frete proporcional. |
| 🖨️ **Custo da peça 3D** | Filamento, energia, tempo de impressão e de limpeza para PLA, PETG, ABS e TPU. |
| 💬 **Envio pelo WhatsApp** | Manda a imagem do orçamento e o texto direto para o cliente (WhatsApp ou Business). |
| 📊 **Balanço do mês** | Faturamento, custos, despesas fixas (Claude, DAS, Canva…) e lucro líquido, com PDF e planilha. |
| ☁️ **Equipe sincronizada** | Cada pessoa entra com o próprio e-mail; o que um aparelho muda aparece nos outros na hora. |
| 🔔 **Lembretes** | Avisos no celular quando um orçamento vai vencer ou um pedido está perto do prazo. |
| 👀 **Feito para ler sem esforço** | Letras grandes, contraste alto, três tamanhos de texto, modo escuro e 8 temas. |

---

## As telas do app

### 1. Orçamentos

<table><tr>
<td width="300"><img src="docs/screenshots/01-orcamentos.jpg" width="280" alt="Lista de orçamentos"></td>
<td>

A tela inicial reúne tudo o que está em andamento.

- **Avisos no topo**: orçamentos que vencem nos próximos 4 dias. Tocar em *Ver* filtra a lista.
- **Resumo em quadrados**: valor *em aberto*, *aprovados no mês* e *taxa de aprovação*. Cada quadrado também filtra a lista ao tocar.
- **Busca** por cliente, número, vendedor ou data (ex.: `25/11`).
- **Filtros de status** em uma faixa que desliza: Todos, Em aberto, Rascunho, Enviado, Aguardando sinal, Aprovado, Recusado, Vencido.
- Cada orçamento mostra número, cliente, evento, data de entrega, valor e status colorido.
- **+ Novo orçamento** no botão flutuante.
- Orçamentos passam sozinhos para **Vencido** quando a validade acaba.

</td></tr></table>

### 2. Editor de orçamento: status, vendedor e cliente

<table><tr>
<td width="300"><img src="docs/screenshots/02-orcamento-cliente.jpg" width="280" alt="Status, vendedor e cliente"></td>
<td>

- **Status** em botões: Rascunho, Enviado, Aguardando sinal, Aprovado, Recusado, Vencido. Ao marcar **Aprovado**, o app cria o **pedido idêntico** automaticamente.
- **Vendedor** em uma lista pré-cadastrada (com opção de cadastrar um novo ali mesmo). O vendedor aparece no documento e nos relatórios.
- **Cliente e datas**: nome, telefone/WhatsApp, empresa ou evento, emissão, validade e entrega.
- **Clientes já atendidos** aparecem como botões pequenos **abaixo** do nome depois de 2 letras — um toque preenche nome, telefone e empresa, sem cobrir o que você está digitando.
- Mais abaixo: desconto (% ou R$), frete, sinal, prazo de produção, observações e **mockups** (fotos do produto com legenda, que vão para o documento).

</td></tr></table>

### 3. Itens e cálculo da estampa

<table><tr>
<td width="300"><img src="docs/screenshots/03-itens-estampa.jpg" width="280" alt="Itens com cálculo da estampa"></td>
<td>

- Cada item tem **uma cor própria** (azul, verde, roxo, laranja…) e a etiqueta **ITEM 1, ITEM 2…** em destaque.
- **Atalhos de produto** (Camiseta, Caneca, Eco bag, Peça 3D…) já trazem técnica e descrição. O que você cria em **+ Outro** fica salvo como atalho.
- Campos: produto, **técnica / material**, descrição, quantidade, valor unitário e custo da peça lisa.
- **Insumos por categoria** (tags, panfleto, fita…): o valor da categoria entra sozinho no custo.
- **Calcular estampa**: informe o tamanho de cada estampa e o app calcula o custo pela área ocupada na folha:
  - **DTF** comprado por metro (folha 57 × 100 cm), com faixas de preço por quantidade de metros;
  - **DTF UV** comprado por folha **A4** ou **A3** — escolher a técnica *DTF UV* troca o material sozinho;
  - **frete do motoboy** dividido pelo tamanho da estampa (uma estampa que ocupa 2% da folha leva 2% do frete).

</td></tr></table>

### 4. Impressão 3D

<table><tr>
<td width="300"><img src="docs/screenshots/11-impressao-3d.jpg" width="280" alt="Cálculo da peça 3D"></td>
<td>

Ao escolher um filamento (**PLA, PETG, ABS, TPU** ou outro cadastrado) em *Técnica / material*, o cálculo da estampa vira o **cálculo da peça 3D**:

- preço do filamento (R$/kg) — opcional, senão usa o padrão daquele filamento;
- gramas de filamento gastas;
- tempo de impressão (horas e minutos);
- tempo para limpar a peça.

O app soma **filamento + energia da impressora + limpeza (valor da sua hora)** e, se quiser, o desgaste da impressora. Os insumos da categoria *Impressão 3D* (R$ 1,50 por padrão) entram no total.

</td></tr></table>

### 5. Custos e lucro

<table><tr>
<td width="300"><img src="docs/screenshots/04-custos-lucro.jpg" width="280" alt="Custos e lucro do orçamento"></td>
<td>

Um cartão **que só você vê** (nunca vai para o cliente):

- **Receita, custos, lucro e margem** do orçamento ou pedido, com cor indicando se a margem está boa.
- Detalhamento: peças e estampas + insumos por categoria + outros custos.
- **Outros custos deste pedido** (frete pago, arte, embalagem…). Custos com o nome *moto*, *Uber* ou *motoboy* podem ser marcados como **proporcionais ao tamanho da estampa**.
- Aviso quando algum item está sem custo informado.

</td></tr></table>

### 6. Documento para o cliente (PDF, PNG e WhatsApp)

<table><tr>
<td width="340"><img src="docs/screenshots/05-documento.jpg" width="320" alt="Documento do orçamento"></td>
<td>

O orçamento sai com a cara da empresa:

- **Cabeçalho do papel timbrado**: logo, razão social, CNPJ, endereço, CEP, cidade e telefone.
- Número, emissão, validade e entrega; cliente, evento e **vendedor**.
- Tabela de itens, subtotal, desconto, frete, **total**, sinal e restante.
- Prazo, pagamento (**Pix**) e chave Pix; **observações em negrito**.
- Rodapé: *“Produção iniciada após aprovação da arte e pagamento do sinal.”* (no pedido: *“Pedido confirmado conforme o orçamento Nº …”*), Instagram e e-mail com ícones.
- Página extra com os **mockups**.

Na barra de baixo: **WhatsApp** (envia a imagem + mensagem para o número do cliente, escolhendo WhatsApp ou Business), **PNG** e **PDF** (salvos na pasta *Downloads/Random Prints*).

</td></tr></table>

### 7. Pedidos

<table><tr>
<td width="300"><img src="docs/screenshots/06-pedidos.jpg" width="280" alt="Lista de pedidos"></td>
<td>

- **Alertas**: pedido atrasado e pedido a 3 dias do prazo.
- Resumo: **em produção**, **prontos**, **entregar em 7 dias** (com atrasados) e **a receber**.
- Dois controles independentes:
  - **Produção**: Em produção → Pronto p/ entrega → Entregue (ou Cancelado);
  - **Pagamento**: Sem pagamento → Sinal pago → Pago.
- Filtros por produção e por pagamento (ex.: *entregue mas falta pagar*).
- O pedido guarda o número do orçamento de origem e tem o mesmo documento (PDF/PNG/WhatsApp).

</td></tr></table>

### 8. Busca e filtro por data

<table><tr>
<td width="300"><img src="docs/screenshots/07-filtro-data.jpg" width="280" alt="Filtro por data"></td>
<td>

Em orçamentos e pedidos, **Filtrar por data**:

- escolha **data de emissão** ou **data de entrega**;
- atalhos **Hoje**, **Últimos 7 dias**, **Este mês**, **Mês passado**;
- ou um período **De / Até**.

O filtro de data funciona junto com os filtros de status e pagamento, e o botão mostra o período escolhido. *Limpar data* volta tudo.

</td></tr></table>

### 9. Relatórios e balanço do mês

<table><tr>
<td width="300"><img src="docs/screenshots/08-relatorios.jpg" width="280" alt="Relatórios"></td>
<td width="300"><img src="docs/screenshots/09-balanco.jpg" width="280" alt="Balanço do período"></td>
</tr><tr><td colspan="2">

- Período: este mês, mês passado, últimos 30 dias, este ano ou datas escolhidas.
- **Faturamento, ticket médio, peças vendidas e taxa de conversão** de orçamentos em pedidos.
- Gráfico de **faturamento** (por dia ou por mês), **produtos mais vendidos**, **por técnica/material**, **melhores clientes**, **por vendedor** (pedidos, valor e lucro) e a lista de pedidos do período.
- **Balanço do período**: faturamento − custos dos pedidos = **lucro bruto** − **despesas fixas** = **lucro líquido** (verde quando é lucro, vermelho quando é prejuízo), com a lista das despesas fixas por mês e no período.
- **Baixar relatório em PDF** e **Planilha (CSV)**.

</td></tr></table>

### 10. Ajustes

<table><tr>
<td width="300"><img src="docs/screenshots/10-ajustes.jpg" width="280" alt="Ajustes"></td>
<td>

Cada seção abre e fecha tocando no título (o app lembra quais ficaram abertas):

| Seção | O que tem |
|---|---|
| **Aparência** | Modo claro/escuro/automático, tema de cores e tamanho do texto. |
| **Sua empresa** | Dados e logo que aparecem no documento. |
| **Vendedores** | Equipe e *quem usa este aparelho* (novos orçamentos já saem com esse nome). |
| **Clientes** | Cadastro automático a partir dos orçamentos; editar, buscar, apagar. |
| **Produtos e técnicas** | Produtos (nome, descrição, categoria de insumos) e técnicas/materiais. |
| **Estampa** | Materiais por metro ou por folha, faixas de preço e frete. |
| **Impressão 3D** | Filamentos e preço do kg, energia, valor da hora, impressora. |
| **Insumos por peça** | Valor por categoria: camisas, canecas, 3D, outros. |
| **Despesas fixas do mês** | Claude, DAS do MEI, Canva… — só entram no relatório. |
| **WhatsApp** | Qual WhatsApp usar para enviar. |
| **Notificações** | Lembretes de vencimento e de prazo. |
| **Backup** | Exportar e importar todos os dados (arquivo JSON). |
| **Lixeira** | Ver por completo, restaurar ou apagar de vez. |

Botões de **excluir / remover / apagar** são sempre **vermelhos**.

</td></tr></table>

### 11. Temas e aparência

<p align="center"><img src="docs/screenshots/temas.jpg" width="100%" alt="Temas Pixel art, Vidro, Preto e laranja e Lavanda"></p>

Oito temas — **Random Prints** (verde, padrão), **Lavanda**, **Azul marinho**, **Grafite**, **Vinho**, **Preto e laranja**, **Pixel art** (muda o app inteiro para o estilo 8 bits) e **Vidro** (efeito vidro fosco) — cada um com modo claro e escuro. Três tamanhos de texto: **Normal, Grande e Maior**. O documento do cliente mantém sempre as cores e fontes da marca.

### 12. Login e sincronização entre aparelhos

<table><tr>
<td width="300"><img src="docs/screenshots/12-login.jpg" width="280" alt="Tela de entrada"></td>
<td width="300"><img src="docs/screenshots/13-sincronizar.jpg" width="280" alt="Sincronizar aparelhos"></td>
</tr><tr><td colspan="2">

**Exclusivo da versão 2.0.** Os orçamentos, pedidos, ajustes e fotos de mockup ficam na nuvem da empresa (Firebase, do Google, plano gratuito):

- **Entrada com e-mail e senha** — *Criar conta* na primeira vez, *Esqueci a senha*, ou *Usar sem sincronizar* (o app funciona só no aparelho).
- **Tudo em tempo real**: o que um celular altera aparece nos outros na hora. Sem internet, o app guarda e envia quando a conexão voltar.
- **Só entra quem o dono libera**: em *Ajustes → Sincronizar aparelhos*, o dono digita o e-mail do vendedor e toca em **Liberar** (ou **Remover** para tirar o acesso). Quem não foi liberado vê uma tela explicando como pedir acesso.
- **Copiar código para vendedor**: gera uma mensagem pronta para o WhatsApp com o código de conexão.
- **Enviar dados deste celular para a nuvem**: leva para a nuvem os orçamentos e pedidos que estavam só no aparelho, sem duplicar.
- O app mostra as **regras de segurança** já com o e-mail do dono, prontas para colar no Firebase.

**Configurar pela primeira vez (dono):** criar um projeto em [console.firebase.google.com](https://console.firebase.google.com) → ativar *Authentication* com e-mail/senha → criar o *Firestore* (região São Paulo, modo produção) → colar as regras que o app gera → registrar um app Web e colar o `firebaseConfig` em *Ajustes → Sincronizar aparelhos* → criar a conta com o mesmo e-mail das regras.

</td></tr></table>

---

## Instalar no celular

1. Abra a página de **[Releases](../../releases)** no celular e baixe o arquivo **`RandomPrints-2.0.apk`** da versão 2.0 mais recente.
2. Toque no arquivo baixado. Se o Android pedir, permita *instalar apps desta fonte*.
3. Para atualizar, é só instalar o APK novo por cima: **os dados continuam**.
4. O Random Prints 2.0 é um app separado: pode ficar instalado junto com a versão estável. Para trazer os dados do app antigo, use **Backup → Exportar** nele e **Importar** no 2.0.

> Dica: de vez em quando use **Ajustes → Backup → Exportar** e guarde o arquivo no Drive ou no WhatsApp.

## Versões (branches)

| Branch | App | Para quem |
|---|---|---|
| **`main`** | **Random Prints** (`br.com.randomprints.gestao`) — versão **estável**, sem login | Um aparelho; os dados ficam no celular. |
| **`versao-2.0`** | **Random Prints 2.0** (`br.com.randomprints.gestao2`) — com **login e sincronização** entre aparelhos (Firebase) | Dono + vendedores vendo os mesmos orçamentos e pedidos. |

Os dois apps podem ficar instalados ao mesmo tempo no mesmo celular.

## Seus dados

- **Sem sincronização**, tudo fica salvo no próprio celular. **Com sincronização**, fica na nuvem da empresa (Firebase) e também guardado no aparelho para funcionar **sem internet**.
- Fotos dos mockups vão reduzidas para a nuvem, para aparecerem em todos os aparelhos.
- **Backup** em Ajustes exporta tudo em um arquivo, que pode ser importado em outro celular.
- Custos, margens e lucro **nunca** aparecem no documento enviado ao cliente.

## Para quem desenvolve

<details>
<summary><b>Estrutura, build e como contribuir</b></summary>

| Caminho | Conteúdo |
|---|---|
| `www/index.html` | O app inteiro: um único HTML com CSS e JavaScript (sem framework). |
| `native/` | Plugin Android `RPNative` (salvar em Downloads, compartilhar, abrir o WhatsApp, botão voltar) e ícone das notificações. |
| `scripts/prepare-www.sh` | Copia bibliotecas (html2canvas, jsPDF) e fontes para `www/vendor`. |
| `scripts/patch-android.sh` | Ajusta o projeto Android gerado pelo Capacitor (permissões, versão, assinatura fixa). |
| `assets/` | Ícone e tela de abertura. |
| `.github/workflows/build-apk.yml` | Gera o APK 2.0 no GitHub Actions a cada push na branch `versao-2.0` e publica em *Releases*. |
| `web/index.html` | Cópia da versão web (página publicada no Claude). |
| `tests/` | Firebase simulado (`mockfb.js`) e teste de sincronização entre dois aparelhos. |
| `docs/screenshots/` | Imagens deste README (dados fictícios). |
| `CLAUDE.md` | Guia detalhado do projeto para o Claude Code. |

**Tecnologias:** Capacitor 6 · Firebase (Auth + Firestore) · Local Notifications · html2canvas · jsPDF · Plus Jakarta Sans, Pixelify Sans e Press Start 2P.

**Fluxo:** edite `www/index.html` → teste no navegador (Playwright, 390 × 844 e 360 px, claro/escuro) → commit → push na `versao-2.0` → o GitHub Actions gera `RandomPrints-2.0.apk` em *Releases*.

</details>

---

<p align="center"><sub>Random Prints Personalizados · Rio de Janeiro – RJ · <a href="https://instagram.com/randomprints.gg">@randomprints.gg</a></sub></p>
