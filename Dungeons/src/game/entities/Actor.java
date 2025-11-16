package game.entities;

import game.rooms.Room;
import game.utility.Tellable;

public class Actor implements Tellable {
    public int hp;
    public String name;
    public Room location;

    public Actor(int hp, String name) {this.hp = hp; this.name = name;}

    public boolean isAlive() {return hp > 0; }

    @Override
    public void tell() {

    }
}
