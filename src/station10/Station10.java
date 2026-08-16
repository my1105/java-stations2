import java.util.ArrayList;
import java.util.Iterator;

public class Station10 {

    public static void q1(ArrayList<Integer> list) {
        // ここから
        int maxWidth = 0;
        for (int value : list) {
            int formattedDigits = String.format("%,d", value).length();
            if (formattedDigits > maxWidth) {
                maxWidth = formattedDigits;
            }
        }

        for (int value : list) {
            String formatted = String.format("%,d", value);
            System.out.println(String.format("%" + maxWidth + "s", formatted));
        }
        // ここまで
    }
}
