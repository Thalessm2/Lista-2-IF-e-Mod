package Lista2_se_e_mod;

import java.util.Scanner;

public class exe5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num,div2,div3;
        System.out.println("Escreva um numero");
        num =sc.nextInt();
        div2=num%2;
        div3=num%3;
        if (div2==0){
            System.out.println("O numero e divisivel por 2");}
        else if (div3==0) {
            System.out.println("O numero e divisivel por 3");

        }
    }
}
