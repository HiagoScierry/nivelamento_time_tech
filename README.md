## Nivelamento — Time Tech

Bem-vindo(a)! Este repositório contém exercícios e materiais para o processo de nivelamento técnico do time.

Siga as instruções abaixo para participar corretamente.

### Estrutura do repositório

- `iniciante/` — exercícios e arquivos para quem está no nível iniciante.
- `avançado/` — exercícios e arquivos para quem está no nível avançado.

### Antes de começar — fork do repositório

Quem vai fazer o nivelamento deve primeiro fazer um fork deste repositório para a sua conta do GitHub. Não trabalhe diretamente no repositório original (upstream).

Passos resumidos:

1. No GitHub, abra o repositório original e clique em "Fork" para criar uma cópia no seu perfil.
2. Clone o seu fork localmente:

```bash
git clone https://github.com/<seu-usuario>/<nome-do-fork>.git
cd <nome-do-fork>
```

3. Crie uma branch específica para o seu trabalho (use seu nome no nome da branch):

```bash
git checkout -b nivelamento/<seu-nome>
```

### Onde colocar sua resposta

- Escolha o diretório apropriado: `iniciante/` ou `avançado/`.
- Adicione seus arquivos (código, soluções, documentos) dentro deste diretório. Se for um exercício que pede modificar ou criar arquivos específicos, siga as instruções do enunciado dentro da pasta correspondente.
- Atualize o arquivo `membros.txt` adicionando seu nome (e opcionalmente e-mail ou link do GitHub).

Exemplo de fluxo de trabalho:

```bash
# criar/editar arquivos na branch
git add .
git commit -m "Nivelamento: solução do <seu-nome> para <exercício>"
git push origin nivelamento/<seu-nome>
```

### Abrir Pull Request (PR)

Depois de subir a branch no seu fork, abra um Pull Request no repositório original (upstream). Use um título claro, por exemplo:

`Nivelamento - <Seu Nome> - <Nível>`

No corpo do PR descreva brevemente o que foi feito e onde encontrar sua solução (ex.: `iniciante/exercicio-1/`).

O mantenedor do repositório irá revisar e comentar se necessário.

### Boas práticas

- Faça commits pequenos e com mensagens claras.
- Inclua instruções básicas (README dentro da pasta do exercício) se sua solução precisar rodar localmente.
- Se sua solução depende de uma linguagem ou ferramenta específica, descreva como executar (com comandos) no README da sua pasta.

### Contato / Dúvidas

Se tiver dúvidas ou problemas, abra uma issue neste repositório ou mande uma mensagem ao responsável pelo nivelamento.

---

Obrigado por participar. Boa sorte no nivelamento!
