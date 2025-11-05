import java.util.Scanner;
public class Avaliacao_01 {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // Receber as 8 notas anuais
            System.out.println("Digite as 8 notas anuais do aluno:");
            double[] notas = new double[8];
            for (int i = 0; i < 8; i++) {
                System.out.print("Nota " + (i + 1) + ": ");
                notas[i] = scanner.nextDouble();
            }

            // Calcular médias bimestrais e semestrais
            double media1oBimestre = (notas[0] + notas[1]) / 2.0;
            double media2oBimestre = (notas[2] + notas[3]) / 2.0;
            double media1Semestre = (media1oBimestre + media2oBimestre) / 2.0;

            double media3oBimestre = (notas[4] + notas[5]) / 2.0;
            double media4oBimestre = (notas[6] + notas[7]) / 2.0;
            double media2Semestre = (media3oBimestre + media4oBimestre) / 2.0;

            // Calcular média final
            double mediaFinal = (media1Semestre + media2Semestre) / 2.0;

            // Apresentar resultados
            System.out.println("\n------- Resultados -------");
            System.out.println("1o Bimestre: " + String.format("%.1f", media1oBimestre));
            System.out.println("2o Bimestre: " + String.format("%.1f", media2oBimestre));
            System.out.println("1o Semestre: " + String.format("%.1f", media1Semestre));
            System.out.println("----------------------");
            System.out.println("3o Bimestre: " + String.format("%.1f", media3oBimestre));
            System.out.println("4o Bimestre: " + String.format("%.1f", media4oBimestre));
            System.out.println("2o Semestre: " + String.format("%.1f", media2Semestre));
            System.out.println("----------------------");
            System.out.println("Média Final: " + String.format("%.1f", mediaFinal));

            scanner.close();
        }
    }

