package questao1D;

public class questao1D {
    public static void main(String[] args) {
        int[] numeros = new int[100];
        for(int i = 0; i < 100; i++){
            numeros[i] = i + 0;
            if (i % 2 == 1) {
                System.out.println(numeros[i]);
            }
        }
    }
}
