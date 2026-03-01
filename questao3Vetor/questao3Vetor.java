package questao3Vetor;

import java.util.Scanner;

public class questao3Vetor{
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int[] numeros = new int[15];

        /* Percorre todas as posições do vetor. Em cada posição, lê um número digitado pelo usuário. */
        for(int i = 0; i < numeros.length; i++){
            numeros[i] = teclado.nextInt();
        }
        
        System.out.println("X: ");
        int x = teclado.nextInt();

        /* Lê o número que queremos procurar no vetor. */

        int contador = 0;

        /* Variável que vai armazenar quantas vezes X aparece. */

        for(int i = 0; i < numeros.length; i++) {
            if (numeros[i] == x)
            contador++;

        /*  Percorre todas as posições do vetor. 
        Se o valor da posição for igual a X, aumenta o contador.
        Não usa break, porque precisa verificar o vetor inteiro. */

        }

        System.out.println("O número " + x +  " aparece " + contador + " vezes!");

        }
    }