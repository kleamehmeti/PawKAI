/**
 * The kinds of visit the clinic offers, each with a label for people
 * and its base price in lek.
 */
public enum VisitType {
    CHECKUP("Check-up", 2000),
    VACCINATION("Vaccination", 3000),
    TREATMENT("Treatment", 5000);

    private final String label;
    private final double price;

    VisitType(String label, double price) {
        this.label = label;
        this.price = price;
    }

    /** The name a person should see, instead of name() in capitals. */
    public String getLabel() {
        return label;
    }

    /** Returns the base price of this kind of visit. */
    public double getPrice() {
        return price;
    }
}
