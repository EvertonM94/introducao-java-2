package faccat.jailson;

import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {
        byte dias, meses, idade;
        int diasDeVida;

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite sua idade para descobrir quantos dias vc ja viveu: ");
        idade = sc.nextByte();

        System.out.println("Quantos meses adicionais? ");
        meses = sc.nextByte();

        System.out.println("Quantos dias adicionais? ");
        dias = sc.nextByte();

        diasDeVida = (idade * 365) + (meses * 30) + dias;

        System.out.printf("Você tem %d anos = %d dias de vida.", idade, diasDeVida);






        //
        sc.close();
    }
}
