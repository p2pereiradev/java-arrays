package menorValor4;

import java.util.Random;

public class menorValor4 {
    public static void main(String[] args){
        Random random = new Random();

        int[] num = new int[20];

        for (int i = 0; i < num.length; i++){
            num[i] = random.nextInt(41) - 20;
            System.out.println("Pos. " + i + ":" + num[i]);
        }
        int menor = 0;

        for(int i = 1; i < num.length; i++){
            if (num[i] < menor) {
                menor = num[i];
            }
            System.out.println("menor número: " + menor);
        }
    }
}
