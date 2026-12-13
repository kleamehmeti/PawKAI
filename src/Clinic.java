
import java.util.ArrayList;
import java.util.List;

/**
 * Mban të gjithë pronarët e regjistruar. Kalon nëpër listën e kafshëve (polimorfizëm)
 * për të gjetur ato që kanë nevojë për kontroll dhe për t'i lënë të nxjerrin tingullin e tyre,
 * pa e ditur se çfarë kafshe është secila.
 * Nuk printon asgjë: menuja vendos çfarë shfaqet.
 */
public class Clinic {
    private final String name;
    private final List<Owner> owners = new ArrayList<>();

    public Clinic(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("The clinic's name cannot be empty.");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    /** Regjistron një pronar të ri. Dy pronarë nuk mund të kenë të njëjtin emër. */
    public Owner addOwner(String ownerName, String phone) {
        if (hasOwner(ownerName)) {
            throw new IllegalArgumentException("An owner with this name already exists: " + ownerName);
        }
        Owner owner = new Owner(ownerName, phone);
        owners.add(owner);
        return owner;
    }

    /** Kontrollon nëse ekziston një pronar me këtë emër. */
    public boolean hasOwner(String ownerName) {
        for (Owner owner : owners) {
            if (owner.getName().equalsIgnoreCase(ownerName)) {
                return true;
            }
        }
        return false;
    }

    /** Gjen pronarin sipas emrit, pa dalluar shkronjat e mëdha. Kthen null nëse nuk e gjen. */
    public Owner findOwner(String ownerName) {
        for (Owner owner : owners) {
            if (owner.getName().equalsIgnoreCase(ownerName)) {
                return owner;
            }
        }
        return null;
    }

    /** Si findOwner, por hedh një gabim të qartë kur pronari nuk ekziston. */
    private Owner requireOwner(String ownerName) {
        Owner owner = findOwner(ownerName);
        if (owner == null) {
            throw new IllegalArgumentException("No owner called " + ownerName + ".");
        }
        return owner;
    }

    /** Gjen një kafshë të pronarit sipas emrit. Kthen null nëse nuk e gjen. */
    public Pet findPet(Owner owner, String petName) {
        for (Pet pet : owner.getPets()) {
            if (pet.getName().equalsIgnoreCase(petName)) {
                return pet;
            }
        }
        return null;
    }

    /** Kthen një kopje që nuk ndryshohet, që askush nga jashtë të mos shtojë apo heqë pronarë. */
    public List<Owner> getOwners() {
        return List.copyOf(owners);
    }

    /** I shton një kafshë një pronari që ekziston. */
    public void registerPet(String ownerName, Pet pet) {
        if (pet == null) {
            throw new IllegalArgumentException("The pet is required.");
        }
        requireOwner(ownerName).addPet(pet);
    }

    /** Regjistron një vizitë për kafshën e një pronari dhe e kthen atë, me çmimin të llogaritur. */
    public Visit recordVisit(String ownerName, String petName, VisitType type, int month) {
        Pet pet = requireOwner(ownerName).findPet(petName);
        return pet.addVisit(type, month);
    }

    /** Mbledh kafshët e të gjithë pronarëve në një listë të vetme. */
    public List<Pet> getAllPets() {
        List<Pet> all = new ArrayList<>();
        for (Owner owner : owners) {
            all.addAll(owner.getPets());
        }
        return all;
    }

    /** Çdo kafshë vendos vetë, me metodën e saj getCheckupIntervalMonths(). */
    public List<Pet> getPetsDueForCheckup(int currentMonth) {
        List<Pet> due = new ArrayList<>();
        for (Pet pet : getAllPets()) {
            if (pet.isCheckupDue(currentMonth)) {
                due.add(pet);
            }
        }
        return due;
    }

    /** Çdo kafshë nxjerr tingullin e vet: qeni, macja dhe lepuri përgjigjen ndryshe. */
    public List<String> getAllSounds() {
        List<String> sounds = new ArrayList<>();
        for (Pet pet : getAllPets()) {
            sounds.add(pet.getName() + ": " + pet.makeSound());
        }
        return sounds;
    }

    /** Fatura e pronarit: shuma e të gjitha vizitave të të gjitha kafshëve të tij. */
    public double getBill(String ownerName) {
        return requireOwner(ownerName).getBill();
    }
}