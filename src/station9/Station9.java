import java.util.ArrayList;
import java.util.Random;

public class Station9 {

    public static String printOrder(ArrayList<Item> itemList, Random random) {
        // ここから
        StringBuilder builder = new StringBuilder();
        int total = 0;

        for (Item item : itemList) {
            builder.append(item.name).append(" ").append(item.price).append("円").append(System.lineSeparator());
            total += item.price;
        }

        builder.append("合計 ").append(total).append("円").append(System.lineSeparator());

        int lottery = random.nextInt(100);
        if (lottery % 50 == 0) {
            builder.append("1等: 全額キャッシュバック");
        } else if (lottery % 10 == 0) {
            builder.append("2等: 10%キャッシュバック");
        }

        return builder.toString();
        // ここまで
    }
}
