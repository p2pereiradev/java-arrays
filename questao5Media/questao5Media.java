package questao5Media;

import java.util.Scanner;

public class questao5Media {
    public static void main(String[] atgs){
        Scanner teclado = new Scanner(System.in);
        
        int n = teclado.nextInt();

        double[] notas = new double[n];
        double soma = 0;

        for(int i = 0; i < notas.length; i++){
            notas[i] = teclado.nextDouble();
            soma += notas[i];
        }
        
        double media = soma / n;
        
        int contador = 0;

        for(int i = 0; i < notas.length; i++){
            if (notas[i] >= media) {
                contador++;
            }
        }
        System.out.println(media);
        System.out.println(contador);
    }
}
