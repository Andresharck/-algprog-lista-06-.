import java.util.Scanner;

public class Exercico5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numPrincipais = new int[20];
        int[] par = new int[20];
        int[] impar = new int[20];

        int contPar = 0;
        int contImpar = 0;

        for (int i = 0; i < numPrincipais.length; ++i) {
            System.out.println("Digite um numero: ");
            numPrincipais[i] = sc.nextInt();

            if (numPrincipais[i] % 2 == 0) {
                par[contPar] = numPrincipais[i];
                contPar++;
            } else {
                impar[contImpar] = numPrincipais[i];
                contImpar++;

            }
        }
        for (int num : numPrincipais) {
            System.out.println("Numeros digitados " + num);

        }
        for (int i = 0; i < contPar; i++) {
            System.out.println("Numeros pares " + par[i]);

        }

        for (int i = 0; i < contImpar; i++) {
            System.out.println("Numeros impares" + impar[i]);

        }
    }

}
