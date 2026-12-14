package main.java;

public class DocumentContext {
    private State currentState;

    public DocumentContext() {
        // Estado inicial
        this.currentState = new DraftState();
    }

    public void setState(State state) {
        this.currentState = state;
    }

    public void submitForReview() {
        currentState.submitForReview(this);
    }

    public void approve() {
        currentState.approve(this);
    }

    public void reject() {
        currentState.reject(this);
    }

    public String getStatus() {
        return currentState.getStatus();
    }
}
