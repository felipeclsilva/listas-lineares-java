# Estruturas de Dados

Projeto didático em Java com implementações próprias de estruturas de dados lineares, tabelas hash e árvore binária de busca. Os exemplos ficam nos `Main.java` de cada pacote; alguns exemplos alternativos estão comentados para facilitar a troca entre implementações.

## Requisitos

- JDK **21.0.13.1**.
- VS Code com o **Extension Pack for Java**, ou IntelliJ IDEA.
- Não há dependências externas nem ferramenta de build obrigatória.

### Instalar e verificar o JDK no Windows

1. Baixe o **Eclipse Temurin JDK 21.0.13.1** pela [página oficial de versões do Temurin](https://adoptium.net/temurin/releases/?version=21). Selecione Windows, arquitetura x64 e pacote JDK; instale o MSI.
2. Durante a instalação, habilite as opções para configurar `JAVA_HOME` e adicionar o Java ao `Path`, se forem oferecidas. Caso contrário, em **Editar as variáveis de ambiente do sistema > Variáveis de Ambiente**, crie `JAVA_HOME` apontando para a pasta de instalação do JDK e adicione `%JAVA_HOME%\bin` à variável `Path`.
3. Abra um terminal novo e confira:

```powershell
java -version
javac -version
```

Os dois comandos devem mostrar a versão `21.0.13.1`. Se houver mais de um Java instalado, confira se `JAVA_HOME` e a ordem do `Path` apontam para essa instalação.

### Instalar a IDE

- **VS Code:** baixe e instale pelo [site oficial](https://code.visualstudio.com/Download). Depois, instale o [Extension Pack for Java](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-pack) pela aba Extensions.
- **IntelliJ IDEA:** baixe e instale pelo [site oficial da JetBrains](https://www.jetbrains.com/idea/download/). A edição Community é suficiente para este projeto.

## Estruturas implementadas

### Listas (`src/Lista`)

- `Lista`: interface com operações de inserção, remoção, consulta, tamanho e limpeza.
- `ListaEstatica`: lista baseada em vetor, com redimensionamento ao adicionar elementos no final.
- `ListaDinamica`: lista duplamente encadeada, com inserções e remoções por posição ou valor.
- `ListaOrdenada`: lista duplamente encadeada que mantém os valores em ordem crescente.

### Pilhas (`src/Pilha`)

- `PilhaEstatica`: pilha baseada em vetor.
- `PilhaDinamica`: pilha encadeada por nós.
- Operações demonstradas: `push`, `pop`, `peak`, `size`, `empty` e `clear`.

### Filas (`src/Fila`)

- `FilaEstatica`: fila baseada em vetor.
- `FilaDinamica`: fila encadeada.
- `FilaPrioridadeLNO`: fila de prioridade em lista não ordenada; localiza o elemento de maior prioridade ao remover.
- `FilaPrioridadeLO`: fila de prioridade em lista ordenada; mantém a lista ordenada durante a inserção.
- As filas oferecem operações como `enqueue`, `dequeue`, `peak`, `size`, `empty` e `clear`.

### Tabelas hash (`src/Hash`)

- `HashAberto`: tabela com endereçamento aberto e sondagem linear para tratar colisões.
- `HashFechado`: tabela com encadeamento separado; cada posição contém uma `ListaDinamica`, permitindo armazenar mais de um valor que gere o mesmo índice.
- Ambas possuem operações de inclusão, remoção e busca (`add`, `remove` e `contains`).

### Árvore (`src/Arvore`)

- `ArvoreBinBusca`: árvore binária de busca com inserção, remoção, busca, limpeza e percursos em pré-ordem, em ordem e pós-ordem.

## Executar no VS Code

1. Instale o JDK 21.0.13.1 e a extensão **Extension Pack for Java**.
2. No VS Code, abra a pasta raiz deste projeto.
3. Se necessário, use **Java: Configure Java Runtime** na paleta de comandos e selecione o JDK 21.
4. Abra um dos arquivos `Main.java` e use **Run** acima do método `main`.

Cada pacote tem sua própria classe principal: `Arvore.Main`, `Fila.Main`, `Hash.Main`, `Lista.Main` e `Pilha.Main`. Para alternar entre implementações nos exemplos, ajuste as linhas comentadas no `Main.java` correspondente.

## Executar no IntelliJ IDEA

1. Instale o JDK 21.0.13.1.
2. Abra a pasta raiz do projeto (que contém `estruturaDeDados-ex1.iml`).
3. Em **File > Project Structure**, selecione o JDK 21 como **Project SDK** e confirme que `src` está marcado como **Sources**.
4. Abra o `Main.java` desejado e execute-o pelo ícone ao lado do método `main`.

## Compilar e executar pelo terminal

No PowerShell, na pasta raiz do projeto:

```powershell
New-Item -ItemType Directory -Force out
$sources = Get-ChildItem .\src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d .\out $sources
```

Execute uma das classes principais:

```powershell
java -cp .\out Arvore.Main
java -cp .\out Fila.Main
java -cp .\out Hash.Main
java -cp .\out Lista.Main
java -cp .\out Pilha.Main
```
