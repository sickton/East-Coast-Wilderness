package main.java.Entity;

import java.net.URL;

/**
 * Class to define a specific species of a specific type
 * @author Preeti Joshi & Srivathsa Mantrala
 */
public class Specimen {
    /**Field to store name of the species*/
    private final String name;
    /** Field to store the type of the species */
    private final Type type;
    /** Field to store the state where the species is found */
    private final State state;
    /** Field to store one fact about the species */
    private final String factOne;
    /** Field to store the second fact about the species */
    private final String factTwo;
    /** Field to store the most popular conservation method */
    private final String popularConservation;
    /** Field to store the current status of the species */
    private final Status current;
    /** Field to store the link to the image of the species */
    private final URL image;

    /**
     * Constructor to build an object for a particular specimen
     * @param name name of the species
     * @param type type - Animal or Plant
     * @param state Place where the species is found
     * @param factOne - first fact about the species
     * @param factTwo - second fact about the species
     * @param popularConservation - most popular method of conservation of the species
     * @param status - status of the current species
     * @param image - image of the species
     */
    public Specimen(String name, Type type, State state, String factOne, String factTwo, String popularConservation, Status status, URL image) {
        this.name = name;
        this.type = type;
        this.state = state;
        this.factOne = factOne;
        this.factTwo = factTwo;
        this.popularConservation = popularConservation;
        this.current = status;
        this.image = image;
    }

    /**
     * Method to return the name
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * Method to return the type of species
     * @return type
     */
    public Type getType() {
        return type;
    }

    /**
     * Method to return the state the species is found in
     * @return state of species
     */
    public State getState() {
        return state;
    }

    /**
     * Method to return the fact about the species
     * @return fact
     */
    public String getFactOne() {
        return factOne;
    }

    /**
     * Method to return the fact about the species
     * @return fact
     */
    public String getFactTwo() {
        return factTwo;
    }

    /**
     * Method to return the most popular conservation method
     * @return conservation method
     */
    public String getPopularConservation() {
        return popularConservation;
    }

    /**
     * method to return the URL to the image of the species
     * @return URL
     */
    public URL getImage() {
        return image;
    }

    /**
     * Method to return the current status of the species
     * @return current status of the species
     */
    public Status getCurrent() {
        return current;
    }

    /**
     * Method to concatinate the two facts to present it well in the UI
     * @return concatinated string
     */
    public String getFactsAboutSpecimen() {
        return (factOne + "\n" + factTwo);
    }
}
