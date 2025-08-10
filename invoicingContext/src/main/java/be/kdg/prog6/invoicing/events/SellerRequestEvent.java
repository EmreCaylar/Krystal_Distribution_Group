package be.kdg.prog6.invoicing.events;

public class SellerRequestEvent {
    String emptyString = "";

    public SellerRequestEvent(String emptyString) {
        this.emptyString = emptyString;
    }

    public String getEmptyString() {
        return emptyString;
    }

    public void setEmptyString(String emptyString) {
        this.emptyString = emptyString;
    }
}
