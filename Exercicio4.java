public class Exercicio4 {
    public static void main(String[] args) {
        char[] caracteres = { 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j' };

        int cont = 0;

        for (char letras : caracteres) {
            if (letras != 'a' && letras != 'e' && letras != 'i' && letras != 'o' && letras != 'u') {
                System.out.println(letras);
                cont += 1;

                System.out.println("A quantiodade total de consoantes é: "+ cont);

            }

        }
    }
}
