package main.java.test;

import java.util.List;
import main.java.Entity.Specimen;
import main.java.Utility.Reader;

public class TestClass {
    public static void main(String[] args) {
        List<Specimen> specimens = Reader.readSpecimensFile("src/main/resources/input/sample.csv");
        System.out.println("Name of species: " + specimens.getFirst().getName());
        System.out.println("Type: " + specimens.getFirst().getType());
        System.out.println("State: " + specimens.getFirst().getState());
        System.out.println("Second Fact: " + specimens.getFirst().getFactOne());
        System.out.println("First fact: " + specimens.getFirst().getFactTwo());
        System.out.println("Popular Conservation: " + specimens.getFirst().getPopularConservation());
        System.out.println("Current Status: " + specimens.getFirst().getCurrent());
        System.out.println("Image URL: " + specimens.getFirst().getImage());
    }
}
