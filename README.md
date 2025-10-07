# ☕ Atividade de Programação em Java

Repositório com os exercícios práticos da disciplina de **Programação em Java**, desenvolvidos para praticar entrada de dados, estruturas de decisão, laços e manipulação básica de variáveis.

Cada tarefa foi implementada em uma classe separada, seguindo os requisitos do enunciado.

---

## 🧩 Sumário
1. [Calculadora de Desconto](#-calculadora-de-desconto)
2. [Calculadora de ITBI](#-calculadora-de-itbi)
3. [Sistema de Avaliação](#-sistema-de-avaliação)
4. [Calculadora de Aposentadoria](#-calculadora-de-aposentadoria)
5. [Circuito de Resistências](#-circuito-de-resistências)
6. [Sistema de Login](#-sistema-de-login)
7. [Gerador de Tabuada](#-gerador-de-tabuada)
8. [Como Executar os Programas](#-como-executar-os-programas)
9. [Autor](#-autor)

---

## 🧮 Calculadora de Desconto
📂 **Arquivo:** `CalculadoraDeDesconto.java`  
🧠 **Descrição:**  
Recebe o valor de um produto e a porcentagem de desconto, calcula o valor descontado e o preço final.  

🧾 **Entrada:**  
- Valor do produto  
- Percentual de desconto  

💡 **Saída:**  
- Valor do desconto  
- Preço final do produto  

---

## 🏠 Calculadora de ITBI
📂 **Arquivo:** `CalculadoraITBI.java`  
💰 **Descrição:**  
Recebe o valor de transação e o valor venal de um imóvel, e calcula o ITBI com base no maior deles.  

🧾 **Entrada:**  
- Valor de transação  
- Valor venal  
- Percentual de ITBI  

💡 **Saída:**  
- Valor total do imposto ITBI  

🧰 **Ferramentas:** `JOptionPane`

---

## 🧑‍🎓 Sistema de Avaliação
📂 **Arquivo:** `SistemaDeAvaliacao.java`  
📊 **Descrição:**  
Recebe notas de duas provas e um trabalho, calcula a média e informa se o aluno foi **aprovado (≥ 6)** ou **reprovado**.  

🧾 **Entrada:**  
- Nota da prova 1  
- Nota da prova 2  
- Nota do trabalho  

💡 **Saída:**  
- Média final  
- Situação (Aprovado/Reprovado)  

---

## 👴 Calculadora de Aposentadoria
📂 **Arquivo:** `CalculadoraDeAposentadoria.java`  
⚖️ **Descrição:**  
Recebe idade, sexo e anos de contribuição. Verifica se o usuário já pode se aposentar ou quantos anos faltam.  

🧾 **Regras:**  
- **Homens:** 65 anos de idade ou 35 anos de contribuição  
- **Mulheres:** 62 anos de idade ou 30 anos de contribuição  

💡 **Saída:**  
- Mensagem informando se pode se aposentar ou quantos anos faltam  

---

## ⚡ Circuito de Resistências
📂 **Arquivo:** `CircuitoDeResistencias.java`  
🔌 **Descrição:**  
Recebe quatro resistências ligadas em série e calcula:  
- resistência equivalente,  
- maior resistência,  
- menor resistência.  

💡 **Saída:**  
Valores calculados em ohms (Ω).  

---

## 🔐 Sistema de Login
📂 **Arquivo:** `SistemaDeLogin.java`  
🧠 **Descrição:**  
Simula um sistema de login com usuário e senha fixos (`java8`).  
O usuário tem **3 tentativas** antes do bloqueio.  

💡 **Saída:**  
Mensagens de sucesso, erro e bloqueio conforme as tentativas.  

---

## 🔢 Gerador de Tabuada
📂 **Arquivo:** `GeradorDeTabuada.java`  
📈 **Descrição:**  
Gera a tabuada de um número informado pelo usuário (de 1 a 10).  

💡 **Saída:**  
Tabuada formatada no console.  

---

## 🖥️ Como Executar os Programas

1. Abra o terminal na pasta `src` do projeto.  
2. Compile o programa desejado:
   ```bash
   javac NomeDoArquivo.java