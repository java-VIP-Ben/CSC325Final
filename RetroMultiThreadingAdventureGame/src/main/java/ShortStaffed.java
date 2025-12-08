// imports
import java.io.BufferedReader;
import java.util.Scanner;
import java.io.InputStreamReader;
import java.io.*;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;
import java.net.http.HttpResponse.BodyHandlers;
import java.io.IOException;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.function.Supplier;

public class ShortStaffed {

    public void run() {

        // declaring our three characters
        Knight knight = new Knight(1);
        Wizard wizard = new Wizard();
        Thief thief = new Thief();

        // declaring scanner
        Scanner scanner = new Scanner(System.in);

        initDialogue(knight, wizard, thief);

        GameState gameState = new GameState();

        mainLoop(knight, wizard, thief, scanner, gameState);
    }

    public void mainLoop(Knight knight, Wizard wizard, Thief thief, Scanner scanner, GameState gameState) {

        int choice = 1;

        while (choice != 0) {

            try {
                System.out.println();
                System.out.println("Talking points earned: " + gameState.totalTalkingPoints());
                System.out.println("What would you like to do? (Please type the number)");
                System.out.println(" (1) Send a random member on a quest. ");

                if (gameState.totalTalkingPoints() >= 3) {
                    System.out.println(" (2) Talk to the princesses father about hardware stores.");
                }

                if (gameState.totalTalkingPoints() >= 8 && gameState.hasPrincessAccess()) {
                    System.out.println(" (3) Recruit the princess to the campaign, and a date.");
                }

                System.out.println(" (0) Quit");
                System.out.print("Enter your choice: ");
                choice = scanner.nextInt();

            } catch (NumberFormatException ex) {
                System.err.println("Not a valid number");
            }

            // =============================
            // (1) RANDOM QUEST WITH LAMBDA
            // =============================
            if (choice == 1) {

                Supplier<Thread>[] heroFactories = new Supplier[]{
                        () -> new Knight(1),
                        () -> new Wizard(),
                        () -> new Thief(),
                        () -> null  // runAll option
                };

                int index = (int) (Math.random() * heroFactories.length);
                Thread hero = heroFactories[index].get();

                if (hero == null) {
                    runAll();
                } else {
                    hero.start();
                    try {
                        hero.join();
                    } catch (InterruptedException e) {
                        System.err.println("The quest was interrupted");
                    }
                }

                gameState.addTalkingPoints(1);
            }

            // ==================================
            // (2) PRINCESS' FATHER DIALOGUE
            // ==================================
            if (choice == 2) {
                dadDialogue(scanner, gameState);
            }

            // ==================================
            // (3) FINAL PRINCESS RECRUITMENT
            // ==================================
            if (choice == 3) {
                princessDialogue(scanner, gameState);
                System.out.println("That wraps up this weeks campaign. I hope you enjoyed playing! \nGood Afternoon, Good Evening, and Good Night!");
                break;
            }
        }
    }

    public void runAll() {

        Knight knight = new Knight(1);
        Wizard wizard = new Wizard();
        Thief thief = new Thief();

        knight.start();
        wizard.start();
        thief.start();

        try {
            knight.join();
            wizard.join();
            thief.join();
        } catch (InterruptedException e) {
            System.err.println("The quest was interrupted");
        }
    }

    public static void initDialogue(Knight knight, Wizard wizard, Thief thief) {

        System.out.println(" The three friends set out on their adventures to find a new Dungeon Master.");
        System.out.println(" This is a good thing though, because they all needed to get out of the House.");
    }

    // ===========================
    // PRINCESS FATHER DIALOGUE
    // ===========================
    public void dadDialogue(Scanner scanner, GameState gameState) {

        String apiUrl = "https://api.openai.com/v1/chat/completions";
        String apiKey = "YOUR_KEY_HERE";

        String prompt = "You are a concerned father talking to a kid pretending to be a medieval knight...";

        String jsonInput = "{"
                + "\"model\": \"gpt-3.5-turbo\","
                + "\"prompt\": \"" + prompt.replace("\"", "\\\"") + "\","
                + "\"max_tokens\": 150,"
                + "\"temperature\": 0.7"
                + "}";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(apiUrl))
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonInput))
                .build();

        HttpClient client = HttpClient.newHttpClient();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {

                ObjectMapper mapper = new ObjectMapper();
                JsonNode root = mapper.readTree(response.body());
                String generatedText = root.get("choices").get(0).get("text").asText();

                System.out.println("The princess's father says:\n" + generatedText.trim());
            } else {

                scanner.nextLine();

                System.out.println(" The princesses father agrees that you can recruit his daughter into "
                        + "the DnD campaign, if and only if you beat his sons in a foot race. Are you in? (yes/no)");

                String choice = scanner.nextLine();

                if (choice.equalsIgnoreCase("yes")) {

                    System.out.println("The princess’s father calls his sons over...");

                    Knight knight = new Knight(2);
                    Son son = new Son();

                    son.start();
                    knight.start();

                    son.join();
                    knight.join();

                    if (son.finished && !knight.finished) {
                        System.out.println(" The son wins!");
                        gameState.addTalkingPoints(-3);
                    } else {
                        System.out.println(" The knight wins!");
                        gameState.addTalkingPoints(3);
                        gameState.unlockPrincessAccess();
                    }

                } else {
                    System.out.println(" You backed down! Game over.");
                    System.exit(0);
                }
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    // ===========================
    // FINAL PRINCESS DIALOGUE
    // ===========================
    public void princessDialogue(Scanner scanner, GameState gameState) {

        System.out.println("\nAt last, we get the chance to talk to our princess! \n");

        Princess princess = new Princess();
        princess.start();

        try {
            princess.join();
        } catch (InterruptedException e) {
            System.err.println("The princess took too long to decide…");
        }
    }
}

