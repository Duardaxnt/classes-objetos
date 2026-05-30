/**
 * Classe que representa um retangulo.
 * Possui atributos de dimensao e um metodo para calcular sua area.
 */
public class Retangulo {
    double largura;
    double altura;

    /**
     * Calcula a area do retangulo.
     *
     * @return area calculada pela multiplicacao da largura pela altura
     */
    public double calcularArea() {
        return largura * altura;
    }
}
