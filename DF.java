/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;



/**
 *
 * @author Asa
 */
public class DF {
    private int regionaisDF;
    private int ruraisDF;
    private int urbanasDF;
        
        
    public void setRegionaisDF(int regionaisDF){
    this.regionaisDF = regionaisDF;
    
}
    
    public void setRuraisDF (int ruraisDF){
    this.ruraisDF = ruraisDF;
    
}
    
    public void setUrbanasDF (int urbanasDF){
    this.urbanasDF = urbanasDF;
    
}
    public void exibirDF(){
        int totalDF = (int) (Math.ceil(this.urbanasDF / 7.0 + this.regionaisDF / 2.0 + this.ruraisDF /4.0 ));
        System.out.println("Total RT: " + 1);
        System.out.println("Total QT: " + totalDF);
    }
    
}
