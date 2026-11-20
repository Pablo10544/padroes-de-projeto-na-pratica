public final class Casa {
    private final int quartos;
    private final boolean garagem;
    private final boolean piscina;

    Casa(int quartos, boolean garagem, boolean piscina) {
        if (quartos < 1) {
            throw new IllegalArgumentException("A casa deve ter ao menos um quarto.");
        }
        this.quartos = quartos;
        this.garagem = garagem;
        this.piscina = piscina;
    }

    public int getQuartos() {
        return quartos;
    }

    public boolean temGaragem() {
        return garagem;
    }

    public boolean temPiscina() {
        return piscina;
    }
}
