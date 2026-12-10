
package org.example;

public class Rover {

    private int x;
    private int y;
    private char direction;

    public Rover(int x, int y, char direction) {
        this.x = x;
        this.y = y;
        this.direction = direction;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public char getDirection() {
        return direction;
    }

    public void receiveCommands(String commands) {

        for (int i = 0; i < commands.length(); i++) {

            char command = commands.charAt(i);

            if (command == 'r') {

                if (direction == 'N') {
                    direction = 'E';
                } else if (direction == 'E') {
                    direction = 'S';
                } else if (direction == 'S') {
                    direction = 'W';
                } else if (direction == 'W') {
                    direction = 'N';
                }

            } else if (command == 'l') {

                if (direction == 'N') {
                    direction = 'W';
                } else if (direction == 'W') {
                    direction = 'S';
                } else if (direction == 'S') {
                    direction = 'E';
                } else if (direction == 'E') {
                    direction = 'N';
                }

            } else if (command == 'f') {

                if (direction == 'N') {
                    y++;
                } else if (direction == 'S') {
                    y--;
                } else if (direction == 'E') {
                    x++;
                } else if (direction == 'W') {
                    x--;
                }

            } else if (command == 'b') {

                if (direction == 'N') {
                    y--;
                } else if (direction == 'S') {
                    y++;
                } else if (direction == 'E') {
                    x--;
                } else if (direction == 'W') {
                    x++;
                }
            }
        }
    }
}
