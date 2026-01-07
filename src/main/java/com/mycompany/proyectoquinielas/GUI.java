/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.proyectoquinielas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;

/**
 *
 * @author diego
 */
public class GUI extends javax.swing.JFrame {
    
   private String nombreDeUsuario;
    private BDUsuarios usuarios;
    private Mundial mundial;
    private int ancho = 45;
    private int alto = 45;
    private int fase;                //para llevar la cuenta cuando se genere la pantalla de cada fase en cual fase se esta
    private int altoPanel;
    private int anchoPanel;
    
    public GUI(String nombreDeUsuario, BDUsuarios usuarios, Mundial mundial) {
        this.mundial = mundial;
        this.usuarios = usuarios;
        this.nombreDeUsuario = nombreDeUsuario;
        this.fase = 0;
        initComponents();
        this.altoPanel = pnlPrincipal.getHeight();
        this.anchoPanel =  pnlPrincipal.getWidth();
        this.setTitle(nombreDeUsuario);
//        usuarios.obtenerUsuario(nombreDeUsuario).getMundial().imprimirFase(mundial.primeraFase);
        generateTextFields(mundial.primeraFase,4,0,6,3);
    }
    
    //genera los textfields de una fase dada, basandose en la cantidad de partidos que tenga
    private void generateTextFields(Partido[] fase, int Posx, int ultimaPosy, int reiniciarPosX, int desplazamientoX){        //toma una fase y genera una plantilla estandar 
        int offsety = 0 ;
//        ultimaPosy = 0; //cada fase se le puede agregar un x y una ultimaPos para
        Font myFont1 = new Font("Segoe UI", Font.BOLD, 14); //generar una disposicion diferente;
        for(int i = 0; i<fase.length;i++){ 
            JTextField txfMarcador1 = new JTextField("");
            JTextField txfMarcador2 = new JTextField("");
            if(fase[i].getMarcador1()!=-1 )            //si ya tenian numeros en vez de poner vacio el texto de cada casilla pone los valores del marcador 
                txfMarcador1.setText(fase[i].getMarcador1()+"");
            if(fase[i].getMarcador2()!=-1 )//de ese partido     
                txfMarcador2.setText(fase[i].getMarcador2()+"");
            
            
            txfMarcador1.setSize(ancho, alto);
            txfMarcador2.setSize(ancho, alto);
            pnlPrincipal.add(txfMarcador1);
            pnlPrincipal.add(txfMarcador2);
            if (i%reiniciarPosX == 0){                 //vuelve a correr a la izquierda la posicion x donde se genera cada casilla
                Posx = 4;
                offsety +=6;      
                ultimaPosy+=70;          //aumenta la ultimaPosicion para que al anadir la siguiente fila de casillas no queden encima unas de otras;
            }
            txfMarcador1.setLocation(ancho*Posx, ultimaPosy);
            txfMarcador2.setLocation(ancho*(Posx+1), ultimaPosy);
            fase[i].setTxfMarcador1(txfMarcador1);
            fase[i].setTxfMarcador2(txfMarcador2);
            JLabel partidoLbl = new JLabel(fase[i].getEquipo1().getNombre() + " vs " + fase[i].getEquipo2().getNombre());
            pnlPrincipal.add(partidoLbl);
            partidoLbl.setSize(150, 12); 
            partidoLbl.setFont(myFont1);
            partidoLbl.setLocation(ancho*Posx, ultimaPosy+ 50);  //aumenta el desplazamiento vertical
            Posx+=desplazamientoX;       
        }      
    }
    
    //genera la pantalla con el euipo ganador y con el tercer lugar
    public void generarPantallaGanador(String username){
        Equipo tercerLugar = mundial.tercerLugar[0].determinarGanadorFinales();
        Equipo ganadorAbsoluto = mundial.finales[0].determinarGanadorFinales();
        JLabel partidoLblTercerl = new JLabel("TERCER LUGAR: " + tercerLugar.getNombre());
        JLabel ganadorLbl = new JLabel("GANADOR: " + ganadorAbsoluto.getNombre());
        pnlPrincipal.add(partidoLblTercerl);
        pnlPrincipal.add(ganadorLbl);
        Font myFont1 = new Font("Segoe UI", Font.BOLD, 20);
        partidoLblTercerl.setSize(250, 100); 
        partidoLblTercerl.setFont(myFont1);
        partidoLblTercerl.setForeground(Color.white);
        ganadorLbl.setForeground(Color.white);
        ganadorLbl.setSize(250, 25); 
        ganadorLbl.setFont(myFont1);
        ganadorLbl.setLocation(anchoPanel/2+20, altoPanel - 350);
        partidoLblTercerl.setLocation(anchoPanel/2+20, altoPanel - 300);
        
        if(username.contains("admin")){                        //si es el administrador genera el boton de reiniciar
            JButton btnreiniciar = new JButton("reiniciar");
            btnreiniciar.setBackground(new Color(94,33,41));
            btnreiniciar.setFont(myFont1);
            pnlPrincipal.add(btnreiniciar);
            btnreiniciar.setSize(250,30);
            btnreiniciar.setLocation(anchoPanel/2-5/2,500);
            btnreiniciar.setForeground(Color.white);
            btnreiniciar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
            reiniciarActionPerformed(evt);
                  }
            }); 
        }
        
            
        
        
        
    }
    //reinicia el mundial
    private void reiniciarActionPerformed(java.awt.event.ActionEvent evt) {   
        mundial = new Mundial();
        Mundial mundialAdministrador = usuarios.obtenerUsuario("admin").getMundial();
        usuarios.obtenerUsuario(nombreDeUsuario).setMundial(mundial);   //obtiene el usuario de la quinela en la base de usuario
        usuarios.guardar(); 
        reSize();
        generateTextFields(mundial.primeraFase,4,0,6,3);
        
        
    }
 
    
    
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlPrincipal = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        GenerarPlantilla = new javax.swing.JButton();
        Guardar = new javax.swing.JButton();
        siguiente = new javax.swing.JButton();
        anteriorBtn = new javax.swing.JButton();
        ranking = new javax.swing.JButton();
        ComparacionDeResultados = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        pnlPrincipal.setBackground(new java.awt.Color(0, 153, 153));
        pnlPrincipal.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        pnlPrincipal.setPreferredSize(new java.awt.Dimension(1000, 700));

        javax.swing.GroupLayout pnlPrincipalLayout = new javax.swing.GroupLayout(pnlPrincipal);
        pnlPrincipal.setLayout(pnlPrincipalLayout);
        pnlPrincipalLayout.setHorizontalGroup(
            pnlPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 998, Short.MAX_VALUE)
        );
        pnlPrincipalLayout.setVerticalGroup(
            pnlPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 698, Short.MAX_VALUE)
        );

        jPanel1.setBackground(new java.awt.Color(245, 241, 230));
        jPanel1.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel1.setForeground(new java.awt.Color(102, 204, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(247, 500));

        GenerarPlantilla.setBackground(new java.awt.Color(0, 153, 153));
        GenerarPlantilla.setFont(new java.awt.Font("Qatar2022 Arabic Bold", 1, 16)); // NOI18N
        GenerarPlantilla.setForeground(new java.awt.Color(255, 255, 255));
        GenerarPlantilla.setText("Generar Plantilla");
        GenerarPlantilla.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                GenerarPlantillaActionPerformed(evt);
            }
        });

        Guardar.setBackground(new java.awt.Color(0, 153, 153));
        Guardar.setFont(new java.awt.Font("Qatar2022 Arabic Bold", 1, 16)); // NOI18N
        Guardar.setForeground(new java.awt.Color(255, 255, 255));
        Guardar.setText("Guardar");
        Guardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                GuardarActionPerformed(evt);
            }
        });

        siguiente.setBackground(new java.awt.Color(0, 153, 153));
        siguiente.setFont(new java.awt.Font("Qatar2022 Arabic Bold", 1, 16)); // NOI18N
        siguiente.setForeground(new java.awt.Color(255, 255, 255));
        siguiente.setText("Siguiente");
        siguiente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                siguienteActionPerformed(evt);
            }
        });

        anteriorBtn.setBackground(new java.awt.Color(0, 153, 153));
        anteriorBtn.setFont(new java.awt.Font("Qatar2022 Arabic Bold", 1, 16)); // NOI18N
        anteriorBtn.setForeground(new java.awt.Color(255, 255, 255));
        anteriorBtn.setText("anterior");
        anteriorBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                anteriorBtnActionPerformed(evt);
            }
        });

        ranking.setBackground(new java.awt.Color(0, 153, 153));
        ranking.setFont(new java.awt.Font("Qatar2022 Arabic Bold", 1, 16)); // NOI18N
        ranking.setForeground(new java.awt.Color(255, 255, 255));
        ranking.setText("Ver Ranking Actual");
        ranking.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rankingActionPerformed(evt);
            }
        });

        ComparacionDeResultados.setBackground(new java.awt.Color(0, 153, 153));
        ComparacionDeResultados.setFont(new java.awt.Font("Qatar2022 Arabic Bold", 1, 16)); // NOI18N
        ComparacionDeResultados.setForeground(new java.awt.Color(255, 255, 255));
        ComparacionDeResultados.setText("Comparar Resultados");
        ComparacionDeResultados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ComparacionDeResultadosActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(ComparacionDeResultados, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(ranking, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(anteriorBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(siguiente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(GenerarPlantilla, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Guardar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(26, 26, 26))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(107, 107, 107)
                .addComponent(GenerarPlantilla, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(Guardar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(siguiente, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(anteriorBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(ranking, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(ComparacionDeResultados, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(279, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 259, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 694, Short.MAX_VALUE)))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    //guarda los partidos
    private void GuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GuardarActionPerformed
        // TODO add your handling code here:
        Mundial mundialAdministrador = usuarios.obtenerUsuario("admin").getMundial();
        String username = nombreDeUsuario;
//        Mundial preActualizado = usuarios.obtenerUsuario(nombreDeUsuario).getMundial();
//        Mundial preActualizado2= preActualizado;
//        System.out.println("Mundial Preactualizado ============== ");
//        preActualizado.imprimirFase(mundial.primeraFase);
        switch(fase){              //dependiendo de en que fase se encuentra entonces guarda la fase que corresponda del mundial
            case 0: 
                mundial.guardar(mundial.primeraFase, mundialAdministrador.primeraFase, username);
                break;
            case 1:
                mundial.guardar(mundial.segundaFase, mundialAdministrador.segundaFase, username);
                break;
            case 2:
                mundial.guardar(mundial.cuartos, mundialAdministrador.cuartos, username);
                break;
            case 3:
                mundial.guardar(mundial.semifinales, mundialAdministrador.semifinales, username);
                break;
            case 4:
                mundial.guardar(mundial.tercerLugar, mundialAdministrador.tercerLugar, username);
                break;
            case 5: 
                mundial.guardar(mundial.finales, mundialAdministrador.finales, username);
                break;
        }
        
        usuarios.guardarPuntajes(mundialAdministrador, nombreDeUsuario);
        usuarios.obtenerUsuario(nombreDeUsuario).setMundial(mundial);   //obtiene el usuario de la quinela en la base de usuario
        usuarios.guardar();                                  

    }//GEN-LAST:event_GuardarActionPerformed
    
    //resetea la pantalla
    public void reSize(){
        pnlPrincipal.removeAll();
        pnlPrincipal.getGraphics().clearRect(0, 0, pnlPrincipal.getWidth(), pnlPrincipal.getHeight());
        pnlPrincipal.setBounds(alto, alto, anchoPanel, altoPanel);
    }
    
    
    //dependiendo de la fase genera los partidos correspondientes segun los resultados 
    private void siguienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_siguienteActionPerformed
        // TODO add your handling code here:
        Mundial mundialAdministrador = usuarios.obtenerUsuario("admin").getMundial();
        switch(fase){
            case 0:
                if(mundial.estaCompleta(mundial.primeraFase)){             //si ya esta completa la fase
                    reSize();
                    if(mundial.segundaFase[0].equipo1.getNombre().contains(mundial.segundaFase[0].equipo2.getNombre())){                                                          //genera la fase de grupos
                        mundial.resetEstadisticas(mundial.primeraFase);
                        mundial.guardarEstadisticas(mundial.primeraFase);
                        mundial.generarFaseGrupos();   
                    }   //imprime los grupos, solo para comprobacion, se puede eliminar
                    generateTextFields(mundial.segundaFase, 8, 60, 4,4);          //genera los nuevos textFields de siguiente fase
                    fase++;                                                   //actualiza el indicador de fase para que quede en la de octavos
                }
                break;
            case 1:
                if(mundial.estaCompleta(mundial.segundaFase)){             //mismo en las demas, aqui deberia crearse un generarFase[insertarFase] ej: generarFaseCuartos
                    reSize();
                    if(mundial.cuartos[0].equipo1.getNombre().contains(mundial.cuartos[0].equipo2.getNombre())){
                        mundial.clasificarCuartosDeFinal();
                        mundial.generarCuartos();   
                    }
                    generateTextFields(mundial.cuartos, 8, 140, 4,4);
                    fase++;
                }
                break;  
            case 2:
                if(mundial.estaCompleta(mundial.cuartos)){
                    reSize();
                    if(mundial.semifinales[0].equipo1.getNombre().contains(mundial.semifinales[0].equipo2.getNombre())){
                        mundial.clasificarASemis();
                        mundial.generarSemis();   
                    }
                    generateTextFields(mundial.semifinales, 16, 140, 4,14);
                    fase++;
                }
                break;
            case 3:
                if(mundial.estaCompleta(mundial.semifinales)){
                    reSize();
                    if(mundial.tercerLugar[0].equipo1.getNombre().contains(mundial.tercerLugar[0].equipo2.getNombre())){
                        mundial.clasificarATercerLugar();
                        mundial.generarTercerLugar();
                    }
                    generateTextFields(mundial.tercerLugar, 16, 140, 2,8);
                    fase++;
                    System.out.println(fase);
                }
                break;       
            case 4:
                if(mundial.estaCompleta(mundial.tercerLugar)){
                    reSize();
                    if(mundial.finales[0].equipo1.getNombre().contains(mundial.finales[0].equipo2.getNombre())){
                        mundial.clasificarAFinales();
                        mundial.generarFinal();
                    }
                    generateTextFields(mundial.finales,16, 140, 2,8);
                    fase++;
                    System.out.println(fase);
                }
                break;
            case 5:
                if(mundial.estaCompleta(mundial.finales)){
                    reSize();
                    generarPantallaGanador(nombreDeUsuario);
                    fase++;
                }
                break;
            default:
                fase = 0;
                pnlPrincipal.removeAll();                                  
                pnlPrincipal.getGraphics().clearRect(0, 0, pnlPrincipal.getWidth(), pnlPrincipal.getHeight());
                generateTextFields(mundial.primeraFase,4,0,6,3);       
        }
    }//GEN-LAST:event_siguienteActionPerformed

    
    
    //genera la plantilla completa de un mundial incluso comparando con las casillas de resultados del administrador 
    private void GenerarPlantillaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GenerarPlantillaActionPerformed
        // TODO add your handling code here:
        Mundial mundialAdministrador = usuarios.obtenerUsuario("admin").getMundial();
        fase = 0;
        mundial.generarPlantillaCompleta(mundialAdministrador, nombreDeUsuario);
        reSize();
        generateTextFields(mundial.primeraFase,4,0,6,3); 
        
    }//GEN-LAST:event_GenerarPlantillaActionPerformed

    //resetea de la fase actual en la que se presiono el boton en adelante y desplega en pantalla la fase anterior
    private void anteriorBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_anteriorBtnActionPerformed
        // TODO add your handling code here:
        switch(fase){
            case 1:
                reSize();
                mundial.inicializarDesdeOctavos();
                fase--;  
                generateTextFields(mundial.primeraFase,4,0,6,3); 
                break;  
            case 2:
                reSize();
                mundial.inicializarDesdeCuartos();
                fase--; 
                generateTextFields(mundial.segundaFase, 8, 60, 4,4);
                break;
            case 3:
                reSize();
                mundial.inicializarDesdeSemifinales();
                fase--; 
                generateTextFields(mundial.cuartos, 8, 140, 4,4);
                break;
            case 4:
                reSize();
                mundial.inicializarDesdeTercerLugar();
                fase--; 
                generateTextFields(mundial.semifinales, 16, 140, 4,14);
                break;
            case 5:
                reSize();
                mundial.inicializarDesdeFinales();
                fase--; 
                generateTextFields(mundial.tercerLugar, 16, 140, 2,10);
                break;
            case 6:
                reSize();
                fase--; 
                generateTextFields(mundial.finales,16, 140, 2,10);
                break;
            default:
                break;    
        }
                              
    }//GEN-LAST:event_anteriorBtnActionPerformed

        //genera y desplega la pantalla del ranking
    private void rankingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rankingActionPerformed
        // TODO add your handling code here:
        
        Mundial mundialAdmin = usuarios.obtenerUsuario("admin").getMundial();
        usuarios.guardarPuntajes(mundialAdmin, nombreDeUsuario);
        usuarios.guardar();
        
        Rankings ranking = new Rankings(mundialAdmin.contarCompletados());
        ranking.setVisible(true);
    }//GEN-LAST:event_rankingActionPerformed

    
    //genera y desplega la pantalla de comparacion de resultados
    private void ComparacionDeResultadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ComparacionDeResultadosActionPerformed
        // TODO add your handling code here:
        Mundial mundialAdmin = usuarios.obtenerUsuario("admin").getMundial();
        Comparar comparacion = new Comparar(nombreDeUsuario, mundial, mundialAdmin);
        usuarios.obtenerUsuario(nombreDeUsuario).imprimirPuntaje();
        comparacion.setVisible(true);
    }//GEN-LAST:event_ComparacionDeResultadosActionPerformed
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ComparacionDeResultados;
    private javax.swing.JButton GenerarPlantilla;
    private javax.swing.JButton Guardar;
    private javax.swing.JButton anteriorBtn;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel pnlPrincipal;
    private javax.swing.JButton ranking;
    private javax.swing.JButton siguiente;
    // End of variables declaration//GEN-END:variables
}
