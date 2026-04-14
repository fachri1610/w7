class Account {
    int balance = 150;
}

public class TransferFulus {
    public static void main(String[] args) throws InterruptedException {
        Account acc1 = new Account();
        Account acc2 = new Account();

        // Thread 1: Menjumlahkan/ transfer fulus dari acc1 ke acc2
        Thread t1 = new Thread(() -> {
            
            synchronized (acc1) { //memastikan bahwa hanya satu thread yang dapat mengakses acc1 pada saat yang sama, mencegah kondisi balapan
                System.out.println("=================================");
                System.out.println("t1 : mengunci acc1 lalu menunggu");   
                System.out.println("=================================");
                try { Thread.sleep(100); } catch (Exception e) {} // jika tidak ada exception, compiler akan memberikan error karena sleep() melempar InterruptedException
                synchronized (acc2) { //memastikan bahwa hanya satu thread yang dapat mengakses acc2 pada saat yang sama, mencegah kondisi balapan
                    System.out.println("=================================");
                    System.out.println("t1: mengunci acc2 untuk mentransfer balance dari acc1 ke acc2");
                    System.out.println("=================================");
                    acc2.balance += acc1.balance;
                }
            }
            
        });

        // Thread 2: Menjumlahkan/ transfer fulus dari acc2 ke acc1
        Thread t2 = new Thread(() -> {
           
            synchronized (acc1) { // memastikan bahwa hanya satu thread yang dapat mengakses acc2 pada saat yang sama, mencegah kondisi balapan
                System.out.println("=================================");
                System.out.println("t2: mengunci acc2 lalu menunggu");
                try { Thread.sleep(100); } catch (Exception e) {}
                System.out.println("=================================");

                synchronized (acc2) { //memastikan bahwa hanya satu thread yang dapat mengakses acc1 pada saat yang sama, mencegah kondisi balapan
                    System.out.println("=================================");
                    System.out.println("t2: mengunci acc1 untuk mentransfer balance dari acc2 ke acc1");
                    System.out.println("=================================");
                    acc1.balance += acc2.balance;
                }
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("--- HASIL AKHIR ---");
        System.out.println("Saldo Akhir acc1: " + acc1.balance);
		System.out.println("Saldo Akhir acc2: " + acc2.balance);
    }
}
