package flamingo.aprendendo.basico;

public class OperadoresParte05 {
    public static void main(String[] args) {
        // Operadores de atribuição

        /*
        * = atribuição simples
        * += soma e atribuir
        * -= subtração e atribuir
        * *= Multiplicação e atribuição
        * /= divisão e atribuição
        * %= resto da divisão e atribuição
         */

        double totalCompra = 0;

        totalCompra += 100;
        totalCompra += 250;
        totalCompra += 150;

        totalCompra /= 4;

        System.out.printf("Total da compra = %.2f", totalCompra);
    }
}
