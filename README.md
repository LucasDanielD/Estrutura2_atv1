<h1 align="center">
  📚 Estrutura de Dados II - Algoritmos Elementares de Ordenação
</h1>

<p align="center">
  <img alt="Java" src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white" />
  <img alt="Estrutura de Dados" src="https://img.shields.io/badge/Estrutura%20de%20Dados-00599C?style=for-the-badge" />
</p>

---

## 📌 Sobre o Projeto

Este repositório contém as soluções para os **Exercícios de Fixação** da disciplina de Estrutura de Dados II, do curso de Tecnologia em Análise e Desenvolvimento de Sistemas (IFTM - Campus Patrocínio).

O foco desta atividade é aprofundar o entendimento teórico e prático sobre algoritmos de ordenação elementares de complexidade quadrática $O(N^2)$, explorando variações e adaptações dos métodos clássicos: **Bubble Sort**, **Selection Sort** e **Insertion Sort**.

---

## 🚀 Soluções Implementadas

O projeto está dividido em 5 questões, cada uma abordando uma peculiaridade ou modificação em um algoritmo de ordenação específico. Abaixo está a descrição detalhada do comportamento de cada solução desenvolvida.

### 🔹 Questão 1: Ordenação de Caracteres em String (Bubble Sort)
**Objetivo:** Ordenar alfabeticamente os caracteres de uma *String*.
- **Como funciona:** O método recebe uma string e a converte internamente para um vetor de caracteres (`char[]`). O algoritmo **Bubble Sort** foi adaptado para realizar a flutuação comparando os valores numéricos (ASCII) dos caracteres. As letras "mais pesadas" (maior valor alfabético) flutuam para o final do vetor através de trocas adjacentes consecutivas.
- **Complexidade de Tempo:** $O(N^2)$

### 🔹 Questão 2: Ordenação Decrescente (Selection Sort)
**Objetivo:** Ordenar um vetor de inteiros em ordem decrescente.
- **Como funciona:** O **Selection Sort** tradicional busca o *menor* elemento e o coloca no início. Nesta implementação, a lógica foi invertida: a cada iteração do laço externo, o algoritmo busca o **maior elemento** na sublista não ordenada e o traz para a posição atual inicial. O vetor vai sendo ordenado do maior para o menor.
- **Complexidade de Tempo:** $O(N^2)$ (constante em todos os casos).

### 🔹 Questão 3: Simulação Parcial com $k$ Trocas (Selection Sort)
**Objetivo:** Mostrar o estado de um vetor após exatas $k$ iterações de troca.
- **Como funciona:** Esta solução demonstra passo a passo como o Selection Sort modifica o vetor. O laço externo foi parametrizado para interromper a execução assim que o limite de $k$ iterações (trocas da posição global) for atingido. Retorna a "fotografia" do estado do vetor naquele momento exato.

### 🔹 Questão 4: Contagem de Deslocamentos (Insertion Sort)
**Objetivo:** Mensurar o grau de desordem inicial do vetor.
- **Como funciona:** O **Insertion Sort** insere elementos na sublista ordenada empurrando (fazendo um *shift*) os valores maiores para a direita. Foi adicionada uma variável contadora estritamente dentro do laço `while`. Essa variável registra precisamente quantas operações de **deslocamento de cópia** (`array[j + 1] = array[j]`) foram realizadas no total.
- **Complexidade de Tempo:** Melhor caso $O(N)$, Pior caso $O(N^2)$.

### 🔹 Questão 5: Sublista Ordenada no Final (Insertion Sort Invertido)
**Objetivo:** Construir a porção ordenada do vetor do final para o início, resultando em uma ordenação decrescente.
- **Como funciona:** Em vez de começar no índice `1` e expandir para a direita, o laço principal inicia no penúltimo elemento (`N - 2`) e itera em direção ao índice `0`. A sublista ordenada vai se acumulando no final do array. Os elementos menores são "puxados" para a direita, garantindo a ordenação decrescente no final do processo.

---

## 🛠️ Como Executar

### Pré-requisitos
- [Java JDK 11+](https://www.oracle.com/java/technologies/downloads/) instalado na máquina.

### Passos para compilação e execução:

1. Clone este repositório (ou extraia a pasta ZIP correspondente):
   ```bash
   git clone <url-do-repositorio>
   ```
2. Acesse o diretório onde se encontra o arquivo principal (ex: `Main.java`):
   ```bash
   cd Estrutura2_atv1/
   ```
3. Compile o código:
   ```bash
   javac Main.java
   ```
4. Execute o programa:
   ```bash
   java Main
   ```

*(Nota: Caso os métodos estejam separados em classes distintas de acordo com a questão, adapte o comando de execução para a classe que contém o método `main`.)*

---

<p align="center">
  <i>"Talk is cheap. Show me the code." – Linus Torvalds</i>
</p>
