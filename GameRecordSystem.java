import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GameRecordSystem {

    // Inner class to represent a game record
    static class GameRecord {
        String playerName;
        String gameName;
        int score;
        LocalDateTime dateTime;
        String result; // "Win", "Loss", "Draw"

        public GameRecord(String playerName, String gameName, int score, String result) {
            this.playerName = playerName;
            this.gameName = gameName;
            this.score = score;
            this.result = result;
            this.dateTime = LocalDateTime.now();
        }

        @Override
        public String toString() {
            return String.format("Player: %s | Game: %s | Score: %d | Result: %s | Date: %s",
                    playerName, gameName, score, result,
                    dateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        }
    }

    // List to store all game records
    static List<GameRecord> records = new ArrayList<>();

    // Method to add a new game record
    static void addGameRecord(String playerName, String gameName, int score, String result) {
        GameRecord record = new GameRecord(playerName, gameName, score, result);
        records.add(record);
        System.out.println("✓ Game record added successfully!");
    }

    // Method to display all records
    static void displayAllRecords() {
        if (records.isEmpty()) {
            System.out.println("No game records found.");
            return;
        }

        System.out.println("\n========== ALL GAME RECORDS ==========");
        for (int i = 0; i < records.size(); i++) {
            System.out.println((i + 1) + ". " + records.get(i));
        }
        System.out.println("=====================================\n");
    }

    // Method to search records by player name
    static void searchByPlayer(String playerName) {
        System.out.println("\n========== RECORDS FOR: " + playerName + " ==========");
        boolean found = false;

        for (GameRecord record : records) {
            if (record.playerName.equalsIgnoreCase(playerName)) {
                System.out.println(record);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No records found for player: " + playerName);
        }
        System.out.println("=====================================\n");
    }

    // Method to search records by game name
    static void searchByGame(String gameName) {
        System.out.println("\n========== RECORDS FOR GAME: " + gameName + " ==========");
        boolean found = false;

        for (GameRecord record : records) {
            if (record.gameName.equalsIgnoreCase(gameName)) {
                System.out.println(record);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No records found for game: " + gameName);
        }
        System.out.println("=====================================\n");
    }

    // Method to calculate average score for a player
    static void calculateAverageScore(String playerName) {
        List<GameRecord> playerRecords = new ArrayList<>();

        for (GameRecord record : records) {
            if (record.playerName.equalsIgnoreCase(playerName)) {
                playerRecords.add(record);
            }
        }

        if (playerRecords.isEmpty()) {
            System.out.println("No records found for player: " + playerName);
            return;
        }

        int totalScore = 0;
        for (GameRecord record : playerRecords) {
            totalScore += record.score;
        }

        double averageScore = (double) totalScore / playerRecords.size();
        System.out.println("\nPlayer: " + playerName);
        System.out.println("Games Played: " + playerRecords.size());
        System.out.println("Average Score: " + String.format("%.2f", averageScore) + "\n");
    }

    // Method to get top scorer
    static void getTopScorer() {
        if (records.isEmpty()) {
            System.out.println("No records available.");
            return;
        }

        GameRecord topRecord = records.get(0);
        for (GameRecord record : records) {
            if (record.score > topRecord.score) {
                topRecord = record;
            }
        }

        System.out.println("\n========== TOP SCORER ==========");
        System.out.println(topRecord);
        System.out.println("================================\n");
    }

    // Method to delete a record
    static void deleteRecord(int index) {
        if (index >= 0 && index < records.size()) {
            records.remove(index);
            System.out.println("✓ Record deleted successfully!");
        } else {
            System.out.println("✗ Invalid record index.");
        }
    }

    // Method to update a record
    static void updateRecord(int index, int newScore, String newResult) {
        if (index >= 0 && index < records.size()) {
            GameRecord record = records.get(index);
            record.score = newScore;
            record.result = newResult;
            System.out.println("✓ Record updated successfully!");
        } else {
            System.out.println("✗ Invalid record index.");
        }
    }

    // Menu method
    static void displayMenu() {
        System.out.println("\n========== GAME RECORD SYSTEM ==========");
        System.out.println("1. Add a new game record");
        System.out.println("2. Display all records");
        System.out.println("3. Search by player name");
        System.out.println("4. Search by game name");
        System.out.println("5. Calculate average score");
        System.out.println("6. Get top scorer");
        System.out.println("7. Update a record");
        System.out.println("8. Delete a record");
        System.out.println("9. Exit");
        System.out.println("========================================");
        System.out.print("Enter your choice (1-9): ");
    }

    // Main method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        // Add some sample data
        addGameRecord("Alice", "Chess", 2500, "Win");
        addGameRecord("Bob", "Poker", 1800, "Loss");
        addGameRecord("Alice", "Poker", 2100, "Win");
        addGameRecord("Charlie", "Chess", 2400, "Draw");
        addGameRecord("Bob", "Chess", 2300, "Win");

        while (running) {
            displayMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Enter player name: ");
                    String playerName = scanner.nextLine();
                    System.out.print("Enter game name: ");
                    String gameName = scanner.nextLine();
                    System.out.print("Enter score: ");
                    int score = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter result (Win/Loss/Draw): ");
                    String result = scanner.nextLine();
                    addGameRecord(playerName, gameName, score, result);
                    break;

                case "2":
                    displayAllRecords();
                    break;

                case "3":
                    System.out.print("Enter player name to search: ");
                    String searchPlayer = scanner.nextLine();
                    searchByPlayer(searchPlayer);
                    break;

                case "4":
                    System.out.print("Enter game name to search: ");
                    String searchGame = scanner.nextLine();
                    searchByGame(searchGame);
                    break;

                case "5":
                    System.out.print("Enter player name: ");
                    String playerForAvg = scanner.nextLine();
                    calculateAverageScore(playerForAvg);
                    break;

                case "6":
                    getTopScorer();
                    break;

                case "7":
                    displayAllRecords();
                    System.out.print("Enter record index to update (1-based): ");
                    int updateIndex = Integer.parseInt(scanner.nextLine()) - 1;
                    System.out.print("Enter new score: ");
                    int newScore = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter new result (Win/Loss/Draw): ");
                    String newResult = scanner.nextLine();
                    updateRecord(updateIndex, newScore, newResult);
                    break;

                case "8":
                    displayAllRecords();
                    System.out.print("Enter record index to delete (1-based): ");
                    int deleteIndex = Integer.parseInt(scanner.nextLine()) - 1;
                    deleteRecord(deleteIndex);
                    break;

                case "9":
                    System.out.println("Thank you for using the Game Record System!");
                    running = false;
                    break;

                default:
                    System.out.println("✗ Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }
}
