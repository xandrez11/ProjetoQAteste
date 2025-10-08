package br.com.matheusQA;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraTest {

    Calculadora calc = new Calculadora();

    @Test
    void testSoma() {
        assertEquals(5, calc.somar(2, 3));
    }

    @Test
    void testSubtracao() {
        assertEquals(1, calc.subtrair(3, 2));
    }

    @Test
    void testMultiplicacao() {
        assertEquals(6, calc.multiplicar(2, 3));
    }

    @Test
    void testDivisao() {
        assertEquals(2, calc.dividir(6, 3));
    }

    @Test
    void testPotencia() {
        assertEquals(8, calc.potencia(2, 3));
    }

    @Test
    void testRaizQuadrada() {
        assertEquals(3, calc.raizQuadrada(9));
    }

    @Test
    void testPorcentagem() {
        assertEquals(20, calc.porcentagem(200, 10));
    }

    @Test
    void testMedia() {
        assertEquals(5, calc.media(4, 5, 6));
    }

    @Test
    void testFatorial() {
        assertEquals(120, calc.fatorial(5));
    }

    @Test
    void testInverso() {
        assertEquals(0.5, calc.inverso(2));
    }

    @Test
    void testAbsoluto() {
        assertEquals(5, calc.absoluto(-5));
    }
}
