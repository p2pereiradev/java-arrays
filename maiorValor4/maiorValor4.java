package maiorValor4;

import java.util.Random;

public class maiorValor4{
    public static void main(String[] args) {
       Random random = new Random();

        int[] numeros = new int[20];

        // Preenche o vetor com números aleatórios de 0 a 99
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(100);
            System.out.println("Posição " + i + ": " + numeros[i]);
        }

        // Assume o primeiro como maior
        int maior = numeros[0];

        // Percorre para descobrir o maior
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > maior) {
                maior = numeros[i];
            }
        }

        System.out.println("O maior valor é: " + maior);
    }
}