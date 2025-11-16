
import java.util.*;

public class MainMenu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("GAME SELECTION");
        System.out.println("");
        System.out.println("1 : Minesweeper (WIP)");
        System.out.println("2 : Tic-Tac-Gun (WIP)");

        // Menu Eingabe
        switch (input.nextInt())
        {
            case 1 :
            {

            }
            case 2 :
            {
                TicTacToe.main();
            }
        }
    }
}