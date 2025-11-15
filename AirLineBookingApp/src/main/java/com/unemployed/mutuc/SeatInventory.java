package com.unemployed.mutuc;

public class SeatInventory {
    public static final int ROWS = 20;
    public static final int COLS = 6;
    public static final int EXIT_ROW_1 = 10;
    public static final int EXIT_ROW_2 = 15;
    public static final String[] COLUMN_NAMES = new String[] {"A","B","C"," "," ","D"};

    private static AirlineSeat[][] layout;

    static {
        layout = new AirlineSeat[ROWS][COLS];
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (c >= 3 && c <= 4) continue;
                layout[r][c] = new AirlineSeat((r+1) + String.valueOf((char)('A'+ (c<3?c:c-2))), "Economy", false);
            }
        }
    }

    public static int getRows() { return ROWS; }
    public static int getCols() { return COLS; }
    public static AirlineSeat[][] getSeatLayout() { return layout; }

    public static void bookSeat(String seatNum) {
        for (int r=0;r<ROWS;r++) for (int c=0;c<COLS;c++) {
            AirlineSeat s = layout[r][c];
            if (s != null && s.getSeatNumber().equals(seatNum)) {
                s.setBooked(true);
                return;
            }
        }
    }

}

