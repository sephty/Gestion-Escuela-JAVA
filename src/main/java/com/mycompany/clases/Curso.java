/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clases;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author garci
 */
public class Curso {
    private String nombre;
    private Profesor profesor;
    private List<Estudiante> estudiantes = new ArrayList<>();

    public Curso(String pNombre) {
        nombre = pNombre;
    }
    
    public void asignarProfesor(Profesor pProfesor){
        if (pProfesor == null) {
            System.out.println("No se puede asignar un profesor nulo.");
            return;
        }
        profesor = pProfesor;
        
    }
   
    public void agregarEstudiante(Estudiante pEstudiante){
        estudiantes.add(pEstudiante);
    }
    
    public void eliminarEstudiante(Estudiante pEstudiante){
        estudiantes.remove(pEstudiante);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public Profesor getProfesor(){
        if (profesor == null) {
            System.out.println("Este curso aún no tiene profesor asignado.");
        }
        return profesor;
    }
    
    public List<Estudiante> getEstudiantes(){
        return estudiantes;
    }
    
    public double calcularPromedioGeneral(){
        if (estudiantes.isEmpty()) {
            return 0;
        }
        
        double NotaGeneral = 0;
        
        for (Estudiante e :estudiantes){
            NotaGeneral += e.obtenerNotaFinal();
        }
       
        
        return NotaGeneral / estudiantes.size();
        
    }
}