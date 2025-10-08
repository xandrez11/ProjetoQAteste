package br.com.matheusQA;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Calculadora calc = new Calculadora();
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== CALCULADORA AVANÇADA ===");
            System.out.println("1 - Somar");
            System.out.println("2 - Subtrair");
            System.out.println("3 - Multiplicar");
            System.out.println("4 - Dividir");
            System.out.println("5 - Potência");
            System.out.println("6 - Raiz quadrada");
            System.out.println("7 - Porcentagem");
            System.out.println("8 - Média");
            System.out.println("9 - Fatorial");
            System.out.println("10 - Inverso");
            System.out.println("11 - Valor absoluto");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            try {
                switch (opcao) {
                    case 1 -> {
                        System.out.print("A: ");
                        double a = sc.nextDouble();
                        System.out.print("B: ");
                        double b = sc.nextDouble();
                        System.out.println("Resultado: " + calc.somar(a, b));
                    }
                    case 2 -> {
                        System.out.print("A: ");
                        double a = sc.nextDouble();
                        System.out.print("B: ");
                        double b = sc.nextDouble();
                        System.out.println("Resultado: " + calc.subtrair(a, b));
                    }
                    case 3 -> {
                        System.out.print("A: ");
                        double a = sc.nextDouble();
                        System.out.print("B: ");
                        double b = sc.nextDouble();
                        System.out.println("Resultado: " + calc.multiplicar(a, b));
                    }
                    case 4 -> {
                        System.out.print("A: ");
                        double a = sc.nextDouble();
                        System.out.print("B: ");
                        double b = sc.nextDouble();
                        System.out.println("Resultado: " + calc.dividir(a, b));
                    }
                    case 5 -> {
                        System.out.print("Base: ");
                        double base = sc.nextDouble();
                        System.out.print("Expoente: ");
                        double exp = sc.nextDouble();
                        System.out.println("Resultado: " + calc.potencia(base, exp));
                    }
                    case 6 -> {
                        System.out.print("Valor: ");
                        double val = sc.nextDouble();
                        System.out.println("Resultado: " + calc.raizQuadrada(val));
                    }
                    case 7 -> {
                        System.out.print("Total: ");
                        double total = sc.nextDouble();
                        System.out.print("Percentual: ");
                        double perc = sc.nextDouble();
                        System.out.println("Resultado: " + calc.porcentagem(total, perc));
                    }
                    case 8 -> {
                        System.out.print("Quantos números? ");
                        int qtd = sc.nextInt();
                        double[] valores = new double[qtd];
                        for (int i = 0; i < qtd; i++) {
                            System.out.print("Valor " + (i + 1) + ": ");
                            valores[i] = sc.nextDouble();
                        }
                        System.out.println("Média: " + calc.media(valores));
                    }
                    case 9 -> {
                        System.out.print("Número inteiro: ");
                        int n = sc.nextInt();
                        System.out.println("Fatorial: " + calc.fatorial(n));
                    }
                    case 10 -> {
                        System.out.print("Número: ");
                        double n = sc.nextDouble();
                        System.out.println("Inverso: " + calc.inverso(n));
                    }
                    case 11 -> {
                        System.out.print("Número: ");
                        double n = sc.nextDouble();
                        System.out.println("Valor absoluto: " + calc.absoluto(n));
                    }
                    case 0 -> System.out.println("Saindo...");
                    default -> System.out.println("Opção inválida!");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }

        } while (opcao != 0);

        sc.close();
    }
}
