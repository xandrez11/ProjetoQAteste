# 🧮 Projeto QAteste — Calculadora em Java

Este projeto é uma **calculadora de console** desenvolvida em **Java 17** utilizando **Maven** e **JUnit 5**.  
A aplicação permite realizar operações matemáticas básicas e avançadas, com tratamento de erros e cobertura de testes unitários para validar as regras de negócio.

---

## ⚙️ Funcionalidades

A calculadora executa as seguintes operações:

- Soma
- Subtração
- Multiplicação
- Divisão (com validação de divisão por zero)
- Potência
- Raiz quadrada
- Porcentagem
- Média (de dois ou mais valores)
- Fatorial
- Inverso (`1/x`)
- Valor absoluto (`|x|`)

---

## 🧠 Regras de Negócio

- **Divisão:** não permite dividir por zero.
- **Raiz quadrada:** não aceita números negativos.
- **Fatorial:** apenas números inteiros e não negativos.
- **Inverso:** não permite calcular o inverso de zero.
- **Média:** requer ao menos um valor válido.
- Todas as exceções lançam mensagens descritivas para o usuário.

---

## 🧪 Regras de Negócio Testadas

Os testes unitários (`CalculadoraTest.java`) garantem a conformidade entre as regras de negócio e as funcionalidades implementadas.

| Regra / Funcionalidade               | Método testado em `CalculadoraTest` | Validação esperada |
|-------------------------------------|-------------------------------------|--------------------|
| Soma                                | `testSoma()`                        | 2 + 3 = 5          |
| Subtração                           | `testSubtracao()`                   | 3 - 2 = 1          |
| Multiplicação                       | `testMultiplicacao()`               | 2 * 3 = 6          |
| Divisão                             | `testDivisao()`                     | 6 / 3 = 2 (sem divisão por zero) |
| Potência                            | `testPotencia()`                    | 2³ = 8             |
| Raiz quadrada                       | `testRaizQuadrada()`                | √9 = 3             |
| Porcentagem                         | `testPorcentagem()`                 | 10% de 200 = 20    |
| Média                               | `testMedia()`                       | Média de (4,5,6) = 5 |
| Fatorial                            | `testFatorial()`                    | 5! = 120           |
| Inverso                             | `testInverso()`                     | 1/2 = 0.5          |
| Valor absoluto                      | `testAbsoluto()`                    | |-5| = 5           |

✅ Todos os testes foram implementados com **JUnit 5** e devem retornar sucesso (`BUILD SUCCESS`) quando executados via Maven.

---
## Execute os testes automatizados com:

⚙️ mvn teste

👨‍💻 José Matheus Pereira dos Prazeres



