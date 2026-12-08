public class Cat extends Pet {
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
	
	@Override
	public double calculatePrice(VisitType type) {
		return type.getPrice();
	}
}
