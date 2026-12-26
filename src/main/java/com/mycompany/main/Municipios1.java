/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author Asa
 */
public class Municipios1 {
    private int ruraisM1;
    private int urbanasM1;
    private int regionaisM1;
    
    public Municipios1(int ruraisM1, int urbanasM1, int regionaisM1){
        this.ruraisM1 = ruraisM1;
        this.urbanasM1 = urbanasM1;
        this.regionaisM1 = regionaisM1;
    };
    
    public void exibirPequeno1() {
        int total1 = (int) (Math.ceil(this.ruraisM1 / 3.0 + this.urbanasM1 / 5.0));
        System.out.println("Total RT: " + 1);
        System.out.println("Total QT: " + total1);
}
    public void exibirMedioGrande1() {
        int total1 = (int) (Math.ceil(this.ruraisM1 / 3.0 + this.urbanasM1 / 5.0));
        System.out.println("Total RT: " + 1);
        System.out.println("Total QT: " + total1);
}
    public void exibirMetropole1() {
        int total1 = (int) (Math.ceil(this.ruraisM1 / 5.0 + this.urbanasM1 / 6.0 + this.regionaisM1 / 2.0));
        System.out.println("Total RT: " + 1);
        System.out.println("Total QT: " + total1);
}
    
}
