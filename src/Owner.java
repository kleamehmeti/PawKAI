import java.util.ArrayList;
import java.util.List;

/** A pet owner with a phone number and a list of their pets**/
public class Owner {
	private final String name;
	private final String phone;
	private final List<Pet> pets = new ArrayList<>();
	
	/** Creates an owner **/
	public Owner(String name, String phone) {
		if (name == null || name.isBlank()) {
			throw new IllegalArgumentException("The owner's name cannot be empty.");
		}
		if (phone == null || phone.isBlank()) {
			throw new IllegalArgumentException("The owner's phone cannot be empty.");
		}
		this.name = name;
		this.phone = phone;
	}
	
	/** Adds a pet. Refuses a second pet with the same name, because pets are found by name. */
	public void addPet(Pet pet) {
		if (pet == null) {
			throw new IllegalArgumentException("The pet is required.");
		}
		for (Pet existing : pets) {
			if (existing.getName().equalsIgnoreCase(pet.getName())) {
				throw new IllegalArgumentException(name + " already has a pet called " + pet.getName() + ".");
			}
		}
		pets.add(pet);
	}
	
	/** Finds a pet by name, ignoring upper and lower case
	 * @throws IllegalArgumentException if the name is null or no pet has that name
	 * **/
	
	public Pet findPet(String petName) {
		if (petName == null) {
			throw new IllegalArgumentException("The pet name is required.");
		}
		for (Pet pet : pets) {
			if (pet.getName().equalsIgnoreCase(petName)) {
				return pet;
			}
		}
		throw new IllegalArgumentException("Pet not found: " + petName);
	}
	
	/** Returns the total cost of all visits of all this owners pets**/
	public double getBill() {
		double total = 0;
		for (Pet pet : pets) {
			total += pet.getTotalCost();
		}
		return total;
	}
	
	/** Returns the owners name **/
	public String getName() {
		return name;
	}
	
	/** Returns the owners phone number **/
	public String getPhone() {
		return phone;
	}
	
	/** Returns a copy of the pet list so nobody outside can change it **/
	public List<Pet> getPets() {
		return new ArrayList<>(pets);
	}
}
