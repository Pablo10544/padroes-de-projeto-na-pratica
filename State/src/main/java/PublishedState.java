package main.java;

public class PublishedState implements State {
    @Override
    public void submitForReview(DocumentContext context) {
        System.out.println("Erro: Documento publicado não pode ser enviado para revisão.");
    }

    @Override
    public void approve(DocumentContext context) {
        System.out.println("Erro: Documento já está publicado.");
    }

    @Override
    public void reject(DocumentContext context) {
        System.out.println("Erro: Documento publicado não pode ser rejeitado.");
    }

    @Override
    public String getStatus() {
        return "Publicado";
    }
}
