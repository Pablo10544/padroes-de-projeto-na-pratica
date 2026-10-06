package main.java;

public interface State {
    void submitForReview(DocumentContext context);
    void approve(DocumentContext context);
    void reject(DocumentContext context);
    String getStatus();
}
