import java.util.Random;
import java.util.Scanner;

// Deine Aufgabe ist es in dieser Klasse das Spielfeld von TicTacToe in einem 2 dimensionalem Array dar zu stellen
// Dazu sollen alle anderen Funktionen, wie die Inputs der super "fortgeschrittenen" KI, der Input des Spielers
// und das Prüfen nach einem Gewinner aktualisiert werde, so dass das Spiel voll funktionsfähig ist
// Bonusaufgabe : Gewinnprüfung via For-Schleife anstatt If Case stacking



public class TicTacToe
{
    public static void main()
    {
        Scanner input1 = new Scanner(System.in);
        boolean win = false;
        String[] s = new String[9];
        for (int i = 0 ; i < 9; i++)
        {
            s[i] = "  ";
        }
        while(win == false)
        {
            // Spieler macht einen Move
            System.out.println(" _ _ _");
            System.out.println("|" + s[0] + s[1] + s[2] + "|");
            System.out.println("|" + s[3] + s[4] + s[5] + "|");
            System.out.println("|" + s[6] + s[7] + s[8] + "|");
            System.out.println(" _ _ _");
            System.out.println("VON 0 BIS 8 WIR SIND HIER IN INFORMATIK");
            s[input1.nextInt()] = "X ";
            boolean move = false;

            // Hier macht unsere super fortgeschrittene KI ihren Move
            while(move == false)
            {
                int r = new Random().nextInt(8);
                if(!s[r].equals("X "))
                {
                    if(!s[r].equals("0 "))
                    {
                        s[r] = "0 ";
                        move = true;
                    }
                }
            }
            if(!s[0].equals("  "))
            {
                String w = s[0];
                if(s[1].equals(w) && s[2].equals(w)){win = true;}
                if(s[3].equals(w) && s[6].equals(w)){win = true;}
                if(s[4].equals(w) && s[8].equals(w)){win = true;}
            }
            if(!s[4].equals("  "))
            {
                String w = s[4];
                if(s[3].equals(w) && s[5].equals(w)){win = true;}
                if(s[2].equals(w) && s[6].equals(w)){win = true;}
                if(s[7].equals(w) && s[1].equals(w)){win = true;}
            }
            if(!s[2].equals("  "))
            {
                String w = s[2];
                if(s[5].equals(w) && s[8].equals(w)){win = true;}
            }
            if(!s[6].equals("  "))
            {
                String w = s[6];
                if(s[7].equals(w) && s[8].equals(w)){win = true;}
            }
            // Psychopatischer Weg zu sagen : Wer hat gewonnen ?
        }
        System.out.println(" _ _ _");
        System.out.println("|" + s[0] + s[1] + s[2] + "|");
        System.out.println("|" + s[3] + s[4] + s[5] + "|");
        System.out.println("|" + s[6] + s[7] + s[8] + "|");
        System.out.println(" _ _ _");
        System.out.println("YIPEEEEE");

        // YIPEEEEEE

    }
}