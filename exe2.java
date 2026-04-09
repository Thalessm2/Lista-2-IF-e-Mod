package Lista2_se_e_mod;

import java.util.Scanner;

public class exe2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int nota1,nota2, media;
        System.out.println("qual e a nota do aluno?");
        nota1= sc.nextInt();
        nota2= sc.nextInt();
        media=(nota1+nota2) / 2;
        if (media >= 7) {
            System.out.println("esta aprovado ");}
        else {System.out.println("voce esta reprovado ");
        }

    }
}
