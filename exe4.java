package Lista2_se_e_mod;

import java.util.Scanner;

public class exe4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int ano,atual,result;
        System.out.println("Qual seu ano de nascimento");
        ano= sc.nextInt();
        System.out.println("Qual o ano atual");
        atual= sc.nextInt();
        result=atual-ano;
        System.out.println("Sua idade é "+result);
        if (result>=18){
            System.out.println("Você ja é maior de idade");}
        else{
            System.out.println("Você ainda é menor de idade");}
    }
}
