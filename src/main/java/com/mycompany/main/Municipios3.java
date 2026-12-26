/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author Asa
 */
public class Municipios3 {
    private int ruraisM3;
    private int urbanasM3;
    private int regionaisM3;
    
    public Municipios3(int ruraisM3, int urbanasM3, int regionaisM3){
        this.ruraisM3 = ruraisM3;
        this.urbanasM3 = urbanasM3;
        this.regionaisM3 = regionaisM3;
    };
    
    public void exibirPequeno3() {
        int total1 = (int) (Math.ceil(this.ruraisM3 / 4.0 + this.urbanasM3 / 6.0));
        System.out.println("Total RT: " + 1);
        System.out.println("Total QT: " + total1);
}
    public void exibirMedioGrande2() {
        int total1 = (int) (Math.ceil(this.ruraisM3 / 4.0 + this.urbanasM3 / 6.0));
        System.out.println("Total RT: " + 1);
        System.out.println("Total QT: " + total1);
}
    public void exibirMetropole2() {
        int total1 = (int) (Math.ceil(this.ruraisM3 / 5.0 + this.urbanasM3 / 6.0 + this.regionaisM3 / 2.0));
        System.out.println("Total RT: " + 1);
        System.out.println("Total QT: " + total1);
}
}
