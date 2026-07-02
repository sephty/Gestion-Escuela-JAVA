/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.clases;

/**
 *
 * @author garci
 */
public class Boletin {
    
    private double nota1;
    private double nota2;
    private double notaFinal;

    public Boletin(double pNota1, double pNota2) {
        nota1 = pNota1;
        nota2 = pNota2;
        calcularPromedio();
    }
    
    private void calcularPromedio(){
        notaFinal = (nota1 + nota2) / 2;
    }
    
    public void actualizarNotas(double pNota1, double pNota2) {
        this.nota1 = pNota1;
        this.nota2 = pNota2;
        calcularPromedio();
    }

    public double getNota1() {
        return nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public double getNotaFinal() {
        return notaFinal;
    }
    
    
    
}
