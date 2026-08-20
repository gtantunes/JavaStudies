package basicExercises;

import java.util.Locale;
import java.util.Scanner;

public class ex07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        //Um Posto de combustíveis deseja determinar qual de seus produtos tem a preferência de seus clientes. Escreva
        //um algoritmo para ler o tipo de combustível abastecido (codificado da seguinte forma: 1.Álcool 2.Gasolina 3.Diesel
        //4.Fim). Caso o usuário informe um código inválido (fora da faixa de 1 a 4) deve ser solicitado um novo código (até
        //que seja válido). O programa será encerrado quando o código informado for o número 4. Deve ser escrito a
        //mensagem: "MUITO OBRIGADO" e a quantidade de clientes que abasteceram cada tipo de combustível, conforme
        //exemplo.

        System.out.println("Posto de Gasolina\nInforme o combustível abastecido dentre as opções abaixo, ou digite 4 para terminar o seu pedido.\n1- Álcool\n2- Gasolina\n3- Diesel");

        int alcool = 0;
        int gasolina = 0;
        int diesel = 0;
        int option = 0;

        while(option !=4){
            option = sc.nextInt();
            if(option == 1){
                alcool += 1;
            }
            else if(option == 2){
                gasolina += 1;
            }
            else if(option == 3){
                diesel += 1;
            }
            else if(option <1 || option >4){
                System.out.println("Invalido. Digite novamente. ");
            }
        }
        System.out.printf("MUITO OBRIGADO.\nAlcool: " + alcool +"\nGasolina: " + gasolina + "\nDiesel: " + diesel);

        sc.close();
    }
}
