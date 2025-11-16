package game.rooms;

import game.entities.Actor;
import game.utility.Tellable;
import game.Main;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Objects;

import static game.Main.PLAYER;


public class Room implements Tellable {
    public boolean visited;


    String name = "A Room";
    String description = "A generic room. It reeks of piss and dust.";
    int[] coordinates;
    public Room[] exits = new Room[4];
    public LinkedList<Actor> actors = new LinkedList<>();

    public Room(String name, int x, int y, Room from, int fromDir) {
        this.name  = name;
        this.coordinates = new int[]{x, y};
        this.exits = new Room[] {null, null, null, null};
        if (from != null) {
            this.exits[fromDir] = from;
        }

    }



    @Override
    public void tell() {
        System.out.println(this.description);

        var actors = this.actors.stream().filter(actor -> !actor.equals(PLAYER));
        var names = String.join(", ", actors.map(a -> a.name).toArray(String[]::new));
        var validRooms = new LinkedList<String>();
        for (int i = 0; i < 4; i++) {
            if (this.exits[i] != null) validRooms.add(Main.directions[i]);
        }
        var roomStrings = String.join(", ", validRooms);

        if (names.isEmpty())
            System.out.println("There's nobody here but you.");
        else
            System.out.println("You can see " + names + " here.");
        if (Arrays.stream(this.exits).allMatch(Objects::isNull))
            System.out.println("There are no exits. Something went terribly wrong.");
        else
            System.out.println("There are exits: " + roomStrings);
    }
}
