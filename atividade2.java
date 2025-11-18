import java.util.Scanner;

/**
 * ConversorTemperatura
 * Este algoritmo em Java recebe uma temperatura em Celsius
 * e a converte para Fahrenheit e Kelvin, exibindo os resultados.
 */
class ConversorTemperatura {

    static void main() {
        // Inicializa o Scanner para receber entrada do usuário
        Scanner scanner = new Scanner(System.in);
        double celsius;

        System.out.println("---------------------------------------------");
        System.out.println("    CONVERSOR DE TEMPERATURAS (°C, °F, K)    ");
        System.out.println("---------------------------------------------");

        // Solicita a temperatura em Celsius
        System.out.print("Digite a temperatura em graus Celsius (°C): ");

        // Garante que o usuário digitou um número
        if (scanner.hasNextDouble()) {
            celsius = scanner.nextDouble();
        } else {
            System.out.println("Erro: Entrada inválida. Por favor, digite um valor numérico.");
            scanner.close();
            return; // Encerra o programa em caso de erro de entrada
        }

        // Fecha o Scanner
        scanner.close();

        // --- CÁLCULO DAS CONVERSÕES ---

        // Fórmula para Fahrenheit: (°C × 9/5) + 32
        // Usamos 9.0/5.0 ou 1.8 para garantir uma divisão de ponto flutuante
        double fahrenheit = (celsius * 9.0 / 5.0) + 32;

        // Fórmula para Kelvin: °C + 273.15
        double kelvin = celsius + 273.15;

        // --- APRESENTAÇÃO DOS RESULTADOS ---

        System.out.println("\n=============================================");
        System.out.println("           RESULTADOS DA CONVERSÃO           ");
        System.out.println("=============================================");

        // Exibe a temperatura original em Celsius
        // Usamos %.2f para formatar a saída com duas casas decimais,
        // mas ajustamos para o formato 'X.X' do exemplo, usando %.1f ou %.2f conforme necessário.
        System.out.printf("Temperatura em Celsius: %.1f °C\n", celsius);

        // Exibe a temperatura convertida em Fahrenheit
        System.out.printf("Temperatura em Fahrenheit: %.1f °F\n", fahrenheit);

        // Exibe a temperatura convertida em Kelvin (Kelvin usa 2 casas decimais na constante)
        System.out.printf("Temperatura em Kelvin: %.2f K\n", kelvin);

        System.out.println("=============================================");

    }
}