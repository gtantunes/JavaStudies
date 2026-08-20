package basicExercises;

import java.util.Locale;
import java.util.Scanner;

public class ex09 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        //Leia um valor inteiro N. Este valor será a quantidade de valores inteiros X que serão lidos em seguida.
        //Mostre quantos destes valores X estão dentro do intervalo [10,20] e quantos estão fora do intervalo, mostrando
        //essas informações conforme exemplo (use a palavra "in" para dentro do intervalo, e "out" para fora do intervalo).

        int n = sc.nextInt();
        for (int i = 0; i <= n; i++) {
            int x = sc.nextInt();
            if (x <9 || x>21) {
                System.out.println("Out");
            } else {
                System.out.println("In");
            }
        }
        sc.close();
    }
}
