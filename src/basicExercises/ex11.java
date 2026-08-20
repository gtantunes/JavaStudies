package basicExercises;

import java.util.Locale;
import java.util.Scanner;

public class ex11 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        //Fazer um programa para ler um número N. Depois leia N pares de números e mostre a divisão do primeiro pelo
        //segundo. Se o denominador for igual a zero, mostrar a mensagem "divisao impossivel".

        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            double a = sc.nextDouble();
            double b = sc.nextDouble();
                if (b != 0){
                    double div = a / b;
                    System.out.printf("%.1f\n", div);
                } else{
                    System.out.println("Divisão Impossivel");
                }
        }
        sc.close();
    }
}
