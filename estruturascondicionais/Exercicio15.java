package flamingo.aprendendo.basico.exercicios.estruturascondicionais;

public class Exercicio15 {
    public static void main(String[] args) {

        byte numero = -9;
        String categoria;

        if(numero >=0) {
            categoria = "Numero Positivo";
        } else {
            categoria = "Numero Negativo";
        }
        System.out.println(categoria);
    }
}
