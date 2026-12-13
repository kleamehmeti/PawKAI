/*
 * E vetmja klasë që lexon nga tastiera dhe printon. Clinic, Owner dhe Pet
 * nuk kanë asnjë System.out. Kafshët printohen me toString, dhe çdo lloj
 * kafshe e printon veten vetë.
 */
import java.util.List;
import java.util.Scanner;

public class ClinicConsole {

    private final Clinic clinic;
    private final Scanner input;

    public ClinicConsole(Clinic clinic, Scanner input) {
        this.clinic = clinic;
        this.input = input;
    }

    public void run() {
        System.out.println("Welcome to " + clinic.getName() + ".");

        boolean running = true;
        while (running) {
            printMenu();
            String choice = input.nextLine().trim();
            switch (choice) {
                case "1" -> registerOwnerAndPet();
                case "2" -> recordVisit();
                case "3" -> showPetsDueForCheckup();
                case "4" -> showBill();
                case "5" -> showAllPetsWithSounds();
                case "0" -> running = false;
                default -> System.out.println(
                        "There is no option " + choice + ".");
            }
            System.out.println();
        }
        System.out.println("Goodbye.");
    }

    private void printMenu() {
        System.out.println("1  Register an owner and a pet");
        System.out.println("2  Record a visit");
        System.out.println("3  Show the pets due for a check-up");
        System.out.println("4  Show an owner's bill");
        System.out.println("5  Show all pets, each with its own sound");
        System.out.println("0  Quit");
        System.out.print("> ");
    }

    private void registerOwnerAndPet() {
        String ownerName = ask("Owner's name: ");
        if (ownerName.isEmpty()) {
            System.out.println("The name cannot be empty.");
            return;
        }

        boolean newOwner = !clinic.hasOwner(ownerName);
        String phone = "";
        if (newOwner) {
            phone = ask("Owner's phone: ");
            if (phone.isEmpty()) {
                System.out.println("The phone cannot be empty.");
                return;
            }
        }

        Pet pet = askForNewPet();
        if (pet == null) {
            return;
        }

        if (newOwner) {
            clinic.addOwner(ownerName, phone);
        } else if (clinic.findPet(clinic.findOwner(ownerName), pet.getName()) != null) {
            System.out.println(ownerName + " already has a pet called " + pet.getName() + ".");
            return;
        }
        clinic.registerPet(ownerName, pet);
        System.out.println("Registered " + pet + " for " + ownerName + ".");
    }

    private Pet askForNewPet() {
        String kind = ask("Kind of pet (dog / cat / rabbit): ").toLowerCase();
        String name = ask("Pet's name: ");
        if (name.isEmpty()) {
            System.out.println("The name cannot be empty.");
            return null;
        }

        int age = toInt(ask("Pet's age: "));
        if (age < 0) {
            System.out.println("That is not an age.");
            return null;
        }

        switch (kind) {
            case "dog": {
                double weight = toDouble(ask("Weight in kg: "));
                if (weight <= 0) {
                    System.out.println("That is not a weight.");
                    return null;
                }
                return new Dog(name, age, weight);
            }
            case "cat": {
                String indoor = ask("Does it live indoors? (y/n): ").toLowerCase();
                if (!indoor.equals("y") && !indoor.equals("n")) {
                    System.out.println("Please answer y or n.");
                    return null;
                }
                return new Cat(name, age, indoor.equals("y"));
            }
            case "rabbit":
                return new Rabbit(name, age);
            default:
                System.out.println("There is no kind of pet " + kind + ".");
                return null;
        }
    }

    private void recordVisit() {
        Owner owner = askForOwner();
        if (owner == null) {
            return;
        }

        String petName = ask("Pet's name: ");
        Pet pet = clinic.findPet(owner, petName);
        if (pet == null) {
            System.out.println(owner.getName() + " has no pet called " + petName + ".");
            return;
        }

        VisitType type = askForType();
        if (type == null) {
            return;
        }

        int month = toInt(ask("Month (1 or more): "));
        if (month < 1 ) {
            System.out.println("That is not a month.");
            return;
        }

        Visit visit = pet.addVisit(type, month);
        System.out.println("Recorded: " + visit);
    }

    private void showPetsDueForCheckup() {
        int month = toInt(ask("Current month: "));
        if (month < 1) {
            System.out.println("That is not a month.");
            return;
        }

        List<Pet> due = clinic.getPetsDueForCheckup(month);
        if (due.isEmpty()) {
            System.out.println("No pet is due for a check-up.");
            return;
        }
        for (Pet pet : due) {
            System.out.println("  " + pet + " - every " + pet.getCheckupIntervalMonths() + " months");
        }
    }

    private void showBill() {
        Owner owner = askForOwner();
        if (owner == null) {
            return;
        }

        for (Pet pet : owner.getPets()) {
            for (Visit visit : pet.getVisits()) {
                System.out.println("  " + pet.getName() + ": " + visit);
            }
        }
        System.out.printf("Total for %s: %.2f lek%n", owner.getName(), clinic.getBill(owner.getName()));
    }

    private void showAllPetsWithSounds() {
        List<String> sounds = clinic.getAllSounds();
        if (sounds.isEmpty()) {
            System.out.println("No pets registered yet.");
            return;
        }
        for (String line : sounds) {
            System.out.println("  " + line);
        }
    }

    private Owner askForOwner() {
        String name = ask("Owner's name: ");
        Owner owner = clinic.findOwner(name);
        if (owner == null) {
            System.out.println("No owner called " + name + ".");
        }
        return owner;
    }

    /*
     * values() kthen të gjitha konstantet e enum-it, me radhën që janë shkruar.
     * Menuja ndërtohet prej tij, ndaj një lloj i ri vizite del këtu
     * pa ndryshuar asgjë në këtë klasë.
     */
    private VisitType askForType() {
        VisitType[] types = VisitType.values();
        for (int i = 0; i < types.length; i++) {
            System.out.println("  " + (i + 1) + "  " + types[i].getLabel());
        }

        String answer = ask("Type: ");
        int choice = toInt(answer);
        if (choice < 1 || choice > types.length) {
            System.out.println("There is no type " + answer + ".");
            return null;
        }
        return types[choice - 1];
    }

    private String ask(String prompt) {
        System.out.print(prompt);
        return input.nextLine().trim();
    }

    private int toInt(String answer) {
        try {
            return Integer.parseInt(answer);
        } catch (NumberFormatException wasNotANumber) {
            return -1;
        }
    }

    private double toDouble(String answer) {
        try {
            double number = Double.parseDouble(answer);
            return Double.isFinite(number) ? number : -1;
        } catch (NumberFormatException wasNotANumber) {
            return -1;
        }
    }
}
