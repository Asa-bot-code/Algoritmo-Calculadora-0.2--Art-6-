/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;
/**
 *
 * @author Asa
 */

import java.util.Scanner;
import java.util.InputMismatchException;
public class Calculadora {

    public static void main(String[] args) {
        
        try {
            while (true){
            System.out.println("1 - Norte");
            System.out.println("2 - Centro Oeste");
            System.out.println("3 - Nordeste A (Bahia, Ceará, Piáui, Maranhão)");
            System.out.println("4 - Nordeste B (Alagoas, Sergipe, Paraíba, Pernambuco, Rio Grande do Norte)");
            System.out.println("5 - Sudeste");
            System.out.println("6 - Sul");
            System.out.println("7 - Distrito Federal");
            System.out.print("Escolha o número da sua Região: ");
            Scanner sc = new Scanner(System.in);
            int search = sc.nextInt();
            if (search == 1){
                Regioes3 norte = new Regioes3();
                norte.setRegionais3(98);
                norte.setUrbanas3(8759);
                norte.setRurais3(13448);
                norte.exibir3();
            }
            if (search == 2){
                Regioes1 centro = new Regioes1();
                centro.setRegionais1(53);
                centro.setUrbanas1(7427);
                centro.setRurais1(1894);
                centro.exibir1();
            }
            if (search == 3){
                Regioes1 nordesteA = new Regioes1();
                nordesteA.setRegionais1(95);
                nordesteA.setRurais1(19576);
                nordesteA.setUrbanas1(19482);
                nordesteA.exibir1();
            }
            if (search == 4){
                Regioes2 nordesteB = new Regioes2();
                nordesteB.setRegionais2(71);
                nordesteB.setUrbanas2(13280);
                nordesteB.setRurais2(7650);
                nordesteB.exibir2();
            }
            if (search == 5){
                Regioes2 sudeste = new Regioes2();
                sudeste.setRegionais2(169);
                sudeste.setUrbanas2(49428);
                sudeste.setRurais2(11992);
                sudeste.exibir2();
            }
            if (search == 6){
                Regioes2 sul = new Regioes2();
                sul.setRegionais2(100);
                sul.setUrbanas2(20129);
                sul.setRurais2(6142);
                sul.exibir2();
            }
            if (search == 7){
                DF distrito = new DF();
                distrito.setRegionaisDF(16);
                distrito.setRuraisDF(222);
                distrito.setUrbanasDF(1110);
                distrito.exibirDF();
            }
            }
        }
        
    
        catch(InputMismatchException excecao){
            System.out.println("Valor Inválido");
        }
}
}

