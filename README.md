# Team_Balancer

Sistema em Java para organizar jogadores em times de forma equilibrada. Você cadastra os jogadores com nome e uma habilidade quantificável, define quantos times quer criar e com quantos jogadores cada um, e o sistema distribui todo mundo automaticamente usando um sorteio serpentino, que evita que um time fique muito mais forte que os outros.

## Como funciona

1. Os jogadores cadastrados são armazenados em um vetor.
2. O usuário informa a quantidade total de jogadores e quantos jogadores cada time deve ter. A partir dessas informações, o sistema calcula automaticamente a quantidade de times necessária.
3. O `Sorteador` ordena os jogadores pela habilidade e distribui entre os times no formato serpentina: o primeiro colocado vai para o time 1, o segundo para o time 2, e assim sucessivamente até o último time. Ao chegar no fim, a ordem se inverte e volta do último time para o primeiro, repetindo esse vaivém até que todos os jogadores estejam distribuídos.

Esse método evita que os melhores jogadores fiquem concentrados nos primeiros times, mantendo o nível geral mais parelho.

## Estrutura do projeto

```
Team_Balancer/
├── src/
│   ├── Dominio/
│   │   ├── Funcoes.java      # funções auxiliares usadas no sistema
│   │   ├── Jogador.java      # representa um jogador (nome e habilidade)
│   │   ├── Sorteador.java    # lógica do sorteio serpentina
│   │   └── Times.java        # representa um time e seus jogadores
│   └── Test/
│       └── Main.java         # ponto de entrada da aplicação
```

## Pré-requisitos

- JDK instalado (Java 8 ou superior)
- Um editor de sua preferência (o projeto foi desenvolvido usando VS Code com a extensão de Java)

## Como clonar e rodar

Clone o repositório:

```bash
git clone https://github.com/seu-usuario/Team_Balancer.git
cd Team_Balancer
```

Compile os arquivos fonte:

```bash
javac -d bin src/Dominio/*.java src/Test/Main.java
```

Execute o programa:

```bash
java -cp bin Test.Main
```

Se estiver usando o VS Code com a extensão Java, basta abrir o arquivo `Main.java` e clicar em "Run" acima do método `main`. O programa vai pedir os dados dos jogadores e as configurações dos times direto no terminal.

## Contribuindo

Sinta-se à vontade para abrir issues ou pull requests com melhorias, correções ou novas funcionalidades.