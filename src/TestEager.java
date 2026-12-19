import java.util.HashSet;
import java.util.Set;

public class TestEager {
    public static void main(String[] args) throws InterruptedException {
        int nbrThreads = 1000;
        Thread[] threads = new Thread[nbrThreads];
        long startTime = System.currentTimeMillis();
        Set<SingletonEager> instances = new HashSet<>(nbrThreads);
        for (int i = 0; i < nbrThreads; i++) {
            threads[i] = Thread.ofVirtual()
                    .name("worker-" + i)
                    .start(() -> {
                        SingletonEager instance = SingletonEager.getInstance();
                        instances.add(instance);
                    });
        }
        for (Thread thread : threads) {
            thread.join();
        }
        long finTime = System.currentTimeMillis();
        for (SingletonEager instance : instances) {
            System.out.println(System.identityHashCode(instance));
        }
        System.out.println("temps de Singleton synchronized :" + (finTime - startTime));


    }
}

