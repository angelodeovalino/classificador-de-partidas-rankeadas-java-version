# Classificador de Partidas Rankeadas — Java Version

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![CLI](https://img.shields.io/badge/Interface-CLI-181717?style=for-the-badge)

Aplicação de linha de comando (CLI) desenvolvida em **Java** que calcula o saldo de vitórias de um jogador e classifica seu nível (elo) com base em uma tabela de pontuação.

Este projeto é uma reimplementação em Java do desafio **Calculadora de Partidas Rankeadas** (DIO), criado com o objetivo de praticar a tipagem estática da linguagem, entrada de dados via console, métodos estáticos, arrays e estruturas de repetição.

---

## ⚙️ Funcionalidades

- Leitura interativa de **vitórias** e **derrotas** pelo terminal usando `Scanner`.
- Cálculo do saldo de partidas (`vitórias - derrotas`) encapsulado em um método dedicado (`rank`).
- Classificação dinâmica do elo percorrendo arrays paralelos (`levels` e `levelsName`) com laço `for` (`levelDefine`).
- Saída formatada com `System.out.printf`.

---

## 🏆 Regras de Classificação

| Saldo de Vitórias | Nível (Elo) |
| :--- | :--- |
| Até `10` | **Iron** |
| De `11` a `20` | **Bronze** |
| De `21` a `50` | **Silver** |
| De `51` a `80` | **Gold** |
| De `81` a `90` | **Diamond** |
| De `91` a `100` | **Legendary** |
| Acima de `100` | **Immortal** |

---

## 🛠️ Conceitos Praticados

- Tipos primitivos (`int`) e `String`
- Inferência de tipo local (`var`) vs. tipagem explícita
- Arrays de tamanho fixo (`int[]` e `String[]`)
- Estruturas de repetição (`for`) e condicionais (`if`)
- Métodos estáticos com parâmetros e retorno tipado
- Entrada e saída formatada no terminal (`Scanner` e `printf`)