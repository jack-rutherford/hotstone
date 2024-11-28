package hotstone.standard.AlphaStoneTests;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.framework.Player;
import hotstone.main.herotypes.Baby;

public class TestHeroes {

    private Player mockPlayer1;
    // private Player mockPlayer2;
    private Baby baby;

    @BeforeEach
    public void setUp() {
        mockPlayer1 = Player.FINDUS;
        // mockPlayer2 = Player.PEDDERSEN;
        baby = new Baby(3, 30, true, "Baby", mockPlayer1);
    }

    @Test
    public void testGetMana() {
        assertThat(baby.getMana(), is(3));
    }

    @Test
    public void testSetMana() {
        baby.setMana(5);
        assertThat(baby.getMana(), is(5));
    }

    @Test
    public void testGetHealth() {
        assertThat(baby.getHealth(), is(30));
    }

    @Test
    public void testSetHealth() {
        baby.setHealth(25);
        assertThat(baby.getHealth(), is(25));
    }

    @Test
    public void testIsActive() {
        assertThat(baby.isActive(), is(true));
    }

    @Test
    public void testSetActive() {
        baby.setActive(false);
        assertThat(baby.isActive(), is(false));
    }

    @Test
    public void testGetType() {
        assertThat(baby.getType(), is("Baby"));
    }

    @Test
    public void testGetOwner() {
        assertThat(baby.getOwner(), is(mockPlayer1));
    }

    @Test
    public void testSetAndGetPower() {
        // baby.setPower(baby.createPower(), 2);
        assertThat(baby.getPower().getName(), is("Cute"));
        assertThat(baby.getPower().getDescription(), is("Cute"));
        assertThat(baby.getPower().getCost(), is(2));
    }
}
