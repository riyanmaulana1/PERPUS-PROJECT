package Utils;

import java.time.LocalDateTime;

public final class Utils {
    private Utils() {}

    public static String salamWaktu() {
        LocalDateTime sekarang = LocalDateTime.now();
        int jam = sekarang.getHour();
        if (jam >= 5 && jam < 12) {
            return "Selamat pagi";
        } else if (jam >= 12 && jam < 15) {
            return "Selamat siang";
        } else if (jam >= 15 && jam < 18) {
            return "Selamat sore";
        } else {
            return "Selamat malam";
        }
    }

    public static void cls() {
        try {
            String os = System.getProperty("os.name").toLowerCase();
            if (os.contains("windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\u001b[H\u001b[2J");
                System.out.flush();
            }
        } catch (Exception ex) {
            System.err.println("tidak bisa clear screen");
        }
    }
}
