package basicExercises;

import java.util.Locale;
import java.util.Scanner;

public class ex14 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        //Fazer um programa para ler um número inteiro positivo N. O programa deve então mostrar na tela N linhas,
        //começando de 1 até N. Para cada linha, mostrar o número da linha, depois o quadrado e o cubo do valor, conforme
        //exemplo.

        int n = sc.nextInt();
        for (int i = 1; i <= n; i++){
            int quad = i*i;
            int cube = i*i*i;
            System.out.printf("%d %d %d\n", i, quad, cube);
        }
        sc.close();
    }
}
