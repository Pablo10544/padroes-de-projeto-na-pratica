public class Iluminacao {
    private int intensidade = 100;

    public void ajustarIntensidade(int intensidade) {
        if (intensidade < 0 || intensidade > 100) {
            throw new IllegalArgumentException("A intensidade deve estar entre 0 e 100.");
        }
        this.intensidade = intensidade;
    }

    public int getIntensidade() {
        return intensidade;
    }
}
