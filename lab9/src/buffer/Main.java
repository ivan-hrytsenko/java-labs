package buffer;

public class Main {
    private static final int BUFFER_SIZE = 10;
    private static final int PRODUCERS_COUNT = 5;
    private static final int TRANSLATORS_COUNT = 2;
    private static final int MESSAGES_TO_PRINT = 100;

    public static void main(String[] args) throws InterruptedException {
        RingBuffer first = new RingBuffer(BUFFER_SIZE);
        RingBuffer second = new RingBuffer(BUFFER_SIZE);

        for (int i = 1; i <= PRODUCERS_COUNT; i++) {
            int id = i;
            Thread producer = new Thread(() -> {
                int counter = 1;
                try {
                    while (true) {
                        first.put("Потік № " + id + " згенерував повідомлення " + counter);
                        counter++;
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            producer.setDaemon(true);
            producer.start();
        }

        for (int i = 1; i <= TRANSLATORS_COUNT; i++) {
            int id = PRODUCERS_COUNT + i;
            Thread translator = new Thread(() -> {
                try {
                    while (true) {
                        String message = first.take();
                        second.put("Потік № " + id + " переклав повідомлення " + message);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            translator.setDaemon(true);
            translator.start();
        }

        for (int i = 1; i <= MESSAGES_TO_PRINT; i++) {
            System.out.println(i + ". " + second.take());
        }
    }
}