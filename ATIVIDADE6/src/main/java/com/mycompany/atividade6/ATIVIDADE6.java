/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atividade6;
import java.util.Scanner;
/**
 *
 * @author usuario
 */
public class ATIVIDADE6 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int[] A = new int[6];
        int[] B = new int[6];

        for (int i = 0; i < 6; i++) {
            System.out.print("Digite um numero: ");
            A[i] = entrada.nextInt();

            if (A[i] % 2 == 0) {
                B[i] = 1;
            } else {
                B[i] = 0;
            }
        }

        System.out.println("\n=====Vetor A:");
        for (int i = 0; i < 6; i++) {
            System.out.print(A[i] + " ");
        }

        System.out.println("\n==========Vetor B:");
        for (int i = 0; i < 6; i++) {
            System.out.print(B[i] + " ");
        }

        entrada.close();
    }
}

