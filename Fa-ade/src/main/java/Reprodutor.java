public class Reprodutor {
    private String filmeAtual;

    public void reproduzir(String filme) {
        if (filme == null || filme.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nome do filme.");
        }
        filmeAtual = filme;
    }

    public void parar() {
        filmeAtual = null;
    }

    public String getFilmeAtual() {
        return filmeAtual;
    }

    public boolean isReproduzindo() {
        return filmeAtual != null;
    }
}
