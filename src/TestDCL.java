import java.util.HashSet;
import java.util.Set;

public class TestDCL {
    public static void main(String[] args) throws InterruptedException{
        int nbr_threads = 1000;

        Thread[] threads = new Thread[nbr_threads];
        Set<SingletonDCL> instances = new HashSet<>(nbr_threads);
        long startTime = System.currentTimeMillis();

        for(int i=0; i<nbr_threads; i++){
            threads[i] = Thread.ofVirtual()
                    .name("worker-" + i)
                    .start(() -> {
                        SingletonDCL instance = SingletonDCL.getInstance();
                        instances.add(instance);
                    });
        }

        for(Thread thread : threads){
            thread.join();
        }

        long duration = System.currentTimeMillis() - startTime;

        for(SingletonDCL instance : instances){
            System.out.println(System.identityHashCode(instance));
        }

        System.out.println("Temps d'execution: " + duration);

    }
}