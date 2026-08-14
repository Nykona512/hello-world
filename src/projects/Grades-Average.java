package org.example;

import java.util.Scanner;

public class Avg_grades {
    public static void main(String[] args) {

        Scanner reader = new Scanner(System.in);

        String[] names = new String[5];

        Double[] averages = new Double[5];

        for (int i = 0; i < 5; i++) {

            System.out.println("Digite o nome completo do aluno " + (i + 1) + ": ");

            names[i] = reader.nextLine();
            
        }
        
        for (int i = 0; i < 5; i++) {
    
            Double total = 0.0;
    
            for (int j = 0; j < 3; j++) {

                System.out.println("Digite a nota " + (j + 1) + " de " + names[i] + ": ");

                Double grades = reader.nextDouble();

                total += grades;
            }
        
            total = (total / 3);

            averages[i] = total;

        }
    
        for (int i = 0; i < 5; i++) {

            System.out.printf("%s: %.2f%n", names[i], averages[i]);
            
        }
    }
}