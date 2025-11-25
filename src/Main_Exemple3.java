import java.util.ArrayList;
import java.util.List;

public class Main_Exemple2 {
    public static void main(String[] args) throws InterruptedException {
        List<Thread> listeThread = new ArrayList<Thread>();
        Runnable r = ()-> {// redefinir run() avec une lambda
            for (int i = 0; i < 10; i++) {
                System.out.println(Thread.currentThread().getName() + " =>" + i);
            }
        };
        for (int i = 0; i < 100; i++) { // Créer 100 threads
            Thread t = new Thread(r,"T"+i );
            listeThread.add(t);
        }
      for (Thread x : listeThread)
            x.start();
        for (Thread x : listeThread)
            x.join();
        System.out.println("Suite de l'execution du main ");
    }
}