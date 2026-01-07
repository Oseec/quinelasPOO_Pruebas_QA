/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectoquinielas;

import java.io.Serializable;

/**
 *
 * @author em000
 */
public class Equipo implements Serializable{
 
    private int golesAnotados;
    private int golesRecibidos;
    private String nombre; 
    private int puntaje;
    private int ranking;

    Equipo(String nombre, int puntaje, int ranking){
        this.golesAnotados = 0;
        this.golesRecibidos = 0;
        this.nombre = nombre;
        this.puntaje = puntaje;
        this.ranking = ranking;
    }
    //clona un equipo
    @Override
    public Equipo clone(){
        Equipo e = new Equipo(this.nombre, this.puntaje, this.ranking);
        e.golesAnotados =  this.golesAnotados;
        e.golesRecibidos = this.golesRecibidos;
        return e;
    }
    
    
    int getRanking(){
        return ranking;
    }
    
    String getNombre(){
        return nombre;
    }
    
    int getGolesAnotados(){
        return golesAnotados;
    }
    
    int getGolesRecibidos(){
        return golesRecibidos;
    }
    
    void setGolesAnotados(int goles){
        this.golesAnotados = goles;
    }
    
    void setGolesRecibidos(int goles){
        this.golesRecibidos = goles;
    }
    
    void setPuntaje(int puntaje){
        this.puntaje = puntaje;
    }
    
    public void anadirGolesAnotados(int modificacion){
        this.golesAnotados+= modificacion;
    }
    
    public void anadirGolesRecibidos(int modificacion){
        this.golesRecibidos+= modificacion;
    }
    
    public void anadirPuntajes(double puntaje){
        this.puntaje += puntaje;
    }
    
    public double getPuntaje(){
        return puntaje;
    }
    
    public int getDiferenciaDeGoles(){
        return golesAnotados - golesRecibidos;
    }
    
}

