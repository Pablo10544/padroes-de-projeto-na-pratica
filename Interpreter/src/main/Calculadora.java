public class Calculadora {

    private final InterpretadorExpressoesAritmeticas interpretador;

    public Calculadora(String expressao) {
        interpretador = new InterpretadorExpressoesAritmeticas(expressao);
    }

    public double calcular() {
        return interpretador.interpretar();
    }
}
