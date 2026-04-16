public class opa {
    public static void main(String[] args) {
        double nota = 8.5;

        if (nota < 0 || nota > 10) {
            System.out.println("Nota inválida");
            return;
        }

        if (nota >= 9.0) {
            System.out.println("Excelente");
        } else if (nota >= 7.0) {
            System.out.println("Bom");
        } else if (nota >= 5.0) {
            System.out.println("Recuperação");
        } else {
            System.out.println("Reprovado");
        }
    }
}