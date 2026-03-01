package questaodoisVetor;

import java.util.Scanner;

public class questaodoisVetor {
    public static void main (String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[] numeros = new int[10];

        for(int i = 0; i < 10; i++) {
            numeros[i] = teclado.nextInt();
        }

        int x = teclado.nextInt();

        boolean encontrou = false;

        for (int i = 0; i < 10; i++){
            if (numeros[i] == x) {
                encontrou = true;
                break;
            }
        }
        if(encontrou) {
            System.out.print("o número está no vetor:");
        } else {
            System.out.print("o número não está no vetor: ");
        }
    }
}
