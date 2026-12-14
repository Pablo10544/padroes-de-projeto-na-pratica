package test.java;

import main.java.DocumentContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DocumentStateTest {
    private DocumentContext context;

    @BeforeEach
    public void setUp() {
        context = new DocumentContext();
    }

    @Test
    public void testInitialStateIsDraft() {
        assertEquals("Rascunho", context.getStatus());
    }

    @Test
    public void testSubmitForReviewChangesStateToInReview() {
        context.submitForReview();
        assertEquals("Em Revisão", context.getStatus());
    }

    @Test
    public void testApproveFromInReviewChangesStateToPublished() {
        context.submitForReview();
        context.approve();
        assertEquals("Publicado", context.getStatus());
    }

    @Test
    public void testRejectFromInReviewChangesStateToDraft() {
        context.submitForReview();
        context.reject();
        assertEquals("Rascunho", context.getStatus());
    }

    @Test
    public void testCannotApproveFromDraft() {
        // Deve apenas imprimir erro no console, não muda o estado
        context.approve();
        assertEquals("Rascunho", context.getStatus());
    }

    @Test
    public void testCannotSubmitForReviewFromPublished() {
        context.submitForReview();
        context.approve();
        context.submitForReview();
        assertEquals("Publicado", context.getStatus());
    }
}
