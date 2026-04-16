public class salve {
    public static void main(String[] args) {
        int[] numeros = {10, -5, 20, 30, -2, 50};
        int total = 0;

        for (int numero : numeros) {
            if (numero > 0) {
                total += numero;
            }
        }

        System.out.println("O resultado da soma é: " + total);
    }
}
