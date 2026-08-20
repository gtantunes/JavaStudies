package basicExercises;

import java.util.Locale;
import java.util.Scanner;
//receber um número, e realizar todas as 4 operações de 1 a 10. ex 1+1 1x1 1/1 1-1

public class ex03 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();

        System.out.println("Somas: ");

        for (int i = 1; i < 11; i++) {
            int resultSoma = x + i;
            System.out.println(x + "+" + i + "=" + resultSoma);
        }

        System.out.println("Subtracao: ");

        for (int i = 1; i < 11; i++) {
            int resultSub = x - i;
            System.out.println(x + "-" + i + "=" + resultSub);
        }

        System.out.println("Multiplicacao: ");

        for (int i = 1; i < 11; i++) {
            float resultMulti = x * i;
            System.out.println(x + "*" + i + "=" + resultMulti);
        }

        System.out.println("Divisao: ");

        for (int i = 1; i < 11; i++) {
            float resultDiv =0;
            System.out.println(x + "/" + i + "=" + resultDiv);
        }

        sc.close();
    }
}
