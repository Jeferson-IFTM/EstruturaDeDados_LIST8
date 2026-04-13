# 🎵 Music Playlist TAD - Java

Este repositório contém a implementação completa de um **Tipo Abstrato de Dados (TAD)** para gerenciamento de uma Playlist Musical, desenvolvido para a disciplina de Estrutura de Dados.

## 🚀 Sobre o Projeto

A aplicação utiliza uma **lista sequencial (array estático)** para armazenar IDs de músicas (tipo `int`). O foco principal é a manipulação direta de índices e a garantia de que a lista permaneça compactada através de operações de deslocamento (*shift*).

### Funcionalidades Principais:
* **Inserção Adaptativa:** Adição no início (Ouvir Agora), no final da fila, em posições específicas ou de forma ordenada por ID.
* **Remoção com Shift:** Remoção de faixas garantindo que não fiquem "buracos" no array.
* **Busca e Acesso:** Localização de faixas por ID e acesso direto via índice.
* **Estado do Sistema:** Verificação de capacidade máxima e total de músicas inseridas.

---

## 🛠️ Tecnologias e Conceitos

* **Linguagem:** Java 17+
* **Estrutura de Dados:** Lista Sequencial (Vetor)
* **Conceitos:** Interfaces, Encapsulamento, Deslocamento de Memória e Complexidade de Algoritmos.

---

## 📂 Estrutura do Código

1.  **`PlaylistTAD.java`**: Interface que define o contrato com os 15 métodos de manipulação.
2.  **`Playlist.java`**: Implementação concreta com lógica de deslocamento de elementos.
3.  **`Main.java`**: Interface de usuário via console para testes em tempo real.

---

## 📺 Demonstração e Explicação

Assista ao vídeo explicativo (máximo 5 min) detalhando a lógica de *shift* e a análise de complexidade:

👉 **[Link para o Vídeo no YouTube]** *(Substitua pelo seu link)*

---

## 📈 Análise de Complexidade das Operações

| Operação | Complexidade | Justificativa |
| :--- | :--- | :--- |
| **addLast / removeLast** | $O(1)$ | Acesso direto ao final da lista via contador. |
| **addFirst / removeFirst** | $O(n)$ | Exige o deslocamento de todos os elementos existentes. |
| **insertAt / removeAt** | $O(n)$ | Deslocamento proporcional à posição escolhida. |
| **find (Busca)** | $O(n)$ | Varredura linear até encontrar o ID solicitado. |
| **get / set** | $O(1)$ | Acesso direto ao endereço de memória do array. |

---

## 📝 Exemplo de Log de Execução

```text
--- SPOTIFY CONSOLE ---
[+] Música 101 adicionada ao final da fila.
[+] Música 102 adicionada ao final da fila.
[+] Música 100 definida como 'Ouvir Agora'.

--- SUA PLAYLIST ---
[ ID:100 ID:101 ID:102 ]
--------------------

[-] Faixa 100 removida do início. (Elementos movidos para a esquerda)
