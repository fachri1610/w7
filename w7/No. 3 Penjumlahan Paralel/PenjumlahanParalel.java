import java.util.Scanner;
import java.util.concurrent.locks.ReentrantLock;

class Jumlahkann extends Thread {
    private int start, end;

    private static long totalSum = 0;
    private static ReentrantLock lock = new ReentrantLock(true); 

    public Jumlahkann(int start, int end, String name) {
        super(name);
        this.start = start;
        this.end = end;
    }

    public void run() {
        long partial = 0;

        for (int i = start; i <= end; i++) {
            partial += i;
        }

        if (start != end){
            System.out.println(getName() +
            " menghitung angka " + start + " sampai " + end +
            " = " + partial);
        }
        else {
            System.out.println(getName() +
            " memegang angka " + end);
        }
        

        lock.lock();
        try {
            totalSum += partial;
        } finally {
            lock.unlock();
        }
    }

    public static long getTotalSum() {
        return totalSum;
    }
}

public class PenjumlahanParalel {
    public static void main(String[] args) throws InterruptedException {
        Scanner input = new Scanner(System.in);

        System.out.print("masukan thread =");
        int numThreads = input.nextInt();
        System.out.print("masukan angka untuk dijumlah =");
        int maxNumber = input.nextInt();
        System.out.println("===========================================");
        Jumlahkann[] threads = new Jumlahkann[numThreads];

        int base = maxNumber / numThreads;
        int remainder = maxNumber % numThreads;
        int start = 1;

        for (int i = 0; i < numThreads; i++) {
            int extra = (i < remainder) ? 1 : 0;
            int end = start + base + extra - 1;

            if (start > maxNumber) break;

            threads[i] = new Jumlahkann(start, end, "Thread-" + (i + 1));
            threads[i].start();

            start = end + 1;
        }

        for (int i = 0; i < numThreads; i++) {
            if (threads[i] != null) {
                threads[i].join();
            }
            else {
                System.out.println("Threads-"+i+" tidak memegang angka");
            }
        }
        System.out.println("Menjumlahkan Total...");
        System.out.println("===========================================");
        System.out.println("Total  = " + Jumlahkann.getTotalSum());
        System.out.println("===========================================");
    }
}