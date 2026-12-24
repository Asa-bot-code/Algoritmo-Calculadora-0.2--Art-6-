/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author Asa
 */


public class Regioes1 
      {
        private int regionais1;
        private int rurais1;
        private int urbanas1;

    public void setRegionais1(int regionais1){
    this.regionais1 = regionais1;
    
}
    
    public void setRurais1 (int rurais1){
    this.rurais1 = rurais1;
    
}
    
    public void setUrbanas1 (int urbanas1){
    this.urbanas1 = urbanas1;
    
}
    public void exibir1(){
        int total1 = (int) (Math.ceil(this.urbanas1 / 7.0 + this.regionais1 / 2.0 + this.rurais1 /5.0 ));
        System.out.println("Total RT: " + 1);
        System.out.println("Total QT: " + total1);
    }
    
}

