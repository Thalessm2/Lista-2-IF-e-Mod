package Lista2_se_e_mod;

import java.util.Scanner;

public class exe1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num, mod;
        System.out.println("escreva um numero");
        num = sc.nextInt();
        mod = num % 2;
        if (mod == 0) {
            System.out.println("seu numero e par");
        } else {
            System.out.println("seu numero e impar");
        }
    }
}


