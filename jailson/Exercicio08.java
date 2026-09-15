package faccat.jailson;

import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double votosBrancos, votosNulos, votosValidos;
        double percentuaisBrancos, percentuaisNulos, percentuaisValidos;

        System.out.print("Digite o total de eleitores: ");
        double totalEleitores = sc.nextDouble();

        System.out.print("Digite o total e votos Brancos: ");
        votosBrancos = sc.nextDouble();

        System.out.print("Digite o total de votos Nulos: ");
        votosNulos = sc.nextDouble();

        System.out.print("Digite o total de votos Validos: ");
        votosValidos = sc.nextDouble();

        percentuaisBrancos = votosBrancos * 100.0 / totalEleitores;
        percentuaisNulos = (double) (votosNulos / totalEleitores) * 100;
        percentuaisValidos = (double) (votosValidos / totalEleitores) * 100;

        System.out.println("O percenteual de votos Brancos são: " + percentuaisBrancos);
        System.out.println("O percentual de votos Nulos são: " + percentuaisNulos);
        System.out.println("O percentual de votos Validos são: " + percentuaisValidos);

        sc.close();
    }
}
