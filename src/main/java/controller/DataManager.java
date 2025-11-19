package main.java.controller;

import main.java.Entity.Specimen;
import main.java.Entity.State;
import main.java.Entity.Type;
import main.java.Utility.Reader;

import java.util.ArrayList;
import java.util.List;

/**
 * Class to handle the data extraction and flow of control
 * @author Preeti Joshi & Srivathsa Mantrala
 */
public class DataManager {

    /** List to store the objects of all the specimens in the file */
    private static List<Specimen> specimens;

    /**
     * Constructor to read in a specific file and store it as a list
     * @param specimensFile file to be read
     */
    public static void initialize(String specimensFile) {
        specimens = Reader.readSpecimensFile(specimensFile);
    }

    /**
     * Method to return the list of all specimens
     * @return list of specimens
     */
    public static List<Specimen> getSpecimens() {
        return specimens;
    }

    /**
     * Method to return the list of specimens based on the string passed
     * @param type type of species
     * @return list of species
     */
    public static List<Specimen> getSpecimensByType(String type) {
        return type.equalsIgnoreCase("ANIMAL") ? Reader.returnAnimals(specimens) : (type.equalsIgnoreCase("PLANT") ? Reader.returnPlants(specimens) : null);
    }

    /**
     * Method to return the list by state and type of species
     * @param state state to be returned
     * @param t type of species
     * @return list of species
     */
    public static List<Specimen> getSpecimensByState(String state, String t) {
        Type type = t.equalsIgnoreCase("ANIMAL") ? Type.ANIMAL : Type.PLANT;
        switch (state.toUpperCase()) {
            case "MAINE":
                return Reader.returnByStateAndType(specimens, State.MAINE, type);
            case "NEW HAMPSHIRE":
                return Reader.returnByStateAndType(specimens, State.NEW_HAMPSHIRE, type);
            case "MASSACHUSETTS":
                return Reader.returnByStateAndType(specimens, State.MASSACHUSETTS, type);
            case "RHODE ISLAND":
                return Reader.returnByStateAndType(specimens, State.RHODE_ISLAND, type);
            case "CONNECTICUT":
                return Reader.returnByStateAndType(specimens, State.CONNECTICUT, type);
            case "NEW YORK":
                return Reader.returnByStateAndType(specimens, State.NEW_YORK, type);
            case "NEW JERSEY":
                return Reader.returnByStateAndType(specimens, State.NEW_JERSEY, type);
            case "DELAWARE":
                return Reader.returnByStateAndType(specimens, State.DELAWARE, type);
            case "MARYLAND":
                return Reader.returnByStateAndType(specimens, State.MARYLAND, type);
            case "VIRGINIA":
                return Reader.returnByStateAndType(specimens, State.VIRGINIA, type);
            case "NORTH CAROLINA":
                return Reader.returnByStateAndType(specimens, State.NORTH_CAROLINA, type);
            case "SOUTH CAROLINA":
                return Reader.returnByStateAndType(specimens, State.SOUTH_CAROLINA, type);
            case "GEORGIA":
                return Reader.returnByStateAndType(specimens, State.GEORGIA, type);
            case "FLORIDA":
                return Reader.returnByStateAndType(specimens, State.FLORIDA, type);
            default:
                return new ArrayList<>();
        }
    }
}
