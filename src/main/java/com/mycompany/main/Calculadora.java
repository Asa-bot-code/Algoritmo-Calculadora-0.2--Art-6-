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
                System.out.print("Escolha um artigo: ");
                Scanner scart = new Scanner(System.in);
                int art = scart.nextInt();
                if (art == 6){
                    System.out.println("1 - Norte");
                    System.out.println("2 - Centro Oeste");
                    System.out.println("3 - Nordeste A (Bahia, Ceará, Piáui, Maranhão)");
                    System.out.println("4 - Nordeste B (Alagoas, Sergipe, Paraíba, Pernambuco, Rio Grande do Norte)");
                    System.out.println("5 - Sudeste");
                    System.out.println("6 - Sul");
                    System.out.println("7 - Distrito Federal");
                    System.out.print("Escolha o número da sua Região: ");
                    Scanner sc6 = new Scanner(System.in);
                    int search = sc6.nextInt();
                    if (search == 1){
                        Regioes3 norte = new Regioes3();
                        norte.setRegionais3(98);
                        norte.setUrbanas3(2348);
                        norte.setRurais3(1599);
                        norte.exibir3();
                    }
                    if (search == 2){
                        Regioes1 centro = new Regioes1();
                        centro.setRegionais1(53);
                        centro.setUrbanas1(1660);
                        centro.setRurais1(314);
                        centro.exibir1();
                    }
                    if (search == 3){
                        Regioes1 nordesteA = new Regioes1();
                        nordesteA.setRegionais1(95);
                        nordesteA.setRurais1(1185);
                        nordesteA.setUrbanas1(2660);
                        nordesteA.exibir1();
                    }
                    if (search == 4){
                        Regioes2 nordesteB = new Regioes2();
                        nordesteB.setRegionais2(71);
                        nordesteB.setUrbanas2(2459);
                        nordesteB.setRurais2(437);
                        nordesteB.exibir2();
                    }
                    if (search == 5){
                        Regioes2 sudeste = new Regioes2();
                        sudeste.setRegionais2(169);
                        sudeste.setUrbanas2(9980);
                        sudeste.setRurais2(995);
                        sudeste.exibir2();
                    }
                    if (search == 6){
                        Regioes2 sul = new Regioes2();
                        sul.setRegionais2(100);
                        sul.setUrbanas2(4574);
                        sul.setRurais2(1076);
                        sul.exibir2();
                    }
                    if (search == 7){
                        DF distrito = new DF();
                        distrito.setRegionaisDF(16);
                        distrito.setRuraisDF(82);
                        distrito.setUrbanasDF(629);
                        distrito.exibirDF();
                    }
            }
                else if (art == 7){
                    System.out.println("1 - Norte");
                    System.out.println("2 - Centro Oeste");
                    System.out.println("3 - Nordeste A (Bahia, Ceará, Piáui, Maranhão)");
                    System.out.println("4 - Nordeste B (Alagoas, Sergipe, Paraíba, Pernambuco, Rio Grande do Norte)");
                    System.out.println("5 - Sudeste");
                    System.out.println("6 - Sul");
                    System.out.println("7 - Distrito Federal");
                    System.out.print("Escolha o número da sua Região: ");
                    Scanner sc7 = new Scanner(System.in);
                    int search = sc7.nextInt();
                    if (search == 2){
                    System.out.print("Número de habitantes da sua cidade: ");
                    Scanner sch = new Scanner (System.in);
                    int searchh = sch.nextInt();
                    if (searchh > 0 & search < 251){
                        System.out.println("Número de nutricionistas: 1 RT");
                    }
                    else if (searchh > 0){
                        System.out.println("Valor Inválido");
                    }
                    else if (searchh > 1001){
                        System.out.println("Número de nutricionistas: 1 RT + 1 QT");
                    }
                    else if (search > 50001){
                        Scanner scu = new Scanner (System.in);
                        System.out.print("Número de escolas urbanas no seu município: ");
                        int urb = scu.nextInt();
                        Scanner scr = new Scanner (System.in);
                        System.out.print("Número de escolas rurais no seu município: ");
                        int rur = scr.nextInt();
                        Scanner scre = new Scanner (System.in);
                        System.out.print("Número de regionais no seu município: ");
                        int reg = scre.nextInt();
                        Municipios1 centroMunicipio = new Municipios1(rur, urb, reg);
                        centroMunicipio.exibirPequeno1();
                    }
                    else if (searchh > 900001){
                        Scanner scu = new Scanner (System.in);
                        System.out.print("Número de escolas urbanas no seu município: ");
                        int urb = scu.nextInt();
                        Scanner scr = new Scanner (System.in);
                        System.out.print("Número de escolas rurais no seu município: ");
                        int rur = scr.nextInt();
                        Scanner scre = new Scanner (System.in);
                        System.out.print("Número de regionais no seu município: ");
                        int reg = scre.nextInt();
                        Municipios1 centroMunicipio = new Municipios1(rur, urb, reg);
                        centroMunicipio.exibirMedioGrande1();
                    }
                    else if (searchh <= 900001){
                        Scanner scu = new Scanner (System.in);
                        System.out.print("Número de escolas urbanas no seu município: ");
                        int urb = scu.nextInt();
                        Scanner scr = new Scanner (System.in);
                        System.out.print("Número de escolas rurais no seu município: ");
                        int rur = scr.nextInt();
                        Scanner scre = new Scanner (System.in);
                        System.out.print("Número de regionais no seu município: ");
                        int reg = scre.nextInt();
                        Municipios1 centroMunicipio = new Municipios1(rur, urb, reg);
                        centroMunicipio.exibirMedioGrande1();
                    }
                    }
                if (search == 3){
                    System.out.print("Número de habitantes da sua cidade: ");
                    Scanner sch = new Scanner (System.in);
                    int searchh = sch.nextInt();
                    if (searchh > 0 & search < 251){
                        System.out.println("Número de nutricionistas: 1 RT");
                    }
                    else if (searchh > 0){
                        System.out.println("Valor Inválido");
                    }
                    else if (searchh > 1001){
                        System.out.println("Número de nutricionistas: 1 RT + 1 QT");
                    }
                    else if (search > 50001){
                        Scanner scu = new Scanner (System.in);
                        System.out.print("Número de escolas urbanas no seu município: ");
                        int urb = scu.nextInt();
                        Scanner scr = new Scanner (System.in);
                        System.out.print("Número de escolas rurais no seu município: ");
                        int rur = scr.nextInt();
                        Scanner scre = new Scanner (System.in);
                        System.out.print("Número de regionais no seu município: ");
                        int reg = scre.nextInt();
                        Municipios1 nordesteAMunicipio = new Municipios1(rur, urb, reg);
                        nordesteAMunicipio.exibirPequeno1();
                    }
                    else if (searchh > 900001){
                        Scanner scu = new Scanner (System.in);
                        System.out.print("Número de escolas urbanas no seu município: ");
                        int urb = scu.nextInt();
                        Scanner scr = new Scanner (System.in);
                        System.out.print("Número de escolas rurais no seu município: ");
                        int rur = scr.nextInt();
                        Scanner scre = new Scanner (System.in);
                        System.out.print("Número de regionais no seu município: ");
                        int reg = scre.nextInt();
                        Municipios1 nordesteAMunicipio = new Municipios1(rur, urb, reg);
                        nordesteAMunicipio.exibirMedioGrande1();
                    }
                    else if (searchh <= 900001){
                        Scanner scu = new Scanner (System.in);
                        System.out.print("Número de escolas urbanas no seu município: ");
                        int urb = scu.nextInt();
                        Scanner scr = new Scanner (System.in);
                        System.out.print("Número de escolas rurais no seu município: ");
                        int rur = scr.nextInt();
                        Scanner scre = new Scanner (System.in);
                        System.out.print("Número de regionais no seu município: ");
                        int reg = scre.nextInt();
                        Municipios1 nordesteAMunicipio = new Municipios1(rur, urb, reg);
                        nordesteAMunicipio.exibirMedioGrande1();
                    }
                }
                }
        }
        }
    
        catch(InputMismatchException excecao){
            System.out.println("Valor Inválido");
        }
}
}



