public final class Builder {
    private int quartos = 1;
    private boolean garagem;
    private boolean piscina;

    public Builder quartos(int quartos) {
        if (quartos < 1) {
            throw new IllegalArgumentException("A casa deve ter ao menos um quarto.");
        }
        this.quartos = quartos;
        return this;
    }

    public Builder garagem(boolean garagem) {
        this.garagem = garagem;
        return this;
    }

    public Builder piscina(boolean piscina) {
        this.piscina = piscina;
        return this;
    }

    public Casa build() {
        return new Casa(quartos, garagem, piscina);
    }
}
