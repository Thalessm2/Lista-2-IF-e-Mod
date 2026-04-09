package Lista2_se_e_mod;

import java.util.Scanner;

public class exe8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite 2 numeros");
        int resto = 0;
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        if (n1 % n2 == 0) {
            System.out.println("divisao exata ");
        } else if (n1 % n2 != 0) {
        }

        System.out.println("o resto da divisão é" + n1 % n2);
    }
}
