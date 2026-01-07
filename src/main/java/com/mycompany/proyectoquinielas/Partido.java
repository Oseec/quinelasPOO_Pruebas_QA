/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectoquinielas;

import java.io.Serializable;
import java.util.Random;
import javax.swing.JTextField;

/**
 *
 * @author diego
 */
public class Partido implements Serializable{
    Equipo equipo1;
    Equipo equipo2;
    int marcador1;
    int marcador2;
    JTextField txfMarcador1;
    JTextField txfMarcador2;


    public Partido(Equipo equipo1, Equipo equipo2) {
        this.equipo1 = equipo1;
        this.equipo2 = equipo2;
        this.marcador1 = -1;
        this.marcador2 = -1;
        this.txfMarcador1 = new JTextField("NULL");
        this.txfMarcador2  = new JTextField("NULL");

        
    }

    public void setTxfMarcador1(JTextField txfMarcador1) {
        this.txfMarcador1 = txfMarcador1;
    }

    public void setTxfMarcador2(JTextField txfMarcador2) {
        this.txfMarcador2 = txfMarcador2;
    }

    public void setMarcador1(int marcador1) {
        this.marcador1 = marcador1;
    }

    public void setMarcador2(int marcador2) {
        this.marcador2 = marcador2;
    }

    public int getMarcador1() {
        return marcador1;
    }

    public int getMarcador2() {
        return marcador2;
    }
    
    
    //genera un marcador bajo una heuristica muy basica
    public int generarMarcadorBasico(){
        int rangoGolesEquipo = ((new Random()).nextInt(0, 101 ));
        int resultado; 
        if(rangoGolesEquipo > 95)
            resultado = ((new Random()).nextInt(5,9));
         else{
            if(rangoGolesEquipo > 80)
                resultado =((new Random()).nextInt(3,5));
            else{
                resultado =((new Random()).nextInt(0,2));
            }
        }
       return resultado; 
    }
    
    //retorna un valor entero representativo del resultado de un partido;
   public int determinarGanadorBasico(){     
        int marcadorEquipo1 = this.marcador1;
        int marcadorEquipo2 = this.marcador2;
        if(marcadorEquipo1 > marcadorEquipo2){
            return 1;
        }
        else{ 
            if(marcadorEquipo1 < marcadorEquipo2){
                return 2;
            }
            return 3;
        }
    }
   
    //retorna un valor entero representativo del resultado de un partido;
    public int determinarGanador(){
        int puntajeEquipo1 = ((new Random()).nextInt(equipo1.getRanking()));
        int puntajeEquipo2 = ((new Random()).nextInt(equipo2.getRanking()));
        if(puntajeEquipo1 > puntajeEquipo2)
                return 1;
        else{
            if (puntajeEquipo1 < puntajeEquipo2)
                return 2;
            else
                return 0;  
        }
                
    }
    
    
    //determina un ganador absoluto en las fases finales, eliminando las posibilidades de empate
    public int determinarGanadorFasesFinales(){
        int marcadorEquipo1 = this.marcador1;
        int marcadorEquipo2 = this.marcador2;
        if(marcadorEquipo1 > marcadorEquipo2){
            return 1;
        }
        else{ 
            if(marcadorEquipo1 < marcadorEquipo2){
                return 2;
            }
            else{
                int penal = penales();
                if(penal == 1)
                    return 1;
                return 2;
            }       
        }
    }
    //genera un ganador absoluto entre dos equipos
    public int penales(){
        int marcadorEquipo1 = new Random().nextInt(equipo1.getRanking());
        int marcadorEquipo2 = new Random().nextInt(equipo2.getRanking());
        if(marcadorEquipo1 > marcadorEquipo2){
            return 1;
        }
        return 2;
    }
    
    //heuristica para generar partidos con empates
    public boolean generarPartidoConEmpates(Partido partidoAdmin, String username){
        if(username.contains("admin") || partidoAdmin.marcador1 == -1 && partidoAdmin.marcador2 == -1){
            marcador1 = marcador2 = -1;
            int ganador = determinarGanador();
            if (ganador == 1){
                while(marcador1<=marcador2) {
                    setMarcador1(generarMarcadorBasico());
                    setMarcador2(generarMarcadorBasico());
                }
            }
            if (ganador == 2){
                while(marcador1>= marcador2 ){
                    setMarcador1(generarMarcadorBasico());
                    setMarcador2(generarMarcadorBasico());
                }
            }
            if(ganador == 0){
                while(marcador1!=marcador2 && marcador1!=-1){
                    setMarcador1(generarMarcadorBasico());
                    marcador1 = marcador2;
                }
            }
            txfMarcador1.setText(marcador1+"");
            txfMarcador2.setText(marcador2+"");
            return true;
        }
        return false;       
    }
    
    
    //heuristica para generar partidos sin empates
    public void generarPartidoSinEmpates(Partido partidoAdmin, String username){
        if(generarPartidoConEmpates(partidoAdmin, username)){
            if(marcador1==marcador2){
                int ganador = penales();
                if(ganador == 1){
                    marcador1 += (new Random()).nextInt(0,2);
                }else{
                    marcador2 += (new Random()).nextInt(0,2);
                }
            } 
        }
    }
        
    public  Equipo getEquipo1(){
       return equipo1;
   }
   
    public  Equipo getEquipo2(){
       return equipo2;
   }    
    
    
  //determina un ganador de las fases finales, lo retorna
  public Equipo determinarGanadorFinales(){
        int marcadorEquipo1 = this.marcador1;
        int marcadorEquipo2 = this.marcador2;
        if(marcadorEquipo1 > marcadorEquipo2){
            return equipo1;
        }
       return equipo2;    
    }
  
  @Override
  public String toString(){
      if(equipo1!=equipo2)
        return "Equipo: " + equipo1.getNombre() +": " + marcador1 + "\tEquipo " + equipo2.getNombre() +": " + marcador2;
      return "No se ha registrado resultado del partido";
 }
  
  //guarda los puntajes de los quipos con respecto a sus resultados
   public void guardarPuntajes(){                                 //compara marcadores, si uno gana anade 3 puntos, si empatan 1, si pierde 0
       if (marcador1>marcador2){
               equipo2.anadirPuntajes(0.0);
               equipo1.anadirPuntajes(3.0);}
           else{
               if(marcador1<marcador2){
                   equipo1.anadirPuntajes(0.0);
                   equipo2.anadirPuntajes(3.0);
               }else{
                   equipo1.anadirPuntajes(1.0);
                   equipo2.anadirPuntajes(1.0);
                 }
           }
   }
    
   //restablece las estadisticas de un equipo
   public void reestablecerEstadisticas(){              //resetea todas los puntajes de los equipos involucrados en el partido
           equipo1.setGolesAnotados(0);
           equipo1.setGolesRecibidos(0);
           equipo2.setGolesAnotados(0);
           equipo2.setGolesRecibidos(0); 
           equipo1.setPuntaje(0);
           equipo2.setPuntaje(0);
   }
   
   //genera estadisticas completas para un equipo
   public void generarEstadisticasEquipos(){         //actualiza las estadisticas de los equipos involucrados en el partido
           equipo1.anadirGolesAnotados(marcador1);
           equipo1.anadirGolesRecibidos(marcador2);
           equipo2.anadirGolesAnotados(marcador2);
           equipo2.anadirGolesRecibidos(marcador1);  
           guardarPuntajes();
           
   }

    //retorna si un equipo esta en un partido
    boolean esta(Equipo equipo) {
        if(equipo1 == equipo || equipo2 == equipo)
            return true;
        return false;
    }
   
}
