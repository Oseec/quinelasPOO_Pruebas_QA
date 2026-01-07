/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectoquinielas;

import java.io.Serializable;
import java.util.Arrays;

/**
 *
 * @author diego
 */
public class Mundial implements Serializable {

 
    public Partido primeraFase[] = new Partido[48];
    public Partido segundaFase[] = new Partido[8];
    public Partido cuartos[] = new Partido[4];
    public Equipo clasificadosACuartos[] = new Equipo[8];
    public Partido semifinales[] = new Partido[2];
    public Equipo clasificadoSemiFinal[] = new Equipo[4];
    public Partido finales[] = new Partido[1];
    public Equipo clasificadosTercerLugar[] = new Equipo[2];
    public Partido tercerLugar[] = new Partido[1];
    public Equipo clasificadosFinales[] = new Equipo[2];
    public Grupo grupos = new Grupo();
    

    public Mundial() {
        init();
    }
    
    
    //compara y asigna los puntajes a los usuarios dependiendo de la comparacion entre su quienla y la del administrador en una fase ;
    public void compararAsignarAux(Partido[] fase, Partido[] faseAdmin, int[] puntajes, int index){
        for (int i = 0; i < fase.length; i++) {
            String equipo1 = fase[i].getEquipo1().getNombre();
            String equipo2 = fase[i].getEquipo2().getNombre();
            int marcador1 = fase[i].getMarcador1();
            int marcador2 = fase[i].getMarcador2();
            String equipo1a = faseAdmin[i].getEquipo1().getNombre();
            String equipo2a = faseAdmin[i].getEquipo2().getNombre();
            int marcador1a = faseAdmin[i].getMarcador1();
            int marcador2a = faseAdmin[i].getMarcador2(); 
            int ganador = fase[i].determinarGanadorBasico();
            int ganadorAdmin = faseAdmin[i].determinarGanadorBasico();
            if(equipo1.contains(equipo1a) && equipo2.contains(equipo2a)){
                if(marcador1a != -1 && marcador2a != -1 && marcador1 != -1 && marcador2 != -1){
                    if(marcador1 == marcador1a && marcador2 == marcador2a){
                        puntajes[index++] = 10;
                        continue;
                    }   
                    if(ganador == ganadorAdmin){
                        puntajes[index++] = 5;
                        continue;
                    }       
                }
                index++;
            }
        }
    }
    
    
    //genera los puntajes de un usuario dependiendo en la comparacion entre su quienla y la del administrador
    public int[] compararAsignar(Mundial mundialAdmin){
        int puntajes[] = new int[64];
        compararAsignarAux(primeraFase, mundialAdmin.primeraFase, puntajes, 0);
        compararAsignarAux(segundaFase, mundialAdmin.segundaFase, puntajes, primeraFase.length);
        compararAsignarAux(cuartos, mundialAdmin.cuartos, puntajes, segundaFase.length);
        compararAsignarAux(semifinales, mundialAdmin.semifinales, puntajes, cuartos.length);
        compararAsignarAux(tercerLugar, mundialAdmin.tercerLugar, puntajes, semifinales.length);
        compararAsignarAux(finales, mundialAdmin.finales, puntajes, semifinales.length);
        return puntajes;
    }
        
    
    //retorna el estado actual del mundial(su avance)
    public void estadoActualMundial(Partido[] faseAdmin){
        for (int i = 0; i < faseAdmin.length; i++) {
            int marcador1 = faseAdmin[i].getMarcador1();
            int marcador2 = faseAdmin[i].getMarcador1();
            while(marcador1 != -1 && marcador2 != -1){
                int partidosJugados = i;
                int avanceMundial = partidosJugados/64;
            } 
        }
    }
    //cuenta los partidos completados por fase
    public int contarCompletadosAux(Partido[] fase){
        int contador = 0;
        for(Partido partido: fase){
            if(partido.marcador1!=-1 && partido.marcador2!=-1)
                contador++;
        }
        return contador;
    }
    //cuenta todos los partidos completados
    public int contarCompletados(){
        int contador = 0;
        contador += contarCompletadosAux(primeraFase);
        contador += contarCompletadosAux(segundaFase);
        contador += contarCompletadosAux(cuartos);
        contador += contarCompletadosAux(semifinales);
        contador += contarCompletadosAux(tercerLugar);
        contador += contarCompletadosAux(finales);
        return contador;
    }
    
    
    
    //retorna si un string es convertible a entero
    public static boolean esEntero(String str) {
    try { 
        Integer.parseInt(str); 
    } catch(NumberFormatException e) { 
        return false; 
    } catch(NullPointerException e) {
        return false;
    }
    return true;
    }
 
    //retorna si una fase del mundial esta completada
    public boolean estaCompleta(Partido[] fase){               //si un marcador de un equipo en cualquier fase esta en -1 retorna falso;
        for(int i = 0; i<fase.length; i++){
            if(fase[i].getMarcador1()==-1 || fase[i].getMarcador2()==-1)
                return false;
        }
        return true;
    }
 
 
    public void guardarEstadisticas(Partido[] fase){        //por cada partido en una fase guarda las estadisticas(puntos, goles anotados/recibidos)
        for(Partido partido: fase){
            partido.generarEstadisticasEquipos();
        }  
    }
    

    public void resetEstadisticas(Partido[] fase){         //por cada partido en una fase resetea las estadisticas(puntos, goles anotados/recibidos)
        for(Partido partido: fase){
            partido.reestablecerEstadisticas();
        }  
    }
    


    public void guardar(Partido[] fase, Partido[] faseAdmin, String username){                //guarda partido por partido de una fase dada, comparandola con la del administrador para comprobar que no haya sido establecido por ese
        int contador = 0;
        for (int i = 0; i<fase.length;i++) {
            System.out.println(contador++);
            String  txf1 = fase[i].txfMarcador1.getText();
            String  txf2 = fase[i].txfMarcador2.getText();
            if (!txf1.trim().equals("") && esEntero(txf1))
                if(!asignarResultado(fase, fase == faseAdmin, i,txf1, 1, faseAdmin))
                    break;
            if (!txf2.trim().equals("")&& esEntero(txf2))
                if(!asignarResultado(fase, username.contains("admin"), i,txf2, 2, faseAdmin))
                    break;
                continue;
            
        }  
    }
    
    //asigna el resultado de un partido a este
    public boolean asignarResultado(Partido[] fase, boolean esAdmin,int pos, String txf, int marcador, Partido[] faseAdmin){
        if(esAdmin && pos>0){             //Si la posicion anterior no fue establecida y el mundial es del administrador no deja guardarla;
            if(fase[pos-1].getMarcador1()==-1 )
                return false;
        }
        if(!esAdmin && marcador == 1 &&  Integer.parseInt(txf)>=0 && Integer.parseInt(txf) <9 && faseAdmin[pos].getMarcador1() == -1){
            fase[pos].marcador1 = Integer.parseInt(txf);
            return true;
        }
        else{
           if(!esAdmin && marcador == 2 &&  Integer.parseInt(txf)>=0 && Integer.parseInt(txf) <9 && faseAdmin[pos].getMarcador2() == -1){
               fase[pos].marcador2 = Integer.parseInt(txf);
               return true; 
           }  
        }
        
        if(esAdmin && marcador == 1 &&  Integer.parseInt(txf)>=0 && Integer.parseInt(txf) <9){
            fase[pos].marcador1 = Integer.parseInt(txf);
            return true;
        }
        else{
           if(esAdmin && marcador == 2 &&  Integer.parseInt(txf)>=0 && Integer.parseInt(txf)<9){
               fase[pos].marcador2 = Integer.parseInt(txf);
               return true; 
           } 
        }  
        return true;
    }
    
    
    //genera una plantilla de una fase del mundial
    public void generarPlantillaAux(Partido[] fase, Partido[] faseAdmin, String username){                  //por cada partido en una fase, genera su puntaje
        for(int i = 0; i<fase.length; i++){
            fase[i].generarPartidoConEmpates(faseAdmin[i], username);
        }
    }
    //genera una plantilla completa de una fase sin resultados de empate
    public void generarPlantillaAuxSinEmpate(Partido[] fase,  Partido[] faseAdmin, String username){ 
        int contador = 0;//por cada partido en una fase, genera su puntaje sin empates
        for(int i = 0; i<fase.length; i++){
            System.out.println(contador++);
            fase[i].generarPartidoSinEmpates(faseAdmin[i], username);     //cambiar a sin empate
        }
    }
    //genera una quinela completa
    public void generarPlantillaCompleta(Mundial mundialAdmin, String username){
//        System.out.println(fase);
//        System.out.println("***************************************************");
        for(int i = 0; i < 6; i++){
            switch(i){
                case 0:
                    generarPlantillaAux(primeraFase, mundialAdmin.primeraFase, username);
                    if(estaCompleta(primeraFase)){
                        resetEstadisticas(primeraFase);       //resetea las estadisticas de los equipos antes de guardarlas para evitar guardar las estadisticas previas y las actualizadas (permite solo guardar las ultimas);
                        guardarEstadisticas(primeraFase);
                        generarFaseGrupos();
                    }
                    break;
                case 1:
                    generarPlantillaAuxSinEmpate(segundaFase, mundialAdmin.segundaFase, username);
                    if(estaCompleta(segundaFase)){
                        clasificarCuartosDeFinal();
                        generarCuartos();
                    }
                    break;
                case 2:
                    generarPlantillaAuxSinEmpate(cuartos, mundialAdmin.cuartos, username);
                    if(estaCompleta(cuartos)){
                        clasificarASemis();
                        generarSemis();
                    }
                    break;
                case 3:
                    generarPlantillaAuxSinEmpate(semifinales, mundialAdmin.semifinales, username);
                    if(estaCompleta(semifinales)){
                        clasificarATercerLugar();
                        generarTercerLugar();
                        clasificarAFinales();
                       
                        
                    }
                    break; 
                case 4:
                    generarPlantillaAuxSinEmpate(tercerLugar, mundialAdmin.tercerLugar, username);
                    if(estaCompleta(tercerLugar))
                         generarFinal();
                   
                    break;        
                
                case 5:
                    generarPlantillaAuxSinEmpate(finales, mundialAdmin.finales, username);
                    break;
                    
            }
        } 
    }
   //genera los partidos de la fase de grupos
    public void generarFaseGrupos(){   //clasifica todos los grupos y toma el orden de un mundial para asignar los partidos de la segunda fase
        grupos.setPrimeraFase(primeraFase);
        grupos.obtenerClasificaciones();
        segundaFase[0] = new Partido(grupos.getclasificadosGrupoA().get(0), grupos.getclasificadosGrupoB().get(1));
        segundaFase[1] = new Partido(grupos.getclasificadosGrupoC().get(0), grupos.getclasificadosGrupoD().get(1));
        segundaFase[2] = new Partido(grupos.getclasificadosGrupoE().get(0), grupos.getclasificadosGrupoF().get(1));
        segundaFase[3] = new Partido(grupos.getclasificadosGrupoG().get(0), grupos.getclasificadosGrupoH().get(1));
        segundaFase[4] = new Partido(grupos.getclasificadosGrupoB().get(0), grupos.getclasificadosGrupoA().get(1));
        segundaFase[5] = new Partido(grupos.getclasificadosGrupoD().get(0), grupos.getclasificadosGrupoC().get(1));
        segundaFase[6] = new Partido(grupos.getclasificadosGrupoF().get(0), grupos.getclasificadosGrupoE().get(1));
        segundaFase[7] = new Partido(grupos.getclasificadosGrupoH().get(0), grupos.getclasificadosGrupoG().get(1));
  
    }
    
    
    //genera los clasificados de la fase de cuartos
    public void clasificarCuartosDeFinal(){
        int contador = 0;
        for (int i = 0; i < segundaFase.length; i++) {
             int cuartosDeFinal = segundaFase[i].determinarGanadorFasesFinales();           
             if(cuartosDeFinal == 1){
                Equipo equipoUnoGanador = segundaFase[i].getEquipo1();
                clasificadosACuartos[contador] = equipoUnoGanador;              
                contador++;
             }
             else if(cuartosDeFinal == 2){
                Equipo equipoDosGanador = segundaFase[i].getEquipo2();
                clasificadosACuartos[contador] = equipoDosGanador;
                contador++;
             } 
        }  
    }

    //genera los partidos de la fase de cuartos
    public void generarCuartos(){
       cuartos[0] = new Partido(clasificadosACuartos[0], clasificadosACuartos[1]);
       cuartos[1] = new Partido(clasificadosACuartos[2], clasificadosACuartos[3]);
       cuartos[2] = new Partido(clasificadosACuartos[4], clasificadosACuartos[5]);
       cuartos[3] = new Partido(clasificadosACuartos[6], clasificadosACuartos[7]);
            
    }
    
    //clasifica los equipos de las semifinales
    public void clasificarASemis(){
        int contador = 0;
        for (int i = 0; i < cuartos.length; i++){
            int semis = cuartos[i].determinarGanadorFasesFinales();
            if(semis == 1){
                Equipo equipoUnoGanador = cuartos[i].getEquipo1();
                clasificadoSemiFinal[contador] = equipoUnoGanador; 
                contador++;     
            }
            else if(semis == 2){
                Equipo equipoDosGanador = cuartos[i].getEquipo2();
                clasificadoSemiFinal[contador] = equipoDosGanador;
                contador++;     
            }  
        } 
    }  
  
    //genera los partidos de la fase de semifinales
    public void generarSemis(){
        semifinales[0] = new Partido(clasificadoSemiFinal[0], clasificadoSemiFinal[1]);
        semifinales[1] = new Partido(clasificadoSemiFinal[2], clasificadoSemiFinal[3]);
    }
    
    
    //clasifica los grupos del tercer lugar 
    public void clasificarATercerLugar(){
        int contador = 0;
        for (int i = 0; i < semifinales.length; i++){
            int terceroYCuarto = semifinales[i].determinarGanadorFasesFinales();
            if(terceroYCuarto == 2){
                Equipo equiopoUnoPerdedor = semifinales[i].getEquipo1();
                clasificadosTercerLugar[contador] = equiopoUnoPerdedor;
                contador++; 
            }
            else if(terceroYCuarto == 1){
                Equipo equiopoDosPerdedor = semifinales[i].getEquipo2();
                clasificadosTercerLugar[contador] = equiopoDosPerdedor;
                contador++;
                
            }            
        }
       
    }   
    
    //genera el partido del tercer lugar
    public void generarTercerLugar(){
        tercerLugar[0] = new Partido(clasificadosTercerLugar[0], clasificadosTercerLugar[1]);
    }
    //clasifica los grupos de las finales
    public void clasificarAFinales(){
        int contador = 0;
        for (int i = 0; i < semifinales.length; i++){
            int ganadoresFinales = semifinales[i].determinarGanadorFasesFinales();
            if(ganadoresFinales == 1){
                Equipo equiopoUnoGnador = semifinales[i].getEquipo1();
                clasificadosFinales[contador] = equiopoUnoGnador;
                contador++; 
            }
            else if(ganadoresFinales == 2){
                Equipo equiopoDosGnador = semifinales[i].getEquipo2();
                clasificadosFinales[contador] = equiopoDosGnador;
                contador++;
                
            }            
        }
       
    }        
    
    
    //genera las finales
    public void generarFinal(){
        finales[0] = new Partido(clasificadosFinales[0], clasificadosFinales[1]);
    }
    
    

  
    //inicializa los partidos de la primera fase del mundial
    private void init(){
        
 
        Equipo Qatar = new Equipo("QAT", 0, 1441);
        Equipo Ecuador = new Equipo("ECU", 0, 1463);
        Equipo Senegal = new Equipo("SEN", 0, 1584);
        Equipo PaisesBajos = new Equipo("NLD", 0, 1679);
        grupos.anadir(grupos.getGrupoA(), Qatar, Ecuador, Senegal, PaisesBajos);
        
        Equipo Inglaterra = new Equipo("GBR", 0, 1737);
        Equipo Iran = new Equipo("IRN", 0, 1558);
        Equipo Gales = new Equipo("WLK", 0, 1582);
        Equipo EEUU = new Equipo("USA", 0, 1635);
        grupos.anadir(grupos.getGrupoB(), Inglaterra, Iran, Gales, EEUU);
        
        Equipo Argentina = new Equipo("ARG", 0, 1770);
        Equipo ArabiaSaudi = new Equipo("SAU", 0, 1435);
        Equipo Mexico = new Equipo("MEX", 0, 1649);
        Equipo Polonia = new Equipo("POL", 0, 1546);
        grupos.anadir(grupos.getGrupoC(), Argentina, ArabiaSaudi, Mexico, Polonia);
        
        Equipo Francia = new Equipo("FRA", 0, 1764);
        Equipo Australia = new Equipo("AUS", 0, 1483);
        Equipo Dinamarca = new Equipo("DNK", 0, 1665);
        Equipo Tunez = new Equipo("TUN", 0, 1507);
        grupos.anadir(grupos.getGrupoD(), Francia, Australia, Dinamarca, Tunez);
        
        Equipo Espana = new Equipo("ESP", 0, 1716);
        Equipo CostaRica = new Equipo("CRC", 0, 1500);
        Equipo Alemania = new Equipo("GER", 0, 1658);
        Equipo Japon = new Equipo("JPN", 0, 1554);
        grupos.anadir(grupos.getGrupoE(), Espana, CostaRica, Alemania, Japon);
        
        Equipo Belgica = new Equipo("BEL", 0, 1821);
        Equipo Canada = new Equipo("CAN", 0, 1475);
        Equipo Marruecos = new Equipo("MAR", 0, 1558);
        Equipo Croacia = new Equipo("CRO", 0, 1632);
        grupos.anadir(grupos.getGrupoF(), Belgica, Canada, Marruecos, Croacia);
        
        Equipo Brasil = new Equipo("BRA", 0, 1837);
        Equipo Serbia = new Equipo("SRB", 0, 1549);
        Equipo Suiza = new Equipo("CHE", 0, 1621);
        Equipo Camerun = new Equipo("CMR", 0, 1484);
        grupos.anadir(grupos.getGrupoG(), Brasil, Serbia, Suiza, Camerun);
        
        Equipo Portugal = new Equipo("PRT", 0, 1678);
        Equipo Ghana = new Equipo("GHA", 0, 1393);
        Equipo Uruguay = new Equipo("URY", 0, 1640);
        Equipo CoreaDelSur = new Equipo("KOR", 0, 1526);
        grupos.anadir(grupos.getGrupoH(), Portugal, Ghana, Uruguay, CoreaDelSur);
        
        
        primeraFase[0] = new Partido(Senegal, PaisesBajos);
        primeraFase[1] = new Partido(Inglaterra, Iran);
        primeraFase[2] = new Partido(Qatar, Ecuador);
        primeraFase[3] = new Partido(EEUU, Gales);
        primeraFase[4] = new Partido(Argentina, ArabiaSaudi);
        primeraFase[5] = new Partido(Dinamarca, Tunez);
        primeraFase[6] = new Partido(Mexico, Polonia);
        primeraFase[7] = new Partido(Francia, Australia);
        primeraFase[8] = new Partido(Marruecos, Croacia);
        primeraFase[9] = new Partido(Alemania, Japon);
        primeraFase[10] = new Partido(Espana, CostaRica);
        primeraFase[11] = new Partido(Belgica, Canada);
        primeraFase[12] = new Partido(Suiza, Camerun);
        primeraFase[13] = new Partido(Uruguay, CoreaDelSur);
        primeraFase[14] = new Partido(Portugal, Ghana);
        primeraFase[15] = new Partido(Brasil, Serbia);
        primeraFase[16] = new Partido(Iran, Gales);
        primeraFase[17] = new Partido(Qatar, Senegal);
        primeraFase[18] = new Partido(Ecuador, PaisesBajos);
        primeraFase[19] = new Partido(Inglaterra, EEUU);
        primeraFase[20] = new Partido(Australia, Tunez);
        primeraFase[21] = new Partido(ArabiaSaudi, Polonia);
        primeraFase[22] = new Partido(Francia, Dinamarca);
        primeraFase[23] = new Partido(Argentina, Mexico);
        primeraFase[24] = new Partido(CostaRica, Japon);
        primeraFase[25] = new Partido(Belgica, Marruecos);
        primeraFase[26] = new Partido(Canada, Croacia);
        primeraFase[27] = new Partido(Espana, Alemania);
        primeraFase[28] = new Partido(Serbia, Camerun);
        primeraFase[29] = new Partido(Ghana, CoreaDelSur);
        primeraFase[30] = new Partido(Brasil, Suiza);
        primeraFase[31] = new Partido(Portugal, Uruguay);
        primeraFase[32] = new Partido(Qatar, PaisesBajos);
        primeraFase[33] = new Partido(Ecuador, Senegal);
        primeraFase[34] = new Partido(Inglaterra, Gales);
        primeraFase[35] = new Partido(Iran, EEUU);
        primeraFase[36] = new Partido(Australia, Dinamarca);
        primeraFase[37] = new Partido(Francia, Tunez);
        primeraFase[38] = new Partido(Argentina, Polonia);
        primeraFase[39] = new Partido(ArabiaSaudi, Mexico);
        primeraFase[40] = new Partido(Belgica, Croacia);
        primeraFase[41] = new Partido(Canada, Marruecos);
        primeraFase[42] = new Partido(Espana, Japon);
        primeraFase[43] = new Partido(CostaRica, Alemania);
        primeraFase[44] = new Partido(Portugal, CoreaDelSur);
        primeraFase[45] = new Partido(Ghana, Uruguay);
        primeraFase[46] = new Partido(Brasil, Camerun);
        primeraFase[47] = new Partido(Serbia, Suiza);
        inicializarDesdeOctavos();
    }        
    
  
    public Grupo getGrupos(){
        return grupos;
    }
    
  
    public void inicializarDesdeOctavos(){
        Equipo Qatar = new Equipo("Qatar", 0, 1441);
        segundaFase[0] = new Partido(Qatar, Qatar);
        segundaFase[1] = new Partido(Qatar, Qatar);
        segundaFase[2] = new Partido(Qatar, Qatar);
        segundaFase[3] = new Partido(Qatar, Qatar);
        segundaFase[4] = new Partido(Qatar, Qatar);
        segundaFase[5] = new Partido(Qatar, Qatar);
        segundaFase[6] = new Partido(Qatar, Qatar);
        segundaFase[7] = new Partido(Qatar, Qatar);
        inicializarDesdeCuartos();
    }  


    //incializa una fase dummy
    public void inicializarDesdeCuartos(){
        Equipo Qatar = new Equipo("Qatar", 0, 1441);
        cuartos[0] = new Partido(Qatar, Qatar);
        cuartos[1] = new Partido(Qatar, Qatar);
        cuartos[2] = new Partido(Qatar, Qatar);
        cuartos[3] = new Partido(Qatar, Qatar);
        inicializarDesdeSemifinales();
    }
    
    //incializa una fase dummy
    public void inicializarDesdeSemifinales(){
        Equipo Qatar = new Equipo("Qatar", 0, 1441);
        semifinales[0] = new Partido(Qatar, Qatar);
        semifinales[1] = new Partido(Qatar, Qatar);
        inicializarDesdeTercerLugar();
    }
    
    //incializa una fase dummy
    public void inicializarDesdeTercerLugar(){
        Equipo Qatar = new Equipo("Qatar", 0, 1441);
        tercerLugar[0] = new Partido(Qatar, Qatar);
        inicializarDesdeFinales();
    }
    
    //incializa una fase dummy
    public void inicializarDesdeFinales(){
        Equipo Qatar = new Equipo("Qatar", 0, 1441);
        finales[0] = new Partido(Qatar, Qatar);
    
    }
        
 }
    

