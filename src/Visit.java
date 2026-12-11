
public class Visit {
	private final VisitType type;
	private final int month;
	private final double price;
	
	public Visit(VisitType type, int month, double price) {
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
