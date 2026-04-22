import javax.sound.sampled.*;
import java.io.File;

public class Main {

    public static void main(String[] args) {

        // 🎤 FULL LYRICS
        String[] lyrics = {
                "මේ යාමේ විරාමේ කාලේ නැවතී අකාලේ",
                "මතකේ හා දවාලන් මේමා.....",
                "ප්‍රේමේ කියු විමානේ ගිනි දැල්වේ දෑස මානේ",
                "කඳුලේ තව නිවාලන් මෙමා.....",

                "අවතැන් වුනාදෝ ආලේ මගේ නිස්කාරනේ",
                "හිස්තැන් තබාදෝ මා ආදරේ කලේ......",
                "අවසන් වුනාදෝ ප්‍රේමේ නුඹේ වස්සානයේ",
                "කල් පිරුනාදෝ මේ ආදරේ අපේ",

                "අහිමී ඒ දෑස මාගෙන් දුර ගියාවේ",
                "නුඹෙ මතකයේ මං ඔහේ පාවෙනා",
                "ගොළුවී උන් මාගෙ හර්දේ දුන් විලාපේ",
                "නුඹ නැති රැයේ දැන් ඇසේ මා වෙලා",
                " ",
                "ප්‍රේමේ පොතේ පටුනේ මා",
                "මුදුනේ නුඹේ නම ලියලා",
                "ඇරඹූව පෙම් හසුනේ",

                "නෑ කෙළවරක් දැනුනේ",
                "ලියවූ දහස් පිටුවල මා",
                "සැනසූ හවස් වරු තිබුනා",
                "ඇයිද තව නුඹ නාවේ",

                "සනසන්න පෙර වාගේ",
                "මේ යාමයේ දැනුණා ආයේ",
                "ප්‍රේමේ නොවේ නුඹේ සන්තානේ",
                "අවතැන් වුනාදෝ ආලේ මගේ නිස්කාරනේ",

                "නුඹ දන්නවාදෝ මා ආදරේ අගේ",
                "යළි කවදාහෝ ප්‍රේමේ නුඹේ නොපතා මෙසේ",
                "අවසන් වුනාදෝ මේ ආදරේ මගේ",
                "අහිමී ඒ දෑස මාගෙන් දුර ගියාවේ",

                "නුඹෙ මතකයේ මං ඔහේ පාවෙනා",
                "ගොළුවී උන් මාගෙ හර්දේ දුන් විලාපේ",
                "නුඹ නැති රැයේ දැන් ඇසේ මා වෙලා",
                "ඕඕඕ……"
        };

        try {
            File file = new File("D:/javafx/neworder/untitled/song.wav");

            if (!file.exists()) {
                System.out.println("❌ Song file not found!");
                return;
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);

            clip.start();
            System.out.println("🎵 Song started...\n");

            Thread.sleep(22000);

            System.out.println("\n🎤 Lyrics starting...\n");

            long pauseStart = 93000; // 1:33
            long pauseEnd = 138000;  // 2:18
            long slowStart = 191000; // 3:11

            boolean fastMode = false;
            boolean slowMode = false;

            int lineCount = 0;

            for (String line : lyrics) {

                // ⛔ pause between 1:33 - 2:18
                while (true) {
                    long currentTime = clip.getMicrosecondPosition() / 1000;

                    if (currentTime >= pauseStart && currentTime < pauseEnd) {
                        Thread.sleep(200);
                        continue;
                    }
                    break;
                }

                long currentTime = clip.getMicrosecondPosition() / 1000;

                if (currentTime >= pauseEnd) fastMode = true;
                if (currentTime >= slowStart) slowMode = true;

                int speed = slowMode ? 180 : fastMode ? 100 : 150;

                // 🎤 typing effect
                for (char c : line.toCharArray()) {
                    System.out.print(c);
                    Thread.sleep(speed);
                }

                System.out.println();

                lineCount++;

                // 📌 every 4 lines add blank line
                if (lineCount == 4) {
                    System.out.println();
                    lineCount = 0;
                }

                if (slowMode) Thread.sleep(1700);
                else if (fastMode) Thread.sleep(900);
                else Thread.sleep(1500);
            }

            clip.close();
            System.out.println("\n🎶 Finished!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}