/**
 * A dog. Its weight affects the price, its age the check-up interval.
 */
public class Dog extends Pet {
    private static final double LARGE_DOG_KG = 25;
    private static final double LARGE_DOG_SURCHARGE = 0.20;
    private static final int OLD_DOG_AGE = 7;
    private static final int OLD_DOG_CHECKUP_MONTHS = 6;
    private static final int YOUNG_DOG_CHECKUP_MONTHS = 12;

    private final double weight;

    public Dog(String name, int age, double weight) {
        super(name, age);
        if (weight <= 0) {
            throw new IllegalArgumentException("The dog's weight must be greater than 0: " + weight);
        }
        this.weight = weight;
    }

    @Override
    public String makeSound() {
        return "Ham ham!";
    }

    /** 6 months if the dog is older than 7, otherwise 12. */
    @Override
    public int getCheckupIntervalMonths() {
        if (getAge() > OLD_DOG_AGE) {
            return OLD_DOG_CHECKUP_MONTHS;
        }
        return YOUNG_DOG_CHECKUP_MONTHS;
    }

    /** The base price, plus 20% if the dog weighs more than 25 kg. */
    @Override
    public double calculatePrice(VisitType type) {
        double price = type.getPrice();
        if (weight > LARGE_DOG_KG) {
            price = price * (1 + LARGE_DOG_SURCHARGE);
        }
        return price;
    }
}
