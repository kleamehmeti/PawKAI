import java.util.Scanner;

/** Pika e nisjes: krijon klinikën dhe menunë, pastaj e nis. */
public class Main {
    public static void main(String[] args) {
        Clinic clinic = new Clinic("PawKAI Veterinary Clinic");
        Scanner in = new Scanner(System.in);
        new ClinicConsole(clinic, in).run();
    }
}