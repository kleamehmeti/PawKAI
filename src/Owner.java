import java.util.ArrayList;
import java.util.List;

public class Owner {
	private final String name;
	private final String phone;
	private final List<Pet> pets = new ArrayList<>();
	
	public Owner(String name, String phone) {
		if (name == null || name.isBlank()) {
			throw new IllegalArgumentException("Name is required.");
		}
		if (phone == null) {
			throw new IllegalArgumentException("Phone number is required.");
		}
		this.name = name;
		this.phone = phone;
	}
	
	public void addPet(Pet pet) {
		if (pet == null) {
			throw new IllegalArgumentException("Pet cannot be null.");
		}
		pets.add(pet);
	}
	
	public Pet findPet(String petName) {
		if (petName == null) {
			throw new IllegalArgumentException("The pet name is required.");
		}
		for (Pet pet : pets) {
			if (pet.getName().equalsIgnoreCase(petName)) {
				return pet;
			}
		}
		throw new IllegalArgumentException("No pet called: " + petName);
	}
	
	public double getBill() {
		double total = 0;
		for (Pet pet : pets) {
			total += pet.getTotalCost();
		}
		return total;
	}
	
	public String getName() {
		return name;
	}
	
	public String getPhone() {
		return phone;
	}
	
	public List<Pet> getPets() {
		return new ArrayList<>(pets);
	}
}
