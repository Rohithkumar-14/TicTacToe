static int getRowFromSlot(int slot) {
        return (slot - 1) / 3; // Returns 0, 1, or 2 (Computer friendly)
    }

    static int getColFromSlot(int slot) {
        return (slot - 1) % 3; // Returns 0, 1, or 2 (Computer friendly)
    }

    public static void main(String[] args) {
        int slot = 7;
        int r = getRowFromSlot(slot);
        int c = getColFromSlot(slot);

        // For the computer:
        // board[r][c] = 'X'; <--- This works perfectly!

        // For the human:
        System.out.println("Human-friendly Row: " + (r + 1)); 
        System.out.println("Human-friendly Column: " + (c + 1));
    }