public class Exercicio3 {
    public static void main(String[] args) {
        Double[] notas = { 10.0, 9.9, 8.6, 6.6 };
        double soma = 0;

        for (double num : notas) {
            soma += num;
            System.out.println("notas:" + num);

        }
        double media = soma /notas.length;
        System.out.println("soma das notas "+ notas +"E a media é " + media);

    }

}
