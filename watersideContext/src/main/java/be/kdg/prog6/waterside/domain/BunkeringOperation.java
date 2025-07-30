package be.kdg.prog6.waterside.domain;

public class BunkeringOperation {
    private boolean completed = false;

    public void complete() {
        this.completed = true;
    }

    public boolean isCompleted() {
        return completed;
    }
}
