import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Parent class of every animal. Holds the id, the name, the age and the visits,
 * and declares the methods each animal does its own way.
 */
public abstract class Pet {
    private static int lastNumberIssued = 1000;

    private final String id;
    private final String name;
    private final int age;
    private final List<Visit> visits = new ArrayList<>();

    /** Protected: only a subclass (Dog, Cat, Rabbit) can build a pet, through super(...). */
    protected Pet(String name, int age) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("The pet's name cannot be empty.");
        }
        if (age < 0) {
            throw new IllegalArgumentException("The pet's age cannot be negative: " + age);
        }
        lastNumberIssued++;
        this.id = "P-" + lastNumberIssued;
        this.name = name.trim();
        this.age = age;
    }

    /** The animal's sound. Each subclass returns its own. */
    public abstract String makeSound();

    /** How many months may pass between two check-ups. */
    public abstract int getCheckupIntervalMonths();

    /**
     * The price of one visit of the given type for this animal:
     * the base price of the type, plus the surcharge this animal adds.
     * Final: every animal prices a visit with the same steps and changes only surchargeFor.
     */
    public final double calculatePrice(VisitType type) {
        return type.getPrice() * (1 + surchargeFor(type));
    }

    /**
     * Hook: the extra share this animal pays for a visit of the given type,
     * for example 0.20 for 20% more. No surcharge unless a subclass says otherwise.
     */
    protected double surchargeFor(VisitType type) {
        return 0;
    }

    /**
     * Creates a visit priced with calculatePrice(type), adds it to the list and returns it.
     * Final: every animal records visits the same way.
     */
    public final Visit addVisit(VisitType type, int month) {
        if (type == null) {
            throw new IllegalArgumentException("The visit type is required.");
        }
        if (month < 1) {
            throw new IllegalArgumentException("The month must be 1 or more: " + month);
        }
        Visit visit = new Visit(type, month, calculatePrice(type));
        visits.add(visit);
        return visit;
    }

    /**
     * Finds the last check-up. Returns true if the pet has never had one
     * or if getCheckupIntervalMonths() months have passed since it.
     */
    public final boolean isCheckupDue(int currentMonth) {
        Visit lastCheckup = null;
        for (Visit visit : visits) {
            if (visit.getType() == VisitType.CHECKUP
                    && (lastCheckup == null || visit.getMonth() > lastCheckup.getMonth())) {
                lastCheckup = visit;
            }
        }
        if (lastCheckup == null) {
            return true;
        }
        return currentMonth - lastCheckup.getMonth() >= getCheckupIntervalMonths();
    }

    /** Adds up the prices of all visits. */
    public final double getTotalCost() {
        double total = 0;
        for (Visit visit : visits) {
            total += visit.getPrice();
        }
        return total;
    }

    /** The pet's own number, for example "P-1001". */
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    /** Returns a read-only copy of the list, so nobody outside can change it. */
    public List<Visit> getVisits() {
        return List.copyOf(visits);
    }

    /** Two pets are the same pet when their ids match, whatever else is the same. */
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Pet)) {
            return false;
        }
        Pet that = (Pet) other;
        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    /** For example "Dog Rex (9 years)". */
    @Override
    public String toString() {
        return getClass().getSimpleName() + " " + name + " (" + age + " years)";
    }
}
