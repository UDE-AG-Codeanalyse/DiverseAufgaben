package game.player;

import game.entities.Actor;

public class Player extends Actor {
    public Player(int hp, String name) {
        super(hp, name);
    }

    public void move (int direction) {
        if (this.location.exits[direction] == null) {
            System.out.println("Invalid direction."); return;
        }

        var target = this.location.exits[direction];
        this.location.actors.remove(this);
        target.actors.add(this);
        this.location = target;
    }
}
