
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner;

public class Day1 {
    static int position = 50;

    public static void main(String[] args) {
    try (Scanner file = new Scanner(new File("actualData.dat"))) {
            int password = 0;
            while (file.hasNext()) {
                String entry = file.nextLine();
                char dir = entry.charAt(0);
                int rotateBy = Integer.parseInt(entry.substring(1));
                System.out.println("" + dir + " " + rotateBy);
                position = computeNewPosition(rotateBy, dir == 'R');
                if (position == 0) {
                    password++;
                }
            }
            System.out.println("Password is: " + password);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    // left is false, right is true
    private static int computeNewPosition(int offset, boolean dir) {
        int tmpPos;
        if (!dir) {
            System.out.println("Rotating left by " + offset);
            tmpPos = position - offset;
        } else {
            System.out.println("Rotating right by " + offset);
            tmpPos = position + offset;
        }
        // if computedPos is within [0,99], then no special math needed
        int computedPos = tmpPos;
        System.out.println("Temporary Position is: " + tmpPos);
        if (tmpPos < 0) {
            // if pos is at 0
            // dir is f, offset is 1
            // tmpPos would be -1
            // computed pos would be 100 + tmpPos
            computedPos = 100 + tmpPos;
        } else if (tmpPos > 99) {
            // if pos is 95
            // dir is t, offset is 10
            // tmpPos would be 105
            // computed pos would be tmpPos - 100
            computedPos = tmpPos - 100;
        }
        System.out.println("Computed position:" + computedPos);
        return computedPos;
    }
}
