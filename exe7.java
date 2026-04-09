package Lista2_se_e_mod;

import java.util.Scanner;

public class exe7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite 1 numero");
        int n1 = sc.nextInt();
        if (n1 > 0) {
            System.out.println("positivo");
        } else if (n1 < 0) {
            System.out.println("negativo");
        } else {
            System.out.println("zero");
        }

    }
}
