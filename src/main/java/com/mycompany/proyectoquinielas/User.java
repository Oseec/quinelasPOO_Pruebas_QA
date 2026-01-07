/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectoquinielas;

import java.io.Serializable;

/**
 *
 * @author USUARIO
 */
public class User implements Serializable{
    private String ID;
    private String name;
    private String password;
    private Mundial mundial;
    private int puntaje[];
    private int puntajeTotal;
    
 
    
    
    public User(String ID, String name, String password, int puntajeTotal){
        this.ID = ID;
        this.name = name;
        this.password = password; 
        this.mundial = new Mundial();
        this.puntaje = new int[64];
        this.puntajeTotal = 0;
         
    }  

    @Override
    public String toString() {
        return "User: \t" + ID + "\t" + puntajeTotal + " \t pts";
    }
    
    //clona un usuario
    @Override
    public User clone(){
        User usuario = new User(this.ID, this.name, this.password, this.puntajeTotal);
        usuario.mundial = this.mundial;
        usuario.puntaje = this.puntaje;
        return usuario;
    }
   
    //setters & getters

    public void setID(String ID) {
        this.ID = ID;
    }

    public void setNombre(String name) {
        this.name = name;
    }

    public void setContraseña(String password) {
        this.password = password;
    }

    public String getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public Mundial getMundial() {
        return mundial;
    }

    public void setMundial(Mundial mundial) {
        this.mundial = mundial;
    }
    
    public void setPuntajeTotal(){
        for (int i = 0; i < puntaje.length; i++) {
            puntajeTotal += puntaje[i];  
        }

    }
    public void setPuntaje(int[] puntaje) {
        this.puntaje = puntaje;
    }
    
    public int[] getPuntaje() {
        return puntaje;
    }

    public int getPuntajeTotal() {
        return puntajeTotal;
    }

    public void setPuntajeTotal(int puntajeTotal) {
        this.puntajeTotal = puntajeTotal;
    }
    
      public void imprimirPuntaje(){
          for (int i : puntaje) {
              System.out.println(i);    
          }
    
    }
}
