package questao1B;

public class questao1B{
    public static void main(String[] args) {
        int[] numeros = new int[100];

        for (int i = 0; i < 100; i++) {
            numeros[i] = i + 1;
        }
        for (int i = 99; i >= 0; i--) {
            System.out.println(numeros[i]);
        }
    }
}