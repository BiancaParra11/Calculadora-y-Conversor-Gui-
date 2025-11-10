package com.calculadora;
/**
 *
 * @author Bianca Parra
 */
public class Calculadora {
    private double valor1;
    private double valor2;

    public double getValor1() {
        return valor1;
    }

    public double getValor2() {
        return valor2;
    }

    public void setValor1(int valor1) {
        this.valor1 = valor1;
    }

    public void setValor2(int valor2) {
        this.valor2 = valor2;
    }
    
    public double sumarValores( double valor1, double valor2){
    return valor1+valor2;
    }
    public double restarValores( double valor1, double valor2){
    return valor1-valor2;
    }
    public double multiplicarValores( double valor1, double valor2){
    return valor1*valor2;
    }
    public double dividirValores( double valor1, double valor2){
    return valor1/valor2;
    }
}
