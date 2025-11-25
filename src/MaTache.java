public class MaTache implements Runnable{
    @Override
    public void run()
    {
        System.out.println("lancement d'un thread");
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
