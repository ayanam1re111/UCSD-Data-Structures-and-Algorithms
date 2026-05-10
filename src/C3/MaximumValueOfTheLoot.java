package C3;

import java.util.Scanner;
import java.util.Arrays;

public class MaximumValueOfTheLoot {
    static class Item implements Comparable<Item> {
        int cost;
        int weight;
        public Item(int cost, int weight) {
            this.cost = cost;
            this.weight = weight;
        }
        // sort in descending order according to unit value
        @Override
        public int compareTo(Item other) {
            return Long.compare((long) other.cost * this.weight, (long) this.cost * other.weight);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int W = sc.nextInt();
        Item[] items = new Item[n];

        for (int i = 0; i < n; i++) {
            int cost = sc.nextInt();
            int weight = sc.nextInt();
            items[i] = new Item(cost, weight);
        }

        Arrays.sort(items);

        double totalValue = 0.0;
        int remainingWeight = W;

        for (Item item : items) {
            if (remainingWeight <= 0) break;

            if (item.weight <= remainingWeight) {
                totalValue += item.cost;
                remainingWeight -= item.weight;
            } else {
                double fraction = (double) remainingWeight / item.weight;
                totalValue += item.cost * fraction;
                remainingWeight = 0;
            }
        }

        System.out.printf("%.4f%n", totalValue);
    }
}
