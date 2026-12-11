/**
 * A rabbit. It needs check-ups more often than other pets, and its treatments cost extra.
 */
public class Rabbit extends Pet {
    private static final int CHECKUP_MONTHS = 4;
    private static final double TREATMENT_SURCHARGE = 0.30;

    public Rabbit(String name, int age) {
        super(name, age);
    }

    @Override
    public String makeSound() {
        return "Squeak squeak!";
    }

    /** Rabbits need a check-up every 4 months. */
    @Override
    public int getCheckupIntervalMonths() {
        return CHECKUP_MONTHS;
    }
 
    /** 30% more if the visit is a treatment, otherwise nothing extra. */
    @Override
    protected double surchargeFor(VisitType type) {
        if (type == VisitType.TREATMENT) {
            return TREATMENT_SURCHARGE;
        }
        return 0;
    }
}