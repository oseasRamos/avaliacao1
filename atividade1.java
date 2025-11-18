import java.util.Scanner;

/**
 * SistemaEscolar
 * * Este algoritmo em Java simula o cálculo de médias escolares.
 * Ele recebe 8 notas anuais e calcula as médias bimestrais,
 * semestrais e a média final.
 */
class SistemaEscolar {

    public static void main(String[] args) {
        // Inicializa o Scanner para receber entrada do usuário
        Scanner scanner = new Scanner(System.in);

        // Array para armazenar as 8 notas anuais
        double[] notas = new double[8];

        // Nomes para as notas para facilitar a entrada de dados pelo usuário
        String[] nomeNotas = {
                "1ª Nota Anual", "2ª Nota Anual", // 1º Bimestre
                "3ª Nota Anual", "4ª Nota Anual", // 2º Bimestre
                "5ª Nota Anual", "6ª Nota Anual", // 3º Bimestre
                "7ª Nota Anual", "8ª Nota Anual"  // 4º Bimestre
        };

        System.out.println("---------------------------------------------");
        System.out.println("    SIMULADOR DE CÁLCULO DE MÉDIAS ESCOLARES ");
        System.out.println("---------------------------------------------");

        // Loop para coletar as 8 notas
        for (int i = 0; i < 8; i++) {
            System.out.printf("Digite a %s (entre 0.0 e 10.0): ", nomeNotas[i]);
            // Validação simples para garantir que a entrada seja um número
            if (scanner.hasNextDouble()) {
                notas[i] = scanner.nextDouble();
                // Opcional: Adicionar validação de faixa de notas (0-10)
            } else {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                scanner.next(); // Limpa a entrada inválida
                i--; // Repete a iteração atual
            }
        }

        // Fecha o Scanner após a coleta de todos os dados
        scanner.close();

        // --- 1. CÁLCULO DAS MÉDIAS BIMESTRAIS ---

        // 1º Bimestre: Média das 1ª e 2ª notas (índices 0 e 1)
        double mediaBimestral1 = (notas[0] + notas[1]) / 2.0;

        // 2º Bimestre: Média das 3ª e 4ª notas (índices 2 e 3)
        double mediaBimestral2 = (notas[2] + notas[3]) / 2.0;

        // 3º Bimestre: Média das 5ª e 6ª notas (índices 4 e 5)
        double mediaBimestral3 = (notas[4] + notas[5]) / 2.0;

        // 4º Bimestre: Média das 7ª e 8ª notas (índices 6 e 7)
        double mediaBimestral4 = (notas[6] + notas[7]) / 2.0;


        // --- 2. CÁLCULO DAS MÉDIAS SEMESTRAIS ---

        // 1º Semestre: Média do 1º e 2º Bimestres
        double mediaSemestral1 = (mediaBimestral1 + mediaBimestral2) / 2.0;

        // 2º Semestre: Média do 3º e 4º Bimestres
        double mediaSemestral2 = (mediaBimestral3 + mediaBimestral4) / 2.0;


        // --- 3. CÁLCULO DA MÉDIA FINAL ---

        // Média Final: Média do 1º e 2º Semestres
        double mediaFinal = (mediaSemestral1 + mediaSemestral2) / 2.0;

        // --- 4. APRESENTAÇÃO DOS RESULTADOS ---

        System.out.println("\n=============================================");
        System.out.println("         RELATÓRIO DE MÉDIAS ANUAIS           ");
        System.out.println("=============================================");

        // Resultados do 1º Semestre
        System.out.println("\nPRIMEIRO SEMESTRE:");
        System.out.printf("  1º Bimestre: %.1f\n", mediaBimestral1);
        System.out.printf("  2º Bimestre: %.1f\n", mediaBimestral2);
        System.out.printf("  Média Semestral 1: %.1f\n", mediaSemestral1);

        System.out.println("---------------------------------------------");

        // Resultados do 2º Semestre
        System.out.println("SEGUNDO SEMESTRE:");
        System.out.printf("  3º Bimestre: %.1f\n", mediaBimestral3);
        System.out.printf("  4º Bimestre: %.1f\n", mediaBimestral4);
        System.out.printf("  Média Semestral 2: %.1f\n", mediaSemestral2);

        System.out.println("---------------------------------------------");

        // Resultado Final
        System.out.printf("  Média Final: %.1f\n", mediaFinal);
        System.out.println("=============================================");

    }
}
