package basicExercises;

import java.util.Locale;
import java.util.Scanner;

public class ex10 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        //Leia 1 valor inteiro N, que representa o número de casos de teste que vem a seguir. Cada caso de teste consiste
        //de 3 valores reais, cada um deles com uma casa decimal. Apresente a média ponderada para cada um destes
        //conjuntos de 3 valores, sendo que o primeiro valor tem peso 2, o segundo valor tem peso 3 e o terceiro valor tem
        //peso 5.

        int n = sc.nextInt();

        for (int i = 0; i <= n; i++) {
            double a = sc.nextDouble();
            int Pa = 2;
            double b = sc.nextDouble();
            int Pb = 3;
            double c = sc.nextDouble();
            int Pc = 5;
            double soma_valores = (a * Pa) + (b * Pb) + (c * Pc);
            double soma_pesos = Pa + Pb + Pc;

            double media = soma_valores / soma_pesos;
            System.out.printf("MEDIA = %.1f\n", media);
        }

        sc.close();
    }
}
