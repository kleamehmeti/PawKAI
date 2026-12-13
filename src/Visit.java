
public class Visit {
	private final VisitType type;
	private final int month;
	private final double price;
	
	public Visit(VisitType type, int month, double price) {
		if (type == null) {
			throw new IllegalArgumentException("Visit type cannot be null.");
		}
		if (month < 1) {
			throw new IllegalArgumentException("Month must be at least 1.");
		}
		if (price < 0) {
			throw new IllegalArgumentException("Price cannot be negative.");
		}
		this.type = type;
		this.month = month;
		this.price = price;
	}
	
	public VisitType getType() {
		return type;
	}
	
	public int getMonth() {
		return month;
	}
	
	public double getPrice() {
		return price;
	}
	
	@Override
	public String toString() {
		return type + " in month " + month + " - " + String.format("%.2f", price) + " lek";
	}
}
