# Nível Avançado (Processador da Biblioteca - POO)

### 🎯 Objetivo

Avaliar o design de classes (POO), implementação de regras de negócio, gerenciamento de estado e manipulação de múltiplos arquivos (I/O).

### 📝 O Desafio

Você deve simular um sistema de biblioteca que processa solicitações de empréstimo em lote. O sistema deve:

1.  **Carregar Dados:** Ler os arquivos `catalogo.txt` e `membros.txt` para "popular" a memória.
2.  **Processar Solicitações:** Ler o arquivo `solicitacoes.txt` linha por linha.
3.  **Aplicar Regras:** Para cada solicitação, aplicar as regras de negócio e atualizar o estado do sistema.
4.  **Gerar Relatórios:** Escrever os resultados em dois arquivos: `emprestimos_sucesso.txt` e `emprestimos_falha.txt`.

### 📋 Regras de Implementação

1.  **Design (POO):** A solução **deve** ser implementada usando Programação Orientada a Objetos. Espera-se a criação de classes para modelar o domínio, como:
      * `Livro` (com propriedades como `id`, `titulo`, `estaEmprestado`).
      * `Membro` (com propriedades como `id`, `nome`, `limiteEmprestimos`, `livrosEmprestados`).
      * `Biblioteca` (classe principal que orquestra as ações, carrega os arquivos e processa as solicitações).
2.  **Gerenciamento de Estado:** O sistema deve manter o estado. Se um livro é emprestado na linha 1 das solicitações, ele deve constar como `estaEmprestado = true` para uma solicitação na linha 4.
3.  **Regras de Negócio (Lógica de Empréstimo):** Uma solicitação de empréstimo (`idMembro`, `idLivro`) deve **FALHAR** e ser registrada em `emprestimos_falha.txt` se *qualquer uma* das seguintes condições for verdadeira:
      * O `idMembro` não for encontrado.
      * O `idLivro` não for encontrado no catálogo.
      * O livro solicitado já estiver emprestado (`estaEmprestado == true`).
      * O membro já tiver atingido seu `limiteEmprestimos`.
4.  **Sucesso:** Se nenhuma das regras de falha for atendida, o empréstimo é um **SUCESSO**:
      * O estado do livro deve ser atualizado (`estaEmprestado = true`).
      * O livro deve ser adicionado à lista de livros do membro.
      * O registro deve ser escrito em `emprestimos_sucesso.txt`.

### 📁 Arquivos de Entrada

**`catalogo.txt`** (Formato: `ID_Livro,Titulo,Autor`)

```
L001,O Senhor dos Aneis,J.R.R. Tolkien
L002,Duna,Frank Herbert
L003,1984,George Orwell
```

**`membros.txt`** (Formato: `ID_Membro,Nome,LimiteDeEmprestimos`)

```
M01,Ana Silva,2
M02,Bruno Costa,3
```

**`solicitacoes.txt`** (Formato: `ID_Membro,ID_Livro`)

```
M01,L001
M02,L002
M01,L003
M02,L001
M01,L002
M99,L001
M02,L999
```

### 📄 Saídas Esperadas (Gerar 2 arquivos)

**1. `emprestimos_sucesso.txt`** (Formato: `ID_Membro,ID_Livro,TituloDoLivro`)

```
M01,L001,O Senhor dos Aneis
M02,L002,Duna
M01,L003,1984
```

**2. `emprestimos_falha.txt`** (Formato: `ID_Membro,ID_Livro,Motivo da Falha`)

```
M02,L001,Livro ja esta emprestado
M01,L002,Limite de emprestimos atingido
M99,L001,Membro nao cadastrado
M02,L999,Livro nao encontrado no catalogo
```

*(Nota: O motivo da falha pode variar ligeiramente dependendo da ordem exata da sua verificação, mas deve ser logicamente correto).*