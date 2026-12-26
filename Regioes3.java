/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;



/**
 *
 * @author Asa
 */
public class Regioes3 {
    private int regionais3;
    private int rurais3;
    private int urbanas3;

    public void setRegionais3(int regionais3){
    this.regionais3 = regionais3;
    
}
    
    public void setRurais3 (int rurais3){
    this.rurais3 = rurais3;
    
}
    
    public void setUrbanas3 (int urbanas3){
    this.urbanas3 = urbanas3;
    
}
    public void exibir3(){
        int total3 = (int) (Math.ceil(this.urbanas3 / 6.0 + this.regionais3 / 2.0 + this.rurais3 /4.0 ));
        System.out.println("Total RT: " + 1);
        System.out.println("Total QT: " + total3);
    }

}
