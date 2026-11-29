/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atividade9;
import java.util.Random;
/**
 *
 * @author usuario
 */
public class ATIVIDADE9 {

    public static void main(String[] args) {

        Random aleatorio = new Random();

        int[][] M = new int[4][4];
        int maior = 0;
        int linha = 0;
        int coluna = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                M[i][j] = aleatorio.nextInt(10);

                if (M[i][j] > maior) {
                    maior = M[i][j];
                    linha = i;
                    coluna = j;
                }
            }
        }

        System.out.println("Matriz:");

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(M[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println("\n=============");
        System.out.println("Maior numero: " + maior);
        System.out.println("=================");
        System.out.println("Linha: " + linha);
        System.out.println("===================");
        System.out.println("Coluna: " + coluna);
        System.out.println("===============");
        
    }
}
