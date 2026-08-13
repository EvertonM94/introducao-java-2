package flamingo.aprendendo.introducao;

public class TiposPrimitivos {

    public static void main(String[] args){
        // byte : -128 a 127
        // short : -32.768 a 32.767
        // int : -2 bilhões a 2 bilhões
        //long :  Ocupa 64 bits. Para números inteiros gigantescos (exige um L no fim do número)
        //float: Ocupa 32 bits. Precisão simples (exige um f no fim do número).
        //double: Ocupa 64 bits. Precisão dupla, sendo o padrão para decimais no Java.

        short idade = 32;
        int municipio = 114000000;
        long contaBancaria = 999999999999999999L;
        float salario = 15000.46f;
        double salarioExtra = 25000.99;
        char primeiraLetraDoNome = 'E';
        boolean vaiEstudarNasFerias = false;
        System.out.println(vaiEstudarNasFerias);
        System.out.println("Primeira letra do meu nome é " + primeiraLetraDoNome);
        System.out.println("Pl caiu = " + salarioExtra);
    System.out.println("Minha idade é " + idade);
    System.out.println("São Paulo(SP): Mais de " + municipio + " milhões de moradores.");
    System.out.println("Minha conta bancaria daqui a 5 anos " + contaBancaria);
    System.out.println("Meu salario depois de estudar com Bigas é " + salario);
}
}
