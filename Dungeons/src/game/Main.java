package game;

import game.player.Player;
import game.rooms.Dungeon;

import java.util.Arrays;
import java.util.Dictionary;
import java.util.Hashtable;
import java.util.Scanner;

public class Main {
    static boolean safeExit = false;
    static Scanner input = new Scanner(System.in);
    public static final String[] directions = new String[] {"north", "east", "south", "west"};

    public static Player PLAYER = new Player(10, "Hiro Protagonist");
    public static Dungeon DUNGEON = new Dungeon(10, 10);

    public static void main(String[] args) {

        PLAYER.location = DUNGEON.rooms[0][0];
        DUNGEON.rooms[0][0].actors.add(PLAYER);

        Main.PLAYER.location.tell();
        while (!safeExit) {
            handleInput();
        }

    }

    public static void handleInput() {
        var check = input.next();

        if (check.equals("exit")) {
            safeExit = true;
        }
        for (int i = 0; i < directions.length; i++) {
            if (directions[i].equals(check)) {
                Main.PLAYER.move(i);
                Main.PLAYER.location.tell();
                break;
            }
        }

    }



}