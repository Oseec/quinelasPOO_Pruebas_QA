/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectoquinielas;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

 

/**
 *
 * @author USUARIO
 */
public class Grupo implements Serializable {
    private Partido[] partidos;
    private ArrayList<Equipo> grupoA;
    private ArrayList<Equipo> grupoB;
    private ArrayList<Equipo> grupoC;
    private ArrayList<Equipo> grupoD;
    private ArrayList<Equipo> grupoE;
    private ArrayList<Equipo> grupoF;
    private ArrayList<Equipo> grupoG;
    private ArrayList<Equipo> grupoH;
    private ArrayList<Equipo> clasificadosGrupoA;
    private ArrayList<Equipo> clasificadosGrupoB;
    private ArrayList<Equipo> clasificadosGrupoC;
    private ArrayList<Equipo> clasificadosGrupoD;
    private ArrayList<Equipo> clasificadosGrupoE;
    private ArrayList<Equipo> clasificadosGrupoF;
    private ArrayList<Equipo> clasificadosGrupoG;
    private ArrayList<Equipo> clasificadosGrupoH;
    
    Grupo(){
        
         this.grupoA = new ArrayList<Equipo>();
         this.grupoB = new ArrayList<Equipo>();
         this.grupoC = new ArrayList<Equipo>();
         this.grupoD = new ArrayList<Equipo>();
         this.grupoE = new ArrayList<Equipo>();
         this.grupoF = new ArrayList<Equipo>();
         this.grupoG = new ArrayList<Equipo>();
         this.grupoH = new ArrayList<Equipo>();
         this.clasificadosGrupoA = new ArrayList<Equipo>();
         this.clasificadosGrupoB = new ArrayList<Equipo>();
         this.clasificadosGrupoC = new ArrayList<Equipo>();
         this.clasificadosGrupoD = new ArrayList<Equipo>();
         this.clasificadosGrupoE = new ArrayList<Equipo>();
         this.clasificadosGrupoF = new ArrayList<Equipo>();
         this.clasificadosGrupoG = new ArrayList<Equipo>();
         this.clasificadosGrupoH = new ArrayList<Equipo>();
    }
    
    
    
    
    //clona un grupo
    public ArrayList<Equipo> clonar(ArrayList<Equipo> grupo){
        ArrayList<Equipo> clonado = new ArrayList<Equipo>();
        for(Equipo equipo: grupo){
            clonado.add(equipo.clone());
        }
        return clonado;
    }
    
    //anade los grupos a la fase correspondiente
    public void anadir(ArrayList<Equipo> grupo, Equipo equipo1, Equipo equipo2, Equipo equipo3, Equipo equipo4){
        grupo.add(equipo1);
        grupo.add(equipo2);
        grupo.add(equipo3);
        grupo.add(equipo4);
    }
    
   
    
    //combina dos arrays 
    public ArrayList<Equipo> combinar(ArrayList<Equipo> array1, ArrayList<Equipo> array2){
        for(Equipo equipo: array2){
            array1.add(equipo);
        }
        return array1;
    }
    
    //obtiene entre los equipos de un grupo el mayor puntaje
    public double obtenerMayorPuntaje(ArrayList<Equipo> grupo){
        double mayor = grupo.get(0).getPuntaje();
        for(Equipo equipo: grupo){
            if (equipo.getPuntaje() > mayor){
                mayor = equipo.getPuntaje();
            }
        }
        return mayor;
    }
    //obtiene entre los equipos de un grupo el menor puntaje
    public double obtenerMenorPuntaje(ArrayList<Equipo> grupo){
        double menor = grupo.get(0).getPuntaje();
        for(Equipo equipo: grupo){
            if (equipo.getPuntaje() < menor){
                menor = equipo.getPuntaje();
            }
        }
        return menor;
    }
    
    //busca un equipo por su puntjae
    public Equipo buscarPorPuntaje(ArrayList<Equipo> grupo, double puntaje){   
        for(Equipo equipo: grupo){
            if (equipo.getPuntaje() == puntaje){
                return equipo;
            }
        }
        return null;
    }
    
    //retorna true si el puntaje esta mas de 1 vez en el grupo
    public boolean estaRepetidoPuntaje(ArrayList<Equipo> grupo, Equipo comparado){
        int contador = 0;
        for (Equipo equipo:grupo){
            if(comparado.getPuntaje() == equipo.getPuntaje()){
                contador++;
            }
        }
        return contador > 1;
    }
    //obtiene un array con los equipos que tengan puntajes repetidos
    public ArrayList<Equipo> obtenerRepetidosPuntos(ArrayList<Equipo> grupo){
        ArrayList<Equipo> repetidos = new ArrayList<Equipo>();
        for(Equipo equipo: grupo){
            if(estaRepetidoPuntaje(grupo,equipo)){
                repetidos.add(equipo);
            }  
        }
        return repetidos;  
    }
    
    //obtiene los equipos que tengan puntajes unicos
    public ArrayList<Equipo> obtenerUnicosPuntos(ArrayList<Equipo> grupo){
        ArrayList<Equipo> unicos = new ArrayList<Equipo>();
        for(Equipo equipo: grupo){
            if(!estaRepetidoPuntaje(grupo,equipo))
                unicos.add(equipo);
        }   
        return unicos;
    }
    
    //clasifica a los equipos de un grupo por sus puntajes, si obtiene mas de 2 clasificados entonces clasifica por otros criterios 
    //revisa el tamano del array resultado(que contiene los clasificados confirmados) para el resto de procedimientos
    public ArrayList<Equipo> clasificarPorPuntos(ArrayList<Equipo> grupo){
        ArrayList<Equipo> grupoCopia = clonar(grupo);
        ArrayList<Equipo> clasificados = new ArrayList<Equipo>();
        while(grupoCopia.size() != 0){
            double puntaje = obtenerMayorPuntaje(grupoCopia);
            Equipo buscado = buscarPorPuntaje(grupoCopia, puntaje);
            if(clasificados.size()>= 2 && obtenerMenorPuntaje(clasificados) >  buscado.getPuntaje()){
                grupoCopia.remove(buscado);
                continue;
            }
        clasificados.add(buscado);
        grupoCopia.remove(buscado);   
        }
        ArrayList<Equipo> unicos = obtenerUnicosPuntos(clasificados);
        ArrayList<Equipo> empates = obtenerRepetidosPuntos(clasificados);  
        if(obtenerUnicosPuntos(clasificados).size() == 2){
            return odenarGrupoPorPuntos(clasificados);
        }      
        return combinar(unicos, clasificarPorDiferencia(empates, unicos.size()));
    }
    
    
    //ordenar los clasificados si se clasificaron dos por el mismo criterio
    public ArrayList<Equipo> odenarGrupoPorPuntos(ArrayList<Equipo> grupo){
        if(grupo.get(0).getPuntaje()<grupo.get(1).getPuntaje()){
            Equipo temp = grupo.get(0).clone();
            grupo.set(0, grupo.get(1));
            grupo.set(1, temp);
        }
        return grupo;
    }   
            
    
    /////////////////////////////////
    
    
    //obtiene la diferencia de goles positva mayor entre los equipos de un grupo
    
    public int obtenerMayorDiferenciaPositiva(ArrayList<Equipo> grupo){
        int mayor = grupo.get(0).getDiferenciaDeGoles();
        for(Equipo equipo: grupo){
            if (equipo.getDiferenciaDeGoles() > mayor){
                mayor = equipo.getDiferenciaDeGoles();
            }
        }
        return mayor;
    }
    
    
    //obtiene la diferencia de goles positva menor entre los equipos de un grupo
    public int obtenerMenorDiferenciaPositiva(ArrayList<Equipo> grupo){
        int mayor = grupo.get(0).getDiferenciaDeGoles();
        for(Equipo equipo: grupo){
            if (equipo.getDiferenciaDeGoles() < mayor){
                mayor = equipo.getDiferenciaDeGoles();
            }
        }
        return mayor;
    }
    
    
    //busca a un equipo por su diferencia de goles
    public Equipo buscarPorDiferenciaDeGoles(ArrayList<Equipo> grupo, int diferenciaDeGoles){   
        for(Equipo equipo: grupo){
            if (equipo.getDiferenciaDeGoles() == diferenciaDeGoles){
                return equipo;
            }
        }
        return null;
    }
    //clasifica a los equipos de un grupo por sus diferencia de goles, si obtiene mas de 2 clasificados entonces clasifica por otros criterios 
    public ArrayList<Equipo> clasificarPorDiferencia(ArrayList<Equipo> grupo, int size){
        ArrayList<Equipo> clasificados = new ArrayList<Equipo>();
        while(grupo.size() != 0){
            int getDiferenciaDeGoles = obtenerMayorDiferenciaPositiva(grupo);
            Equipo buscado = buscarPorDiferenciaDeGoles(grupo, getDiferenciaDeGoles);
            if(size == 1){
                if(clasificados.size() >= 1 && obtenerMenorDiferenciaPositiva(clasificados) >  buscado.getDiferenciaDeGoles()){
                    grupo.remove(buscado);
                    continue;
                }
                clasificados.add(buscado);
                grupo.remove(buscado);  
            }else{
                if(clasificados.size() >= 2 && obtenerMenorDiferenciaPositiva(clasificados) >  buscado.getDiferenciaDeGoles()){
                    grupo.remove(buscado);
                    continue;
                }
                clasificados.add(buscado);
                grupo.remove(buscado);  
            }   
        } 
        ArrayList<Equipo> unicos = obtenerUnicosDiferencia(clasificados);
        ArrayList<Equipo> empates = obtenerRepetidosDiferencia(clasificados);
        
        if((size == 1 && clasificados.size() == 1)||(size ==0 && unicos.size() == 2)){
            return odenarGrupoPorDiferencia(clasificados);
        }
        if(size == 1 && clasificados.size() > 1)
            return clasificarPorGoles(clasificados, 1);
       
        return combinar(unicos, clasificarPorGoles(empates, unicos.size()));
    }
    
    
    //ordena los clasificados por diferencia si solo dos equipos fueron clasificados por este estandar y no habian previos calificados;
    public ArrayList<Equipo> odenarGrupoPorDiferencia(ArrayList<Equipo> grupo){
        if(grupo.size() == 2 && grupo.get(0).getDiferenciaDeGoles()<grupo.get(1).getDiferenciaDeGoles()){
            Equipo temp = grupo.get(0).clone();
            grupo.set(0, grupo.get(1));
            grupo.set(1, temp);
        }
        return grupo;
    }   
    
    //retorna verdadero si esta repetido el equipo por su diferencia de goles
    public boolean estaRepetidoDiferencia(ArrayList<Equipo> grupo, Equipo comparado){
        int contador = 0;
        for (Equipo equipo:grupo){
            if(comparado.getDiferenciaDeGoles() == equipo.getDiferenciaDeGoles()){
                contador++;
            }
        }
        return contador > 1;
    }
    
    //obtiene los equipos que tienen diferencia de goles repetidos
    public ArrayList<Equipo> obtenerRepetidosDiferencia(ArrayList<Equipo> grupo){
        ArrayList<Equipo> repetidos = new ArrayList<Equipo>();
        for(Equipo equipo: grupo){
            if(estaRepetidoDiferencia(grupo,equipo)){
                repetidos.add(equipo);
            }  
        }
        return repetidos;  
    }
    //obtiene los equipos que tengan diferencia de goles unicos  
    public ArrayList<Equipo> obtenerUnicosDiferencia(ArrayList<Equipo> grupo){
        ArrayList<Equipo> unicos = new ArrayList<Equipo>();
        for(Equipo equipo: grupo){
            if(estaRepetidoDiferencia(grupo,equipo)==false)
                unicos.add(equipo);
        }   
        return unicos;
    }
        
  
    public int obtenerMayorGoles(ArrayList<Equipo> grupo){
            int mayor = grupo.get(0).getGolesAnotados();
            for(Equipo equipo: grupo){
                if (equipo.getGolesAnotados() > mayor){
                    mayor = equipo.getGolesAnotados();
                }
            }
            return mayor;
        }
    
    public int obtenerMenorGoles(ArrayList<Equipo> grupo){
        int mayor = grupo.get(0).getGolesAnotados();
        for(Equipo equipo: grupo){
            if (equipo.getGolesAnotados() < mayor){
                mayor = equipo.getGolesAnotados();
            }
        }
        return mayor;
    }
    
    public Equipo buscarPorGoles(ArrayList<Equipo> grupo, int goles){   
        for(Equipo equipo: grupo){
            if (equipo.getGolesAnotados() == goles){
                return equipo;
            }
        }
        return null;
    }
    //clasifica a los equipos de un grupo por sus goles anotados, si obtiene mas de 2 clasificados entonces clasifica por otros criterios 
    public ArrayList<Equipo> clasificarPorGoles(ArrayList<Equipo> grupo, int size){
        ArrayList<Equipo> clasificados = new ArrayList<Equipo>();
        while(grupo.size() != 0){
            int mayorGoles = obtenerMayorGoles(grupo);
            Equipo buscado = buscarPorGoles(grupo, mayorGoles);
            if(size == 1){
                if(clasificados.size() >= 1 && obtenerMenorGoles(clasificados) >  buscado.getGolesAnotados()){
                    grupo.remove(buscado);
                    continue;
                }
                clasificados.add(buscado);
                grupo.remove(buscado);  
            }else{
                if(clasificados.size() >= 2 && obtenerMenorGoles(clasificados) >  buscado.getGolesAnotados()){
                    grupo.remove(buscado);
                    continue;
                }
                clasificados.add(buscado);
                grupo.remove(buscado);  
            }   
        } 
 
        ArrayList<Equipo> unicos = obtenerUnicosGoles(clasificados);
        ArrayList<Equipo> empates = obtenerRepetidosGoles(clasificados);
        if((size == 1 && clasificados.size() == 1)||(size ==0 && unicos.size() == 2)){
            return odenarGrupoPorGoles(clasificados);
        }
        if(size == 1 && clasificados.size() > 1)
            return clasificarPorResultados(clasificados, 1);
        return combinar(unicos, clasificarPorResultados(empates, unicos.size()));
    } 
    
    //ordenar los clasificados si se clasificaron dos por el mismo criterio
    public ArrayList<Equipo> odenarGrupoPorGoles(ArrayList<Equipo> grupo){
        if(grupo.size() == 2 && grupo.get(0).getGolesAnotados()<grupo.get(1).getGolesAnotados()){
            Equipo temp = grupo.get(0).clone();
            grupo.set(0, grupo.get(1));
            grupo.set(1, temp);
        }
        return grupo;
    }   
   
    //retorna true si otro equipo en un array tiene la misma cantidd de goles anotados que el recibido en su entrada
     public boolean estaRepetidoGoles(ArrayList<Equipo> grupo, Equipo comparado){
        int contador = 0;
        for (Equipo equipo:grupo){
            if(comparado.getGolesAnotados() == equipo.getGolesAnotados()){
                contador++;
            }
        }
        return contador > 1;
    }
    //obtiene los equipos de un grupo con la misma cantidad de goles anotafos
    public ArrayList<Equipo> obtenerRepetidosGoles(ArrayList<Equipo> grupo){
        ArrayList<Equipo> repetidos = new ArrayList<Equipo>();
        for(Equipo equipo: grupo){
            if(estaRepetidoGoles(grupo,equipo)){
                repetidos.add(equipo);
            }  
        }
        return repetidos;  
    }
     
    
    //obtiene los equipos de un grupo con una unica cantidad de goles anotados
    public ArrayList<Equipo> obtenerUnicosGoles(ArrayList<Equipo> grupo){
        ArrayList<Equipo> unicos = new ArrayList<Equipo>();
        for(Equipo equipo: grupo){
            if(!estaRepetidoGoles(grupo,equipo))
                unicos.add(equipo);
        }    
        return unicos;
    }
    
    //busca en un array de equipos si un equioi se encuentran
    public boolean esta(ArrayList<Equipo> array, Equipo equipoBuscado){
        for(Equipo equipo: array){
            if (equipo == equipoBuscado)
                return true;   
        }
        return false;
    }
    
    
    //clasifica los grupos por los resultados de los partidos segun los partidos jugados entre ellos
    public ArrayList<Equipo> clasificarPorResultados(ArrayList<Equipo> grupo, int size){
       ArrayList<Equipo> clasificados = new ArrayList<Equipo>();
       ArrayList<Equipo> clonGrupo = clonar(grupo);
       for(Equipo equipo:clonGrupo){
           for(Partido partido: partidos){
               if(partido.esta(equipo) && equipo == partido.getEquipo1())
                   if(esta(clonGrupo, partido.getEquipo2())){
                       if(partido.determinarGanadorFinales()!=null && !esta(clasificados, partido.determinarGanadorFinales()))
                           clasificados.add(equipo);
                       else{
                           if(!esta(clasificados, partido.equipo1) && !esta(clasificados, partido.equipo2))
                                clasificados.add(partido.equipo1);
                                clasificados.add(partido.equipo2);
                           }
                       }
               else{
                    if(partido.esta(equipo) && equipo == partido.getEquipo2()){
                        if(esta(clonGrupo, partido.getEquipo1()))
                           if(partido.determinarGanadorFinales()!=null)
                                clasificados.add(equipo);
                           }
                        else{
                            if(!esta(clasificados, partido.equipo1) && !esta(clasificados, partido.equipo2))
                                clasificados.add(partido.equipo1);
                                clasificados.add(partido.equipo2);
                           }
                        }
                    }   
                clonGrupo.remove(equipo);
        }
        if(size == 1 && clasificados.size()>1)
            return clasificarPorAzar(clasificados, 1);
        if((size == 1 && clasificados.size() == 1)||(size ==0 && clasificados.size() == 2))
             return clasificados;
        return clasificarPorAzar(clasificados, 0);
        
        
    }       
       
        
    
   
    
    //clasifica los grupos restantes por clasificar al azar

   public ArrayList<Equipo> clasificarPorAzar(ArrayList<Equipo> grupo, int size){
       if(size ==1){
           while(grupo.size()!= 1){
               grupo.remove((new Random().nextInt(0,grupo.size())));
           }
       }else{
           while(grupo.size()!= 2){
               grupo.remove((new Random().nextInt(0,grupo.size())));
            }
       }
       return grupo;
   }
   
   
   //llama a los algoritmos de clasificacion para todos los grupos
   
   public void obtenerClasificaciones(){
       this.clasificadosGrupoA = clasificarPorPuntos(grupoA);
       this.clasificadosGrupoB = clasificarPorPuntos(grupoB);
       this.clasificadosGrupoC = clasificarPorPuntos(grupoC);
       this.clasificadosGrupoD = clasificarPorPuntos(grupoD);
       this.clasificadosGrupoE = clasificarPorPuntos(grupoE);
       this.clasificadosGrupoF = clasificarPorPuntos(grupoF);
       this.clasificadosGrupoG = clasificarPorPuntos(grupoG);
       this.clasificadosGrupoH = clasificarPorPuntos(grupoH);     
   }
   
   
        
    
    
    
 //////////////////////////////////////////////////////////////////////////////////////////////////////////////   
    
   
   
//getters y setters
    
    
    
//    public Equipo obtenerPorPuntaje();
    
    public ArrayList<Equipo> getclasificadosGrupoA(){
        return clasificadosGrupoA;
    }
    
    public ArrayList<Equipo> getclasificadosGrupoB(){
        return clasificadosGrupoB;
    }
    
    public ArrayList<Equipo> getclasificadosGrupoC(){
        return clasificadosGrupoC;
    }
    
    public ArrayList<Equipo> getclasificadosGrupoD(){
        return clasificadosGrupoD;
    }
    
    public ArrayList<Equipo> getclasificadosGrupoE(){
        return clasificadosGrupoE;
    }
    
    public ArrayList<Equipo> getclasificadosGrupoF(){
        return clasificadosGrupoF;
    }
    
    public ArrayList<Equipo> getclasificadosGrupoG(){
        return clasificadosGrupoG;
    }
    
    public ArrayList<Equipo> getclasificadosGrupoH(){
        return clasificadosGrupoH;
    }
    
    public ArrayList<Equipo> getGrupoA(){
        return grupoA;
    }
    
    public ArrayList<Equipo> getGrupoB(){
        return grupoB;
    }
    
    public ArrayList<Equipo> getGrupoC(){
        return grupoC;
    }
    
    public ArrayList<Equipo> getGrupoD(){
        return grupoD;
    }
    
    public ArrayList<Equipo> getGrupoE(){
        return grupoE;
    }
    
    public ArrayList<Equipo> getGrupoF(){
        return grupoF;
    }
    
    public ArrayList<Equipo> getGrupoG(){
        return grupoG;
    }
    
    public ArrayList<Equipo> getGrupoH(){
        return grupoH;
    }
    
    //////////////
    
     public void setGrupoA(ArrayList<Equipo> grupo){
        this.grupoA = grupo;
    }
    
    public void setGrupoB(ArrayList<Equipo> grupo){
        this.grupoB = grupo;
    }
    
    public void setGrupoC(ArrayList<Equipo> grupo){
        this.grupoC = grupo;
    }
    
    public void setGrupoD(ArrayList<Equipo> grupo){
        this.grupoD = grupo;
    }
    
    public void setGrupoE(ArrayList<Equipo> grupo){
        this.grupoE = grupo;
    }
    
    public void setGrupoF(ArrayList<Equipo> grupo){
        this.grupoF = grupo;
    }
    
    public void setGrupoG(ArrayList<Equipo> grupo){
        this.grupoG = grupo;
    }
    
    public void setGrupoH(ArrayList<Equipo> grupo){
        this.grupoH = grupo;
    }
    
    public void setPrimeraFase(Partido[] primeraFase){
        this.partidos = primeraFase;
    }
    
}
