# Random Prints – app de gestão

App Android (Capacitor) com orçamentos, pedidos, mockups, relatórios de vendas e envio pelo WhatsApp.

- O código do app fica em `www/index.html`.
- A cada envio para a branch `main`, o GitHub Actions gera o APK.
- Para baixar: aba **Releases** deste repositório → arquivo `RandomPrints.apk`.
- Todos os builds usam a mesma chave (`keystore/debug.keystore`), então dá para atualizar o app por cima sem perder os dados.

---

# Minhas Finanças (pasta `financas/`)

App Android separado, de controle financeiro pessoal: lançamento rápido de gastos, dashboard do mês, contas fixas com notificação de vencimento e investimentos.

- O código fica em `financas/www/index.html`.
- Ao enviar mudanças dentro de `financas/`, o GitHub Actions gera o APK (workflow "Gerar APK - Minhas Finanças").
- Para baixar: aba **Releases** → versão "Minhas Finanças" → arquivo `MinhasFinancas.apk`.
- É um app diferente do Random Prints (outro ícone e outros dados); os dois podem ficar instalados juntos.
