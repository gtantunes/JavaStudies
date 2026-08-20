package basicExercises;

import java.util.Locale;
import java.util.Scanner;

public class ex01 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        //Fazer um programa que leia três valores com ponto flutuante de dupla precisão: A, B e C. Em seguida, calcule e
        //mostre:
        //a) a área do triângulo retângulo que tem A por base e C por altura.
        //b) a área do círculo de raio C. (pi = 3.14159)
        //c) a área do trapézio que tem A e B por bases e C por altura.
        //d) a área do quadrado que tem lado B.
        //e) a área do retângulo que tem lados A e B.

        System.out.println("Insira o primeiro número: ");
        float a = sc.nextFloat();
        System.out.println("Insira o segundo número: ");
        float b = sc.nextFloat();
        System.out.println("Insira o terceiro número: ");
        float c = sc.nextFloat();


        double pi = 3.14159;
        float areaTriangulo = a*c/2;
        double areaRaio = (c*c)*pi;
        float areaTrapezio = (a+b)*c/2;
        float areaQuadrado = b*b;
        float areaRetangulo = a*b;

        System.out.printf("Resultado Triangulo: %.3f\n",  areaTriangulo);
        System.out.printf("Resultado Raio: %.3f\n",  areaRaio);
        System.out.printf("Resultado Trapezio: %.3f\n",  areaTrapezio);
        System.out.printf("Resultado Quadrado: %.3f\n",  areaQuadrado);
        System.out.printf("Resultado Retangulo: %.3f\n",  areaRetangulo);










        sc.close();
    }
}
