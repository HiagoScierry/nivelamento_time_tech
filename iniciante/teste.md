
# Nível Iniciante-Intermediário (Agregador de Vendas)

### 🎯 Objetivo

Avaliar a capacidade de ler e escrever arquivos, manipular strings e agregar dados usando estruturas como dicionários ou mapas.

### 📝 O Desafio

Você receberá um arquivo `vendas.txt` contendo múltiplas vendas de produtos. Seu programa deve ler este arquivo, processar os dados e **agregar** o total de itens vendidos e a receita (faturamento) para cada produto.

Ao final, seu programa deve **criar um novo arquivo** chamado `relatorio_final.txt` com os dados agregados.

### 📁 Arquivo de Entrada (`vendas.txt`)

O formato é `Produto,Preço,Quantidade`.

```
Camiseta,50.00,2
Calca,110.00,1
Meia,15.00,5
Camiseta,50.00,1
Calca,110.00,2
Meia,15.00,10
```

### 📋 Regras de Implementação

1.  **Leitura de Arquivo:** O programa deve obrigatoriamente ler o arquivo `vendas.txt`.
2.  **Manipulação de Dados:** Para cada linha, o programa deve:
      * Separar os dados (ex: usando `split` pela vírgula).
      * Converter os valores de preço e quantidade de string para número (float/int).
      * Calcular o total daquela linha (Preço × Quantidade).
3.  **Agregação:** O programa deve usar uma estrutura de dados (como um **Dicionário**, **Mapa** ou `Hashmap`) para agrupar os resultados por produto.
      * Para cada produto, você deve somar a `Quantidade` total vendida e a `Receita Total`.
      * Ex: "Camiseta" aparece duas vezes. O total de `Quantidade Vendida` é 3 (2 + 1) e a `Receita Total` é 150.00 (100.00 + 50.00).
4.  **Escrita de Arquivo:** O programa deve **criar um novo arquivo** `relatorio_final.txt` contendo o relatório formatado.

### 📄 Saída Esperada (`relatorio_final.txt`)

O arquivo gerado deve ter o seguinte formato:

```
Produto: Camiseta
  Quantidade Vendida: 3
  Receita Total: 150.00

Produto: Calca
  Quantidade Vendida: 3
  Receita Total: 330.00

Produto: Meia
  Quantidade Vendida: 15
  Receita Total: 225.00
```

