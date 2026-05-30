public class Exercicio2Retangulo {
    public static void main(String[] args) {
        // Cria um objeto retangulo.
        Retangulo retangulo = new Retangulo();

        // Define as medidas do retangulo.
        retangulo.largura = 8.5;
        retangulo.altura = 4.0;

        // Exibe a area calculada.
        System.out.println("=== Exercicio 2 - Classe Retangulo ===");
        System.out.println("Largura: " + retangulo.largura);
        System.out.println("Altura: " + retangulo.altura);
        System.out.println("Area: " + retangulo.calcularArea());

        // Explicacao breve dos conceitos usados.
        System.out.println("\nConceitos utilizados:");
        System.out.println("- Metodo com retorno: calcularArea() devolve um valor do tipo double.");
        System.out.println("- Objeto: retangulo guarda o estado de largura e altura.");
    }
}
