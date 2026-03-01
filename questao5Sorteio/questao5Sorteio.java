package questao5Sorteio;

import java.util.Scanner;

public class questao5Sorteio {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int n = teclado.nextInt();

        int[] tickets = new int[n];

        for(int i = 0; i < tickets.length; i++){
            tickets[i] = teclado.nextInt();
        }

        System.out.println("========================");

        for(int i = n - 1; i >= 0; i--){
            System.out.println(tickets[i]);
        }
    }
}