import java.util.NavigableMap;
import java.util.TreeMap;
import java.util.Random;

public class WeightedRandom {
    private final NavigableMap<Integer, String> map = new TreeMap<>();
    private int totalWeight = 0;
    private final Random random = new Random();
    
    public void addItem(String item, int weight) {
        if (weight <= 0) {
            throw new IllegalArgumentException("Вес не может быть отрицательным");
        }
        totalWeight += weight;
        map.put(totalWeight, item);
    }
    
    public String getRandom() {
        if (totalWeight == 0) {
            throw new IllegalStateException("Добавьте вещей");
        }
        int value = random.nextInt(totalWeight);
        return map.higherEntry(value).getValue();
    }
    
    public static void main(String[] args) {
        WeightedRandom randomItems = new WeightedRandom();
        randomItems.addItem("Меч", 10);
        randomItems.addItem("Алмаз", 30);
        randomItems.addItem("Зелье", 20);
        randomItems.addItem("Золото", 40);
        System.out.println("Случайный лут: ");
        System.out.print(randomItems.getRandom());
    }
    
}