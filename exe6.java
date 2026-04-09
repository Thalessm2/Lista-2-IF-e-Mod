package Lista2_se_e_mod;

import java.util.Scanner;

public class exe6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite 2 numeros");
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        if (n1 > n2) {
            System.out.println(n1 + " é o maior ");
        } else if (n2 > n1) {
            System.out.println(n2 + " é o maior ");
        } else {
            System.out.println("Os dois sao iguais");
        }

    }
}
