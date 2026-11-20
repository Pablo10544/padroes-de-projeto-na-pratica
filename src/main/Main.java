public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        Casa casa = new Builder()
                .quartos(3)
                .garagem(true)
                .piscina(false)
                .build();

        Diretor diretor = new Diretor(new Builder());
        Casa simples = diretor.simples();
        Casa completa = diretor.completa();
    }
}
