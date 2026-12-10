
package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class RoverTest {

    @Test
    public void testInitialPositionAndDirection() {

        Rover rover = new Rover(2, 3, 'N');

        assertEquals(2, rover.getX());
        assertEquals(3, rover.getY());
        assertEquals('N', rover.getDirection());
    }

@Test
public void testTurnRight() {
    Rover rover = new Rover(2, 3, 'N');

    rover.receiveCommands("r");

    assertEquals('E', rover.getDirection());
}

@Test
public void testTurnLeft() {
    Rover rover = new Rover(2, 3, 'N');

    rover.receiveCommands("l");

    assertEquals('W', rover.getDirection());
}

@Test
public void testTurnRightTwice() {
    Rover rover = new Rover(2, 3, 'N');

    rover.receiveCommands("rr");

    assertEquals('S', rover.getDirection());
}

@Test
public void testMoveForward() {
    Rover rover = new Rover(2, 3, 'N');

    rover.receiveCommands("f");

    assertEquals(2, rover.getX());
    assertEquals(4, rover.getY());
}


@Test
public void testMoveBackward() {
    Rover rover = new Rover(2, 3, 'N');

    rover.receiveCommands("b");

    assertEquals(2, rover.getX());
    assertEquals(2, rover.getY());
}


}
