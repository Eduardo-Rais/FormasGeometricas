import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        File arquivo = new File("input.txt");

        try (Scanner scanner = new Scanner(arquivo)) {
            while (scanner.hasNextLine()) {
                String linha = scanner.nextLine();
                String[] partes = linha.split(" ");

                if (partes.length > 0) {
                    String tipoForma = partes[0];

                    switch (tipoForma.toLowerCase()) {
                        case "quadrado":
                            if (partes.length == 2) {
                                double lado = Double.parseDouble(partes[1]);
                                Quadrado quadrado = new Quadrado(lado);
                                System.out.println("Quadrado - Área: " + quadrado.calcularArea() + ", Perímetro: " + quadrado.calcularPerimetro());
                            } else {
                                System.out.println("Formato inválido para quadrado. Exemplo: 'quadrado 5'");
                            }
                            break;

                        case "triangulo":
                            if (partes.length == 5) {
                                double base = Double.parseDouble(partes[1]);
                                double altura = Double.parseDouble(partes[2]);
                                double lado1 = Double.parseDouble(partes[3]);
                                double lado2 = Double.parseDouble(partes[4]);
                                Triangulo triangulo = new Triangulo(base, altura, lado1, lado2);
                                System.out.println("Triângulo - Área: " + triangulo.calcularArea() + ", Perímetro: " + triangulo.calcularPerimetro());
                            } else {
                                System.out.println("Formato inválido para triângulo. Exemplo: 'triangulo 5 3 4 4'");
                            }
                            break;

                        case "circulo":
                            if (partes.length == 2) {
                                double raio = Double.parseDouble(partes[1]);
                                Circulo circulo = new Circulo(raio);
                                System.out.printf("Círculo - Área: %.2f, Perímetro: %.2f%n", circulo.calcularArea(), circulo.calcularPerimetro());
                            } else {
                                System.out.println("Formato inválido para círculo. Exemplo: 'circulo 5'");
                            }
                            break;

                        default:
                            System.out.println("Tipo de forma desconhecido: " + tipoForma);
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo não encontrado: " + arquivo.getAbsolutePath());
            e.printStackTrace();
        }
        finally {
            System.out.println("Processamento concluído.");
        }
    }
}
