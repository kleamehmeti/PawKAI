/**
 * A cat that lives indoors or outdoors. Outdoor cats need check-ups more often
 * and pay 10% more for every visit.
 */
public class Cat extends Pet {
	private static final double OUTDOOR_SURCHARGE = 0.10;

	private final boolean indoor;
	
	public Cat(String name, int age, boolean indoor) {
		super(name, age);
		this.indoor = indoor;
	}
	
	@Override
	public String makeSound() {
		return "Meow!";
	}
	
	@Override
	public int getCheckupIntervalMonths() {
		return indoor ? 12 : 6;
	}
	
	/** 10% more if the cat lives outdoors, otherwise nothing extra. */
	@Override
	protected double surchargeFor(VisitType type) {
		if (indoor) {
			return 0;
		}
		return OUTDOOR_SURCHARGE;
	}
}
