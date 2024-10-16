package hotstone.main;

/** Enum representing the two players in the game. */

public class Powers {
    private String name;
    private String description;

    public Powers(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName(){
        return name;
    }

    public String getDescription(){
        return description;
    }
}