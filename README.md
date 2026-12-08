# Aula_Auto

Exemplos de estruturas de dados e algoritmos implementados em Java durante as aulas de Estruturas de Dados.

Cada pasta `AulaXX` é um projeto Eclipse independente e contém o código-fonte em `src` e os arquivos compilados em `bin`.

## Conteúdo

| Aula | Conteúdo |
|---|---|
| [Aula02](Aula02) | Busca exaustiva, busca binária e ordenação Bubble Sort e Selection Sort |
| [Aula03](Aula03) | Lista encadeada simples |
| [Aula04](Aula04) | Lista duplamente encadeada |
| [Aula05](Aula05) | Lista circular encadeada |
| [Aula06](Aula06) | Fila e pilha |
| [Aula07](Aula07) | Deque e deque bancário |
| [Aula08](Aula08) | Matriz esparsa |
| [Aula09](Aula09) | Árvore com cinco filhos |
| [Aula10](Aula10) | Árvore binária e percursos pré-ordem, em ordem e pós-ordem |
| [Aula11](Aula11) | Busca e navegação em árvore binária |
| [Aula12](Aula12) | Árvore rubro-negra |
| [Aula13](Aula13) | Árvore AVL |
| [Aula14](Aula14) | Árvore B |
| [Aula15](Aula15) | Grafo não direcionado |
| [Aula16](Aula16) | Busca de percurso em grafo |
| [Aula17](Aula17) | Digrafo e ordenação topológica |

## Requisitos

- Java JDK 8 ou superior
- Eclipse IDE (opcional, para abrir os projetos existentes)

## Como executar

No Eclipse, importe a pasta da aula desejada como projeto Java existente e execute a classe `Principal`.

Também é possível compilar e executar uma aula pelo terminal. Por exemplo:

```bash
mkdir -p Aula06/out
javac -d Aula06/out $(find Aula06/src -name "*.java")
java -cp Aula06/out Principal
```

A aula 02 não possui uma classe `Principal`; execute diretamente uma das classes disponíveis em `Aula02/src`, como `BubbleSort`, `BuscaBinaria`, `BuscaExaustiva` ou `SelectionSort`.

## Licença

Este projeto está disponível sob a licença MIT. Consulte o arquivo [LICENSE](LICENSE).

