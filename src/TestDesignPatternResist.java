import java.util.HashSet;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class TestDesignPatternResist {
    public static void main(String[] args) throws InterruptedException {
        int nbrThreads =1000;
        Thread[] threads = new Thread[nbrThreads];
        long startTime = System.currentTimeMillis();

        Set<SingletonNaif> instances = new HashSet<>(nbrThreads);
        for (int i = 0; i < nbrThreads; i++) {
            threads[i] = Thread.ofVirtual()
                    .name("worker-" +i)
                    .start(() -> {
                        SingletonNaif instance =SingletonNaif.getInstance();
                        instances.add(instance);
                    });
        }
        for (Thread thread : threads) {
            thread.join();
        }
        long finTime = System.currentTimeMillis();
        for  (SingletonNaif instance : instances) {
            System.out.println(System.identityHashCode(instance));
        }
        System.out.println("temps de Singleton naif :"+(finTime-startTime));


    }
}