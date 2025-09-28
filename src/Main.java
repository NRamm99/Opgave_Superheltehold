import java.util.Scanner;

public class Main {
    static int MAX_HEROES = 5;
    static int LONG_NAME = 7;
    static Scanner input = new Scanner(System.in);
    static String[] superheroes = new String[MAX_HEROES];

    public static void main(String[] args) {
        promptWelcome();
        heroCreator();
        printHeroes();
    }

    private static void promptWelcome() {
        printToConsole("""
                Welcome!
                You will now assemble your team of superheroes!
                """);
        waitForUser();
    }

    public static void heroCreator() {
        for (int n = 0; n <= MAX_HEROES - 1; n++) {
            printToConsole("Hero #" + (n + 1) + ": ");
            superheroes[n] = input.nextLine();
        }
    }

    public static void printHeroes() {
        printToConsole("----- YOUR TEAM -----");
        for (int n = 0; n <= MAX_HEROES - 1; n++) {
            printToConsole("Member #" + (n + 1) + ": " + superheroes[n], false);
        }
        printToConsole("\nLong names: " + getLongNames(), false);
        waitForUser();
    }

    public static void printToConsole(String text, boolean clear) {
        if (clear) {
            clearConsole();
        }
        System.out.println(text);
    }

    public static void printToConsole(String text) {
        printToConsole(text, true);
    }

    public static void clearConsole() {
        for (int n = 0; n < 20; n++) {
            System.out.println();
        }
    }

    public static void waitForUser() {
        System.out.println("\nPress enter to continue...");
        input.nextLine();
    }

    public static int getLongNames() {
        int longNameCounter = 0;
        for (int n = 0; n <= MAX_HEROES - 1; n++) {
            if (superheroes[n].length() > LONG_NAME){
                longNameCounter++;
            }
        }
        return longNameCounter;
    }
}