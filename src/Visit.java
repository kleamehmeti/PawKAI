/** One recorded visit: its type, the month it happened and the price that was paid **/
public class Visit {
	private final VisitType type;
	private final int month;
	private final double price;

	/** Creates a visit that can never be changed after it is created **/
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
	
	/** Returns the type of visit **/
	public VisitType getType() {
		return type;
	}

	/** Returns the month number of the visit **/
	public int getMonth() {
		return month;
	}

	/** Returns the price that was paid **/
	public double getPrice() {
		return price;
	}

	/** Returns text like "CHECKUP in month 3 - 2400.00 lek" **/
	@Override
	public String toString() {
		return type + " in month " + month + " - " + String.format("%.2f", price) + " lek";
	}
}
