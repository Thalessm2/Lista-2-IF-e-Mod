package Lista2_se_e_mod;

import java.util.Scanner;

public class exe10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Coloque sua senha:");
        int senha = sc.nextInt();
        if (senha == 1234) {
            System.out.println("Acesso Permitido");
        } else {
            System.out.println("Acesso Negado");
        }

    }
}
