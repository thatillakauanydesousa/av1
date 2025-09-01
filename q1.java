import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] notas = new double[8]; // Array para armazenar as 8 notas

        // Entrada das notas
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota do " + (i + 1) + "º Bimestre: ");
            notas[i] = sc.nextDouble();
        }

        // Cálculo das médias semestrais
        double mediaSemestre1 = (notas[0] + notas[1] + notas[2] + notas[3]) / 4;
        double mediaSemestre2 = (notas[4] + notas[5] + notas[6] + notas[7]) / 4;

        // Cálculo da média final
        double mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2;

        // Exibição das médias bimestrais, semestrais e final
        System.out.println("\n--- Resultados ---");
        System.out.println("1º Bimestre: " + notas[0]);
        System.out.println("2º Bimestre: " + notas[1]);
        System.out.println("3º Bimestre: " + notas[2]);
        System.out.println("4º Bimestre: " + notas[3]);
        System.out.println("1º Semestre: " + mediaSemestre1);
        System.out.println("5º Bimestre: " + notas[4]);
        System.out.println("6º Bimestre: " + notas[5]);
        System.out.println("7º Bimestre: " + notas[6]);
        System.out.println("8º Bimestre: " + notas[7]);
        System.out.println("2º Semestre: " + mediaSemestre2);
        System.out.println("Média Final: " + mediaFinal);

        sc.close();
    }
}
