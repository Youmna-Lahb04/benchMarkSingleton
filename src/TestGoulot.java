import java.util.HashSet;
import java.util.Set;

public class TestGoulot {
    public static void main(String[] args) throws InterruptedException{
        int nbr_threads = 200;
        int ITERATIONS = 2000000;

        Thread[] threads = new Thread[nbr_threads];
        Set<SingletonSynchronized> instances = new HashSet<>(nbr_threads);
        long startTime = System.currentTimeMillis();

        for(int i=0; i<nbr_threads; i++){
            threads[i] = Thread.ofVirtual()
                    .name("worker-" + i)
                    .start(() -> {
                        for (int j = 0; j < ITERATIONS; j++) {
                            SingletonSynchronized instance = SingletonSynchronized.getInstance();
                            instances.add(instance);
                        }
                    });
        }

        for(Thread thread : threads){
            thread.join();
        }

        long duration = System.currentTimeMillis() - startTime;

        for(SingletonSynchronized instance : instances){
            System.out.println(System.identityHashCode(instance));
        }

        System.out.println("Temps d'execution: " + duration);

    }

}