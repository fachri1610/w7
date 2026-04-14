import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class Resto {
    private int chickenStock = 100;
    private final Lock lock = new ReentrantLock(true);
    public void serveCustomer(String cashierName) {
        lock.lock();
        try {  
            if (chickenStock > 0) {
                try { Thread.sleep(10); } catch (InterruptedException e) {}
            
                chickenStock--; 
                System.out.println(cashierName + " berhasil menjual 1 ayam. Sisa stok: " + chickenStock);
            } else {
                System.out.println(cashierName + " tidak bisa menjual ayam. Stok habis!");
            }
            
         } finally {
                lock.unlock();
        }
    }

    public int getRemainingStock() {
        return chickenStock;
    }
}

public class RestoSimulasi {
    public static void main(String[] args) throws InterruptedException {
        Resto ayamJuicyLuicyGallagher = new Resto();

        Runnable task = () -> {
            while (ayamJuicyLuicyGallagher.getRemainingStock() > 0)  {
                ayamJuicyLuicyGallagher.serveCustomer(Thread.currentThread().getName());
            }
        };

        Thread kasir1 = new Thread(task, "Kasir-A");
        Thread kasir2 = new Thread(task, "Kasir-B");
        Thread kasir3 = new Thread(task, "Kasir-C");

        kasir1.start();
        kasir2.start();
        kasir3.start();

        kasir1.join();
        kasir2.join();
        kasir3.join();

        System.out.println("--- HASIL AKHIR STOK: " + ayamJuicyLuicyGallagher.getRemainingStock() + " ---");
    }
}
