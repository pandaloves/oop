package se.jensen.meiying.switchExercise;

// Användning av Switch-sats

import java.util.Random;

public class SwitchExercise {
    public static void main(String[] args) {
        Random random = new Random();
        int hour = random.nextInt(6) + 1;

        switch (hour) {
            case 1:
                System.out.println("13: 00");
                break;
            case 2:
                System.out.println("14: 00");
                break;
            case 3:
                System.out.println("15:00");
                break;
            case 4:
                System.out.println("16:00");
                break;
            case 5:
                System.out.println("17:00");
                break;
            case 6:
                System.out.println("18:00");
                break;
            default:
                System.out.println("Ogiltig timme");
        }
    }
}
