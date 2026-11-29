/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atividade8;
import java.util.Scanner;
/**
 *
 * @author usuario
 */
public class ATIVIDADE8 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double[][] M = new double[2][5];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("Digite um valor: ");
                M[i][j] = entrada.nextDouble();
            }
        }

        System.out.println("\n-----Matriz:");

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(M[i][j] + "\t");
            }
            System.out.println();
        }

        entrada.close();
    }
}

