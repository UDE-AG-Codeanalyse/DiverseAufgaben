package game.rooms;

import java.util.*;

public class Dungeon {

    private final int width;
    private final int height;
    public  final Room[][] rooms;
    private final Random rand = new Random();

    public Dungeon(int width, int height) {
        this.width = width;
        this.height = height;
        rooms = new Room[height][width];
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                rooms[y][x] = new Room("TestRoom",x,y,  null, -1);
            }
        }
        generate();
    }

    public Room[][] generate() {
        dfs(0, 0);
        addExtraConnections(0.1);
        return rooms;
    }

    private void dfs(int x, int y) {
        Room room = rooms[y][x];
        room.visited = true;

        List<int[]> dirs = new ArrayList<>(Arrays.asList(
                new int[]{0, -1, 0, 2},  // North: (dx=0, dy=-1, dirIndex=0, opposite=2)
                new int[]{1,  0, 1, 3},  // East:  (dx=1, dy=0,  dirIndex=1, opposite=3)
                new int[]{0,  1, 2, 0},  // South: (dx=0, dy=1,  dirIndex=2, opposite=0)
                new int[]{-1, 0, 3, 1}   // West:  (dx=-1,dy=0,  dirIndex=3, opposite=1)
        ));
        Collections.shuffle(dirs, rand);

        for (int[] d : dirs) {
            int nx = x + d[0];
            int ny = y + d[1];
            int dir = d[2];
            int opposite = d[3];

            if (inBounds(nx, ny) && !rooms[ny][nx].visited) {
                connectRooms(x, y, nx, ny, dir, opposite);
                dfs(nx, ny);
            }
        }
    }

    private boolean inBounds(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }

    private void connectRooms(int x, int y, int nx, int ny, int dir, int opposite) {
        Room a = rooms[y][x];
        Room b = rooms[ny][nx];

        a.exits[dir] = b;
        b.exits[opposite] = a;
    }

    // Optional: randomly connect more neighbors for loops
    private void addExtraConnections(double chance) {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {

                // Only consider East (1) and South (2) to avoid duplicates
                if (rand.nextDouble() < chance) {
                    if (inBounds(x + 1, y)) {
                        connectRooms(x, y, x + 1, y, 1, 3);
                    }
                }
                if (rand.nextDouble() < chance) {
                    if (inBounds(x, y + 1)) {
                        connectRooms(x, y, x, y + 1, 2, 0);
                    }
                }
            }
        }
    }
}