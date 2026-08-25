package basicExercises;

import java.util.Locale;
import java.util.Scanner;

public class comandosEcoeficientesOptim {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        //explanation rápida sobre comandos e coeficientes otimizados.

        double a, b, c, delta;

        System.out.println("Digite os coeficientes: ");
        a = sc.nextDouble();
        b = sc.nextDouble();
        c = sc.nextDouble();

        delta = b * b - 4 * a * c;
        System.out.println("Resultado: " + delta);

        sc.close();
    }
}
