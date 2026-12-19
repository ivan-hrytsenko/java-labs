import java.util.Random;
import java.util.concurrent.ForkJoinPool;

public class Main {
    public static void main(String[] args) {
        int[] array = new int[1_000_000];
        Random random = new Random();
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(101);
        }

        long forkJoinSum;
        try (ForkJoinPool pool = new ForkJoinPool()) {
            forkJoinSum = pool.invoke(new SumTask(array, 0, array.length));
        }

        long loopSum = 0;
        for (int value : array) {
            loopSum += value;
        }

        System.out.println("ForkJoin sum: " + forkJoinSum);
        System.out.println("Loop sum: " + loopSum);
        System.out.println("Results match: " + (forkJoinSum == loopSum));
    }
}