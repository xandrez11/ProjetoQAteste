package br.com.matheusQA;

public class Calculadora {

    public double somar(double a, double b) {
        return a + b;
    }

    public double subtrair(double a, double b) {
        return a - b;
    }

    public double multiplicar(double a, double b) {
        return a * b;
    }

    public double dividir(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Não é possível dividir por zero.");
        }
        return a / b;
    }

    public double potencia(double base, double expoente) {
        return Math.pow(base, expoente);
    }

    public double raizQuadrada(double valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("Não é possível calcular a raiz quadrada de número negativo.");
        }
        return Math.sqrt(valor);
    }

    public double porcentagem(double total, double percentual) {
        return (total * percentual) / 100.0;
    }

    public double media(double... valores) {
        if (valores.length == 0) {
            throw new IllegalArgumentException("Informe ao menos um valor para calcular a média.");
        }
        double soma = 0;
        for (double v : valores) soma += v;
        return soma / valores.length;
    }

    public long fatorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Não é possível calcular fatorial de número negativo.");
        }
        long resultado = 1;
        for (int i = 2; i <= n; i++) {
            resultado *= i;
        }
        return resultado;
    }

    public double inverso(double x) {
        if (x == 0) {
            throw new IllegalArgumentException("Não existe inverso de zero.");
        }
        return 1 / x;
    }

    public double absoluto(double x) {
        return Math.abs(x);
    }
}
