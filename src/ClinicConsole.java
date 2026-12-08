import java.util.List;
import java.util.Scanner;

/**
 * E vetmja klasë që flet me përdoruesin: shfaq menunë, lexon zgjedhjet dhe printon rezultatet.
 * Clinic dhe Scanner i merr nga konstruktori, nuk i krijon vetë.
 */
public class ClinicConsole {
    private final Clinic clinic;
    private final Scanner in;

    public ClinicConsole(Clinic clinic, Scanner in) {
        this.clinic = clinic;
        this.in = in;
    }

    /** Cikli i menusë: shfaq menunë, lexo zgjedhjen, ekzekuto, përsërit deri te 0. */
    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = in.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> registerOwnerAndPet();
                    case "2" -> recordVisit();
                    case "3" -> showPetsDueForCheckup();
                    case "4" -> showBill();
                    case "5" -> showAllPetsWithSounds();
                    case "0" -> running = false;
                    default -> System.out.println("Unknown option: " + choice);
                }
            } catch (IllegalArgumentException e) {
                // Gabimet e modelit (emër bosh, pronar që s'ekziston...) shfaqen, programi vazhdon
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Goodbye!");
    }

    private void printMenu() {
        System.out.println();
        System.out.println("=== " + clinic.getName() + " ===");
        System.out.println("1. Register an owner and a pet");
        System.out.println("2. Record a visit");
        System.out.println("3. Show the pets due for a check-up");
        System.out.println("4. Show an owner's bill");
        System.out.println("5. Show all pets, each with its own sound");
        System.out.println("0. Exit");
        System.out.print("> ");
    }

    /**
     * Opsioni 1: krijon pronarin nëse nuk ekziston, pastaj i shton kafshën.
     * Pronari i ri shtohet vetëm pasi kafsha të jetë krijuar pa gabim.
     */
    private void registerOwnerAndPet() {
        String ownerName = ask("Owner's name");
        String phone = null;
        if (!clinic.hasOwner(ownerName)) {
            phone = ask("Owner's phone");
        }
        Pet pet = askForPet();
        if (phone != null) {
            clinic.addOwner(ownerName, phone);
        }
        clinic.registerPet(ownerName, pet);
        System.out.println("Registered " + pet + " for " + ownerName + ".");
    }

    /** Pyet llojin e kafshës dhe të dhënat që i duhen secilit lloj. */
    private Pet askForPet() {
        String kind = ask("Kind of pet (dog / cat / rabbit)").toLowerCase();
        String name = ask("Pet's name");
        int age = askInt("Pet's age");
        return switch (kind) {
            case "dog" -> new Dog(name, age, askDouble("Weight in kg"));
            case "cat" -> new Cat(name, age, ask("Does it live indoors? (y/n)").equalsIgnoreCase("y"));
            case "rabbit" -> new Rabbit(name, age);
            default -> throw new IllegalArgumentException("Unknown kind of pet: " + kind);
        };
    }

    /** Opsioni 2: çmimin e llogarit vetë kafsha, me calculatePrice() të saj. */
    private void recordVisit() {
        String ownerName = ask("Owner's name");
        String petName = ask("Pet's name");
        VisitType type = askVisitType();
        int month = askInt("Month (1 or more)");
        Visit visit = clinic.recordVisit(ownerName, petName, type, month);
        System.out.println("Recorded: " + visit);
    }

    /** Shfaq llojet e vizitave me numër dhe çmim, dhe kthen atë që zgjodhi përdoruesi. */
    private VisitType askVisitType() {
        VisitType[] types = VisitType.values();
        for (int i = 0; i < types.length; i++) {
            System.out.println("  " + (i + 1) + ". " + types[i].getLabel() + " (" + types[i].getPrice() + " lek)");
        }
        int index = askInt("Visit type");
        if (index < 1 || index > types.length) {
            throw new IllegalArgumentException("Choose a number from 1 to " + types.length + ": " + index);
        }
        return types[index - 1];
    }

    /** Opsioni 3: kafshët që kanë nevojë për kontroll në muajin e dhënë. */
    private void showPetsDueForCheckup() {
        int month = askInt("Current month");
        List<Pet> due = clinic.getPetsDueForCheckup(month);
        if (due.isEmpty()) {
            System.out.println("No pet is due for a check-up.");
            return;
        }
        for (Pet pet : due) {
            System.out.println("  " + pet + " - every " + pet.getCheckupIntervalMonths() + " months");
        }
    }

    /** Opsioni 4: çdo vizitë e çdo kafshe të pronarit, dhe totali. */
    private void showBill() {
        String ownerName = ask("Owner's name");
        Owner owner = clinic.findOwner(ownerName);
        for (Pet pet : owner.getPets()) {
            for (Visit visit : pet.getVisits()) {
                System.out.println("  " + pet.getName() + ": " + visit);
            }
        }
        System.out.printf("Total for %s: %.2f lek%n", owner.getName(), clinic.getBill(ownerName));
    }

    /** Opsioni 5: çdo kafshë me tingullin e saj. */
    private void showAllPetsWithSounds() {
        List<String> sounds = clinic.getAllSounds();
        if (sounds.isEmpty()) {
            System.out.println("No pets registered yet.");
        }
        for (String line : sounds) {
            System.out.println("  " + line);
        }
    }

    // ---------- ndihmës për leximin ----------

    /** Shfaq pyetjen dhe kthen përgjigjen e shkruar. */
    private String ask(String prompt) {
        System.out.print(prompt + ": ");
        return in.nextLine().trim();
    }

    /** Lexon një numër të plotë; nëse s'është numër, jep gabim të qartë. */
    private int askInt(String prompt) {
        String text = ask(prompt);
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Not a whole number: " + text);
        }
    }

    /** Lexon një numër me presje dhjetore. */
    private double askDouble(String prompt) {
        String text = ask(prompt);
        try {
            return Double.parseDouble(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Not a number: " + text);
        }
    }
}