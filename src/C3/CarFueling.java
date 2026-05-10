package C3;

import java.util.Scanner;

public class CarFueling {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int distance = scanner.nextInt();
        int max = scanner.nextInt();
        int n = scanner.nextInt();
        int[] stops = new int[n];
        for (int i = 0; i < n; i++) {
            stops[i] = scanner.nextInt();
        }
        int current = 0;
        int count = 0;
        int i = 0;

        while (current + max < distance) {
            int far = current;
            //run to thr stop[i] that must refill the car
            while (i < n && stops[i] <= current + max) {
                far = stops[i];
                i++;
            }
            //special case,if the car cannot reach the first stop
            if (far == current) {
                System.out.println(-1);
                return;
            }
            //reassign the current point
            current = far;
            count++;
        }
        System.out.println(count);
    }
}