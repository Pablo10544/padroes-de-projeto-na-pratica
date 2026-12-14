package main.java;

public class DraftState implements State {
    @Override
    public void submitForReview(DocumentContext context) {
        System.out.println("Enviando documento para revisão...");
        context.setState(new InReviewState());
    }

    @Override
    public void approve(DocumentContext context) {
        System.out.println("Erro: Documento em rascunho não pode ser aprovado.");
    }

    @Override
    public void reject(DocumentContext context) {
        System.out.println("Erro: Documento em rascunho não pode ser rejeitado.");
    }

    @Override
    public String getStatus() {
        return "Rascunho";
    }
}
