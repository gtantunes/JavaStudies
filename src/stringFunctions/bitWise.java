package stringFunctions;

import java.util.Locale;
import java.util.Scanner;

/**
 * Exemplo de operação bitwise AND (&) para testar se um bit específico está "ligado" (1).
 *
 * Como funciona:
 * - mask = 32 em binário é 00100000 (bit na posição 6, contando da direita, começando em 1)
 * - (n & mask) faz um AND bit a bit entre n e mask
 * - Resultado != 0  -> o bit 6 de n está ligado (1)
 * - Resultado == 0  -> o bit 6 de n está desligado (0)
 *
 * Uso comum: verificar flags/permissões guardadas como bits dentro de um único int,
 * sem precisar de vários booleans separados (ex: RWX de permissões, flags de config, etc).
 */

public class bitWise {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int mask = 32; // 00100000 em binário -> testa o 6º bit

        if ((n & mask) != 0) {
            System.out.println("6th bit is true!");
        } else {
            System.out.println("6th bit is false!");
        }
        sc.close();
    }
}