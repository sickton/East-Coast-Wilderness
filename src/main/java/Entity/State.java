package main.java.Entity;

/**
 * List of all states in the EAST COAST of the UNITED STATES
 * @author Preeti Joshi & Srivathsa Mantrala
 */
public enum State {
    MAINE,
    NEW_HAMPSHIRE,
    MASSACHUSETTS,
    RHODE_ISLAND,
    CONNECTICUT,
    NEW_YORK,
    NEW_JERSEY,
    DELAWARE,
    MARYLAND,
    VIRGINIA,
    NORTH_CAROLINA,
    SOUTH_CAROLINA,
    GEORGIA,
    FLORIDA;

    public static State fromString(String s) {
        return State.valueOf(s.toUpperCase().replace(" ", "_"));
    }

}
