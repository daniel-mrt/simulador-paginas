# Simulador de Algoritmos de Substituição de Páginas

## Descrição

Este projeto é um simulador de gerenciamento de memória virtual que avalia o desempenho de algoritmos de substituição de páginas. Implementado em Java com padrão MVC (Model-View-Controller), o simulador permite testar sequências de referências de páginas e visualizar o número de faltas de página para cada algoritmo, além de um gráfico comparativo.

Os algoritmos suportados incluem:

* **FIFO (First In, First Out)**: Substitui a página mais antiga.
* **LRU (Least Recently Used)**: Substitui a menos recentemente usada.
* **Ótimo (Optimal)**: Substitui a página usada mais tarde no futuro (ideal teórico).
* **NFU (Not Frequently Used)**: Substitui baseado na menor frequência de uso.

A interface gráfica usa Java Swing para inputs e resultados, com JFreeChart para gráficos de barras comparativos.

## Recursos

* Simulação de 4 algoritmos de substituição de páginas.
* Interface gráfica simples e moderna.
* Gráfico interativo comparando faltas de página.
* Suporte a sequências personalizadas de referências.

## Pré-requisitos

* **Java** (testado com Java 21).
* **JFreeChart**: Bibliotecas `jfreechart-1.5.6.jar` e `jcommon-1.0.24.jar` (incluídas no repositório em `lib/`).

## Instalação

1. Clone o repositório:

```
git clone https://github.com/daniel-mrt/simulador-paginas
cd simulador-paginas
```

2. Compile o projeto (via linha de comando ou IDE como IntelliJ/Eclipse):

```
javac -cp "lib/*" -d bin src/*.java src/model/*.java src/view/*.java src/controller/*.java
```

3. Para rodar:

* **Linux/Mac**:

```
java -cp "lib/*:bin" App
```

* **Windows**:

```
java -cp "lib/*;bin" App
```

## Uso

1. Abra o aplicativo (janela "Simulador de Memória Virtual").
2. Insira a **sequência de páginas** no campo superior (ex: `7,0,1,2,0,3,0,4,2,3,0,3,2,1,2,0,1,7,0,1` – sequência clássica).
3. Defina o **número de frames** (ex: `3`).
4. Clique em **Simular**.
5. Veja os resultados em texto (faltas por algoritmo) e no gráfico de barras abaixo.

**Exemplo de Saída** (para sequência acima com 3 frames):

* FIFO: 15 faltas
* LRU: 12 faltas
* Ótimo: 9 faltas
* NFU: 13 faltas

O gráfico compara visualmente o desempenho (menor barra = melhor).
