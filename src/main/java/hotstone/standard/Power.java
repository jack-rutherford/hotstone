package hotstone.standard;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public class Power {
    @Getter private final String name;
    @Getter private final String description;
    @Getter private final int cost;

}