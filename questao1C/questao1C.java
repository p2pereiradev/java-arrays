package questao1C;

public class questao1C {
    public static void main(String[]args) {
        int[] numeros = new int[100];
        for (int i = 0; i < 100; i++) {
            numeros[i] = i + 0;
            if (i % 2 == 0) {
                System.out.println(numeros[i]);
            }
        }
    }
}
