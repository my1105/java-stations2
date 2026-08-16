import java.util.ArrayList;

public class SetItem extends Item {
    ArrayList<Item> items = new ArrayList<>();

    @Override
    public String getName() {
        StringBuilder sb = new StringBuilder();
        sb.append(name).append("(");
        for (int i = 0; i < items.size(); i++) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append(items.get(i).getName());
        }
        sb.append(")");
        return sb.toString();
    }
}
