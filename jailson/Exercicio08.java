package faccat.jailson;

import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalEleitores, votosBrancos, votosNulos, votosValidos;
        double percentuaisBrancos, percentuaisNulos, percentuaisValidos;

        System.out.print("Digite o total de eleitores: ");
        totalEleitores = sc.nextInt();

        System.out.print("Digite o total e votos Brancos: ");
        votosBrancos = sc.nextInt();

        System.out.print("Digite o total de votos Nulos: ");
        votosNulos = sc.nextInt();

        System.out.print("Digite o total de votos Validos: ");
        votosValidos = sc.nextInt();

        percentuaisBrancos = (votosBrancos / totalEleitores) * 100;
        percentuaisNulos = (votosNulos / totalEleitores) * 100;
        percentuaisValidos = (votosValidos / totalEleitores) * 100;

        System.out.printf("""
                ====== TOTAL DE %d VOTOS ======
                | Votos Brancos = %f%%         |
                | Votos Nulos = %f%%           |
                | Votos  Validos = %f%%        |
                ================================
                
    """, totalEleitores,percentuaisBrancos,percentuaisNulos,percentuaisValidos);

        sc.close();
    }
}
