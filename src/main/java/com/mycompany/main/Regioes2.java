/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;



/**
 *
 * @author Asa
 */
public class Regioes2 {
        private int regionais2;
        private int rurais2;
        private int urbanas2;

    public void setRegionais2(int regionais2){
    this.regionais2 = regionais2;
    
}
    
    public void setRurais2 (int rurais2){
    this.rurais2 = rurais2;
    
}
    
    public void setUrbanas2 (int urbanas2){
    this.urbanas2 = urbanas2;
    
}
    public void exibir2(){
        int total2 = (int) (Math.ceil(this.urbanas2 / 10.0 + this.regionais2 / 2.0 + this.rurais2 /5.0 ));
        System.out.println("Total RT: " + 1);
        System.out.println("Total QT: " + total2);
    }

}
