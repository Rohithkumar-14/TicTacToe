import java.util.Scanner;

public class TicTacToe {
    
    public static void main(String[] args) {
        int slot = getUserSlot();
        System.out.println("Slot entered: " + slot);
    }

    static int getUserSlot() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Enter a slot (1-9): ");
            int slot = scanner.nextInt();
            
            if (slot >= 1 && slot <= 9) {
                return slot; // Exit the loop and return the value
            } else {
                System.out.println("Invalid Slot! Please enter a number between 1 and 9.");
            }
        }
    }
}