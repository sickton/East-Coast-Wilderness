package main.java.Utility;

import main.java.Entity.Specimen;
import main.java.Entity.State;
import main.java.Entity.Status;
import main.java.Entity.Type;

import java.io.InputStream;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Class to read the input csv file and return it as a list of specimen objects
 * @author Preeti Joshi & Srivathsa
 */
public class Reader {

    /**
     * Reads CSV file from resources and parses into Specimen objects.
     */
    public static List<Specimen> readSpecimensFile(String file) {
        try {
            System.out.println(file);

            // Load from resources
            InputStream is = Reader.class.getResourceAsStream(file);
            if (is == null)
                throw new IllegalArgumentException("Resource not found: " + file);

            Scanner sc = new Scanner(is);
            sc.nextLine(); // Skip header

            List<Specimen> specimens = new ArrayList<>();

            while (sc.hasNextLine()) {
                String line = sc.nextLine();

                // Split CSV respecting quotes
                String[] fields = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");

                if (fields.length != 8) {
                    System.out.println("⚠ Skipping malformed line: " + line);
                    continue;
                }

                // Extract fields
                String type = fields[0].trim();
                String name = fields[1].trim();
                String state = fields[2].trim();
                String FactOne = fields[3].replace("\"", "").trim();
                String FactTwo = fields[4].replace("\"", "").trim();
                String PopularConservation = fields[5].replace("\"", "").trim();
                String status = fields[6].trim();
                String urlString = fields[7].trim();

                // Convert type
                Type typeS = type.equalsIgnoreCase("ANIMAL") ? Type.ANIMAL : Type.PLANT;

                // Convert state using your EXACT switch
                State stateS;
                switch (state.toUpperCase()) {
                    case "MAINE":
                        stateS = State.MAINE; break;
                    case "NEW HAMPSHIRE":
                        stateS = State.NEW_HAMPSHIRE; break;
                    case "MASSACHUSETTS":
                        stateS = State.MASSACHUSETTS; break;
                    case "RHODE ISLAND":
                        stateS = State.RHODE_ISLAND; break;
                    case "CONNECTICUT":
                        stateS = State.CONNECTICUT; break;
                    case "NEW YORK":
                        stateS = State.NEW_YORK; break;
                    case "NEW JERSEY":
                        stateS = State.NEW_JERSEY; break;
                    case "DELAWARE":
                        stateS = State.DELAWARE; break;
                    case "MARYLAND":
                        stateS = State.MARYLAND; break;
                    case "VIRGINIA":
                        stateS = State.VIRGINIA; break;
                    case "NORTH CAROLINA":
                        stateS = State.NORTH_CAROLINA; break;
                    case "SOUTH CAROLINA":
                        stateS = State.SOUTH_CAROLINA; break;
                    case "GEORGIA":
                        stateS = State.GEORGIA; break;
                    case "FLORIDA":
                        stateS = State.FLORIDA; break;
                    default:
                        stateS = null; break;
                }

                // Convert status using your EXACT switch
                Status statusS;
                switch (status.toUpperCase()) {
                    case "ENDANGERED":
                        statusS = Status.ENDANGERED; break;
                    case "EXTINCT":
                        statusS = Status.EXTINCT; break;
                    case "THREATENED":
                        statusS = Status.THREATENED; break;
                    case "VULNERABLE":
                        statusS = Status.VULNERABLE; break;
                    default:
                        statusS = Status.SAFE; break;
                }

                // Image URL
                URL image = new URL(urlString);

                // Create specimen
                Specimen s = new Specimen(
                        name,
                        typeS,
                        stateS,
                        FactOne,
                        FactTwo,
                        PopularConservation,
                        statusS,
                        image
                );

                specimens.add(s);
            }

            return specimens;

        } catch (IOException e) {
            throw new IllegalArgumentException("Could not read file: " + file);
        }
    }

    // ========== Your ORIGINAL return methods (unchanged) ==========

    public static List<Specimen> returnAnimals(List<Specimen> specimens) {
        List<Specimen> animals = new ArrayList<>();
        for (Specimen s : specimens) {
            if (s.getType().equals(Type.ANIMAL)) {
                animals.add(s);
            }
        }
        return animals;
    }

    public static List<Specimen> returnPlants(List<Specimen> specimens) {
        List<Specimen> plants = new ArrayList<>();
        for (Specimen s : specimens) {
            if (s.getType().equals(Type.PLANT)) {
                plants.add(s);
            }
        }
        return plants;
    }

    public static List<Specimen> returnByState(List<Specimen> specimens, State state) {
        List<Specimen> stateList = new ArrayList<>();
        for (Specimen s : specimens) {
            if (s.getState().equals(state)) {
                stateList.add(s);
            }
        }
        return stateList;
    }

    public static List<Specimen> returnByStateAndType(List<Specimen> specimens, State state, Type type) {
        List<Specimen> stateList = returnByState(specimens, state);
        if (type.equals(Type.ANIMAL))
            return returnAnimals(stateList);
        else if (type.equals(Type.PLANT))
            return returnPlants(stateList);
        else
            return stateList;
    }
}
