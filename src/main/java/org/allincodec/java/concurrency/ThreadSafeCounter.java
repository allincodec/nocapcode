package org.allincodec.java.concurrency;

import java.util.concurrent.locks.ReentrantLock;

public class ThreadSafeCounter {

    private int count  = 0;
    private ReentrantLock lock;

    public ThreadSafeCounter() {
        lock = new ReentrantLock();
    }
    private int get() {
        try {
            lock.lock();
            return count;
        } finally {
            lock.unlock();
        }
    }

    private void increment() {
        try {
            lock.lock();
            count++;
        } finally {
            lock.unlock();
        }
    }

    private void decrement() {
        try {
            lock.lock();
            count--;
        } finally {
            lock.unlock();
        }
    }

     public static void main(String[] args) throws InterruptedException {
        ThreadSafeCounter counter = new ThreadSafeCounter();

        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        };

        Thread thread1 = new Thread(task);
        Thread thread2 = new Thread(task);

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("Final count: " + counter.get());
    }

}
