package Lista2_se_e_mod;

import java.util.Scanner;

public class exe3 {
    public static void main(String[] args) {
        int num, resultado ;
        Scanner sc= new Scanner(System.in);
        System.out.println("diga-me um numero ");
        num = sc.nextInt();
    resultado=num % 5;
    if (resultado==0){
        System.out.println("o numero e multiplo de cinco");}
    else {
        System.out.println("o numero nao e multiplo de cinco ");}

    }
}
