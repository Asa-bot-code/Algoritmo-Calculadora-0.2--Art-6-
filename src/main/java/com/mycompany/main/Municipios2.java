/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author Asa
 */
public class Municipios2 {
    private int ruraisM2;
    private int urbanasM2;
    private int regionaisM2;
    
    public Municipios2(int ruraisM2, int urbanasM2, int regionaisM2){
        this.ruraisM2 = ruraisM2;
        this.urbanasM2 = urbanasM2;
        this.regionaisM2 = regionaisM2;
    };
    
    public void exibirPequeno2() {
        int total1 = (int) (Math.ceil(this.ruraisM2 / 4.0 + this.urbanasM2 / 6.0));
        System.out.println("Total RT: " + 1);
        System.out.println("Total QT: " + total1);
}
    public void exibirMedioGrande2() {
        int total1 = (int) (Math.ceil(this.ruraisM2 / 4.0 + this.urbanasM2 / 6.0));
        System.out.println("Total RT: " + 1);
        System.out.println("Total QT: " + total1);
}
    public void exibirMetropole2() {
        int total1 = (int) (Math.ceil(this.ruraisM2 / 5.0 + this.urbanasM2 / 6.0 + this.regionaisM2 / 2.0));
        System.out.println("Total RT: " + 1);
        System.out.println("Total QT: " + total1);
}
}
