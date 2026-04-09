package Lista2_se_e_mod;

import java.util.Scanner;

public class exe9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Coloque o valor da compra:");
        double preço = (double)sc.nextInt();
        if (preço > (double)100.0F) {
            double desc = preço * 0.1;
            System.out.println("Desconto aplicado: " + (preço - desc));
        } else {
            System.out.println("Desconto nao aplicado:" + preço);
        }

    }
}
