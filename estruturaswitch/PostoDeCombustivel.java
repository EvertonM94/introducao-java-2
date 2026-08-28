package flamingo.aprendendo.basico.estruturaswitch;

import java.util.Scanner;

public class PostoDeCombustivel {
    public static void main(String[] args) {
        byte tipoCombustivel;
        double litros, preco;

        Scanner sc = new Scanner(System.in);

        System.out.printf("""
                Qual o tipo de combustivel?
                
                1) Gasolina
                2) Etanol
                3) Diesel
                """);
        tipoCombustivel = sc.nextByte();

        switch (tipoCombustivel) {
            case 1:
                System.out.println("Quantos litros de gasolina ? ");
                litros = sc.nextDouble();
                preco = litros * 5.89;

                System.out.printf("Preço Total do cmobustivel é R$%f ", preco);
                break;
            case 2:
                System.out.println("Quantos litros de Etanol? ");
                litros = sc.nextDouble();
                preco = litros * 3.99;

                System.out.printf("Preço Total do cmobustivel é R$%f ", preco);
                break;
            case 3:
                System.out.println("Quantos litros de Etanol? ");
                litros = sc.nextDouble();
                preco = litros * 3.99;

                System.out.printf("Preço Total do cmobustivel é R$%f ", preco);
                break;
            default:
                System.out.println("Não Existe essa opção!");
                break;

        }

        sc.close();
    }
}
