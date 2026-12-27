package multithrading;

public class Counter {

    int count=0;
    public  void increment(){

        synchronized (this) {
            count++;
        }
    }

    public  void decrement(){
        synchronized (this) {
            count--;
        }
    }

    public int getCount(){
     return count;
    }
    static void main() throws InterruptedException {

        System.out.println();
        Counter counter=new Counter();
        Counter counter1=new Counter();
        Thread thread1=new Thread(()->
        {  for (int i = 0; i <100000; i++) {
                counter.increment();

            }
        });


        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 50000; i++) {
                counter.decrement();
            }
        });

        thread1.start();
        thread2.start();

//        thread1.join();
//        thread2.join();

        System.out.println(counter.getCount());
//        System.out.println(counter1.getCount());
    }
}
