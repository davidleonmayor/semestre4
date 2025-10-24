package com.david.study.class6.test10;

import javax.swing.JOptionPane;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class DataCapture {
    private static final String FILE_PATH = "src/main/java/com/david/study/class6/test10/partidos.txt";
    private ArrayList<SoccerMatch> matches = new ArrayList<>();

    File file;

    public void showMenu() {
        while (true) {
            String option = JOptionPane.showInputDialog(
                    null,
                    "Choose an option:\n1. Add a match\n2. View matches\n3. Show matches where away team won\n4. Count Sevilla's wins\n5. Remove non-draw matches\n6. Count home team wins\n7. Exit",
                    "Menu",
                    JOptionPane.QUESTION_MESSAGE
            );

            if (option == null || option.equals("7")) {
                saveMatchesToFile();
                JOptionPane.showMessageDialog(null, "Exiting the program. Goodbye!");
                break;
            }

            switch (option) {
                case "1":
                    insertMatch();
                    break;
                case "2":
                    viewMatches();
                    break;
                case "3":
                    showMatchWhereAwayTeamWins();
                    break;
                case "4":
                    countSevillaWins();
                    break;
                case "5":
                    removeNonDrawMatches();
                    break;
                case "6":
                    countHomeTeamWins();
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Invalid option. Please try again.");
            }
        }
    }

    public void showMatchWhereAwayTeamWins() {
        String awayTeamName = JOptionPane.showInputDialog(null, "Insert the name of the away team");
        if (awayTeamName == null || awayTeamName.trim().isEmpty()) return;

        try {
            file = new File(FILE_PATH);
            if (!file.exists()) {
                JOptionPane.showMessageDialog(null, "File not found. Creating a new one.");
                file.createNewFile();
                return;
            }

            Scanner scanner = new Scanner(file);
            StringBuilder display = new StringBuilder("Matches where " + awayTeamName + " won:\n");
            boolean found = false;

            while (scanner.hasNextLine()) {
                String[] splitLine = scanner.nextLine().split("::");
                String homeTeam = splitLine[0].trim();
                String awayTeam = splitLine[1].trim();
                int homeGoals = Integer.parseInt(splitLine[2].trim());
                int awayGoals = Integer.parseInt(splitLine[3].trim());

                if (awayTeam.equalsIgnoreCase(awayTeamName) && awayGoals > homeGoals) {
                    display.append(awayTeam).append(" (").append(awayGoals).append(") : ")
                            .append(homeTeam).append(" (").append(homeGoals).append(")\n");
                    found = true;
                }
            }
            scanner.close();

            if (!found) {
                display.append("No matches found where ").append(awayTeamName).append(" won.");
            }

            JOptionPane.showMessageDialog(null, display.toString());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error reading the file.");
            e.printStackTrace();
        }
    }

    public void countSevillaWins() {
        try {
            Scanner scanner = new Scanner(file);
            int count = 0;

            while (scanner.hasNextLine()) {
                String[] splitLine = scanner.nextLine().split("::");
                String homeTeam = splitLine[0].trim();
                String awayTeam = splitLine[1].trim();
                int homeGoals = Integer.parseInt(splitLine[2].trim());
                int awayGoals = Integer.parseInt(splitLine[3].trim());

                if (
                        homeTeam.equalsIgnoreCase("Sevilla") && homeGoals > awayGoals
                                || awayTeam.equalsIgnoreCase("Sevilla") && awayGoals > homeGoals
                ) {
                    count++;
                }
            }
            scanner.close();
            JOptionPane.showMessageDialog(null, "Sevilla has won " + count + " times!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error reading the file.");
            e.printStackTrace();
        }
    }

    public void removeNonDrawMatches() {
        StringBuilder display = new StringBuilder("Non-draw matches removed:\n");
        ArrayList<SoccerMatch> remainingMatches = new ArrayList<>();
        boolean found = false;

        for (SoccerMatch match : matches) {
            if (match.getHomeGoals() == match.getAwayGoals()) {
                remainingMatches.add(match);
            } else {
                display.append(match).append("\n");
                found = true;
            }
        }

        matches = remainingMatches; // Actualiza la lista sin modificar el archivo

        if (!found) {
            display = new StringBuilder("No non-draw matches found.");
        }
        JOptionPane.showMessageDialog(null, display.toString());
    }

    public void countHomeTeamWins() {
        int count = 0;
        for (SoccerMatch match : matches) {
            if (match.getHomeGoals() > match.getAwayGoals()) {
                count++;
            }
        }

        JOptionPane.showMessageDialog(null, "Home teams have won " + count + " matches.");
    }

    public void insertMatch() {
        try {
            String line = JOptionPane.showInputDialog(null, "Insert a match (format: Team1::Team2::Goals1::Goals2):");
            if (line == null) return;

            String[] splitLine = line.split("::");
            String homeTeam = splitLine[0];
            String awayTeam = splitLine[1];
            int homeGoals = Integer.parseInt(splitLine[2]);
            int awayGoals = Integer.parseInt(splitLine[3]);

            SoccerMatch match = new SoccerMatch(homeTeam, awayTeam, homeGoals, awayGoals);
            matches.add(match);

            JOptionPane.showMessageDialog(null, "Match added successfully!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error while adding the match. Please check the format.");
        }
    }

    public void viewMatches() {
        StringBuilder display = new StringBuilder("Matches:\n");
        for (SoccerMatch match : matches) {
            display.append(match).append("\n");
        }

        JOptionPane.showMessageDialog(null, display.toString());
    }

    public void loadMatchesFromFile() {
        try {
            file = new File(FILE_PATH);
            if (!file.exists()) {
                System.out.println("File not found. Creating a new one.");
                file.createNewFile();
                return;
            }

            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] splitLine = line.split("::");
                String homeTeam = splitLine[0];
                String awayTeam = splitLine[1];
                int homeGoals = Integer.parseInt(splitLine[2]);
                int awayGoals = Integer.parseInt(splitLine[3]);

                SoccerMatch match = new SoccerMatch(homeTeam, awayTeam, homeGoals, awayGoals);
                matches.add(match);
            }
            scanner.close();
            System.out.println("Loaded " + matches.size() + " matches from the file.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void saveMatchesToFile() {
        try {
            FileWriter writer = new FileWriter(FILE_PATH, false); // Overwrite the file
            for (SoccerMatch match : matches) {
                writer.write(match.toString() + "\n");
            }
            writer.close();
            System.out.println("Matches saved to file.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
