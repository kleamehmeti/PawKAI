import java.util.Scanner;

/** Pika e nisjes: krijon klinikën, i shton të dhëna shembull dhe nis menunë. */
public class Main {
    public static void main(String[] args) {
        Clinic clinic = new Clinic("PawKAI Veterinary Clinic");
        addSampleData(clinic);
        Scanner in = new Scanner(System.in);
        new ClinicConsole(clinic, in).run();
    }
    

    /** Të dhëna shembull, që menuja të ketë diçka për të treguar që në fillim. */
    private static void addSampleData(Clinic clinic) {
        clinic.addOwner("Ada Lovelace", "0691111111");
        clinic.registerPet("Ada Lovelace", new Dog("Rex", 9, 30));
        clinic.registerPet("Ada Lovelace", new Rabbit("Bun", 2));

        clinic.addOwner("Alan Turing", "0692222222");
        clinic.registerPet("Alan Turing", new Cat("Mia", 3, false));

        clinic.addOwner("Grace Hopper", "0693333333");
        clinic.registerPet("Grace Hopper", new Cat("Luna", 5, true));
        clinic.registerPet("Grace Hopper", new Dog("Max", 2, 12));

        clinic.recordVisit("Ada Lovelace", "Rex", VisitType.CHECKUP, 1);
        clinic.recordVisit("Ada Lovelace", "Bun", VisitType.TREATMENT, 2);
        clinic.recordVisit("Alan Turing", "Mia", VisitType.VACCINATION, 3);
        clinic.recordVisit("Grace Hopper", "Luna", VisitType.CHECKUP, 4);
    }
}