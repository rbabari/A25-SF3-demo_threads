//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {

        // 1st : extends depuis Thread et redefinir run
        MonThread t1 = new MonThread();
        // 2nd : implementer une interface Runnable et redefinir run
        Thread t2 = new Thread(new MaTache());

        //3rd : Thread Lambda
        Thread t3 = new Thread(()->
        {// // redefinition de la méthode run de Runnable
            System.out.println("lancement d'un thread t3");
            for (int i = 0; i < 20; i++) {
                System.out.println("t3 => " + i);
            }
        });

        t1.start(); // lance le thread
        t2.start(); // lance le thread
        t3.start(); // lance le thread
        t1.join(); // attendre
        t2.join(); // attendre
        t3.join(); // attendre
        System.out.println("Suite de l'execution du main ");


    }
}