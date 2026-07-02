/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clases;

/**
 *
 * @author garci
 */
public class Estudiante {
    private String nombre;
    private int edad;
    private Boletin boletin;

    public Estudiante (String pNombre, int pEdad, double pNota1, double pNota2){
        nombre = pNombre;
        edad = pEdad;
        boletin = new Boletin(pNota1, pNota2);
        
        
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public Boletin getBoletin() {
        return new Boletin(boletin.getNota1(), boletin.getNota2());
    }
    
    public double obtenerNotaFinal() {
        return boletin.getNotaFinal();
    }
    
    public boolean estaAprobado(double notaMinima){
        
        return boletin.getNotaFinal() >= notaMinima;
    }
}
