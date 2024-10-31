package hotstone.main;

// this comment.. wat?
/** Enum representing the two players in the game. */

public class Power {
    private String name;
    private String description;
    private int cost;

    public Power(String name, String description, int cost) {
        this.name = name;
        this.description = description;
        this.cost = cost;
    }

    public String getName(){
        return name;
    }

    public String getDescription(){
        return description;
    }

    public int getCost(){
        return cost;
    }
}