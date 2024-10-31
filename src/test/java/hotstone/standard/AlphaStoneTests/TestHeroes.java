package hotstone.standard.AlphaStoneTests;

import org.junit.jupiter.api.*;

import static org.hamcrest.CoreMatchers.*;
import static org.hamcrest.MatcherAssert.assertThat;

import hotstone.framework.Player;
import hotstone.main.herotypes.Baby;

// why not just call this TestBaby and have new files for each new hero type?
// NOTE: nice unit tests for Baby!
public class TestHeroes {

    private Player mockPlayer1;
    private Player mockPlayer2;
    private Baby baby;

    @BeforeEach
    public void setUp() {
        mockPlayer1 = Player.FINDUS;
        mockPlayer2 = Player.PEDDERSEN;
        // Assuming 3 mana is OK for AlphaStone, but you'll want to
        // set this on your hero at the start of your game setup
        // based on your mana generation strategy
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
