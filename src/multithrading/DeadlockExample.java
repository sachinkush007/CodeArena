package multithrading;

import java.util.concurrent.locks.ReentrantLock;

public class DeadlockExample {

    static final Object lock1 = new Object();
    static final Object lock2 = new Object();


    public void method1() {
        synchronized (lock1) {
            System.out.println("Thread 1 acquired lock 1");

            synchronized (lock2) {
                System.out.println("Thread 1 acquired lock 2");
            }
        }
    }

    public void method2() {

        synchronized (lock1) {
            System.out.println("Thread 2 acquired lock 1");

            synchronized (lock2) {
                System.out.println("Thread 2 acquired lock 2");
            }
        }
    }


    //Using Reentrant Lock

    static ReentrantLock lock3 = new ReentrantLock();
    static ReentrantLock lock4 = new ReentrantLock();


    public void method3() {
        lock3.lock();
        try {
            System.out.println("Thread 3 acquired Lock 3");
            lock4.lock();
            try {
                System.out.println("Thread 3 acquired Lock 4");
            } finally {
                lock4.unlock();
            }

        } finally {
            lock3.unlock();
        }

    }

    public void method4() {
        lock3.lock();
        try {
            System.out.println("Thread 4 acquired Lock 3");
            lock4.lock();

            try {
                System.out.println("Thread 4 acquired Lock 4");
            } finally {
                lock3.unlock();
            }
        } finally {
            lock4.unlock();
        }

    }


    public static void main(String[] args) {

        DeadlockExample example = new DeadlockExample();
        Thread t1 = new Thread(example::method1);

        Thread t2 = new Thread(example::method2);

        Thread t3 = new Thread(example::method3);

        Thread t4 = new Thread(example::method4);

        t1.start();
        t2.start();

        t3.start();
        t4.start();


    }
}