/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atividade10;
import java.util.Scanner;
/**
 *
 * @author usuario
 */
public class ATIVIDADE10 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int[][] M = new int[3][3];

        int pares = 0;
        int impares = 0;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Digite um numero: ");
                M[i][j] = entrada.nextInt();

                if (M[i][j] % 2 == 0) {
                    pares++;
                } else {
                    impares++;
                }
            }
        }

        System.out.println("\nMatriz:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(M[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("\n -----Quantidade de pares: " + pares);
        System.out.println("====================================");
        System.out.println("------Quantidade de impares: " + impares);

        entrada.close();
    }
}
