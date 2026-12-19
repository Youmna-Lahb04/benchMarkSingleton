import java.util.HashSet;
import java.util.Set;

public class TestBillPugh {
    public static void main(String[] args) throws InterruptedException{
        int nbr_threads = 1000;

        Thread[] threads = new Thread[nbr_threads];
        Set<SingletonBillPugh> instances = new HashSet<>(nbr_threads);
        long startTime = System.currentTimeMillis();

        for(int i=0; i<nbr_threads; i++){
            threads[i] = Thread.ofVirtual()
                    .name("worker-" + i)
                    .start(() -> {
                        SingletonBillPugh instance = SingletonBillPugh.getInstance();
                        instances.add(instance);
                    });
        }

        for(Thread thread : threads){
            thread.join();
        }

        long duration = System.currentTimeMillis() - startTime;

        for(SingletonBillPugh instance : instances){
            System.out.println(System.identityHashCode(instance));
        }

        System.out.println("Temps d'execution: " + duration);

    }
}
