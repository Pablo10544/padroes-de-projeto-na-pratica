package main.java;

public class InReviewState implements State {
    @Override
    public void submitForReview(DocumentContext context) {
        System.out.println("Erro: Documento já está em revisão.");
    }

    @Override
    public void approve(DocumentContext context) {
        System.out.println("Aprovando documento...");
        context.setState(new PublishedState());
    }

    @Override
    public void reject(DocumentContext context) {
        System.out.println("Rejeitando documento e voltando para rascunho...");
        context.setState(new DraftState());
    }

    @Override
    public String getStatus() {
        return "Em Revisão";
    }
}
