package com.example.exmaple;

/**
 * Basic multithreading example demonstrating thread creation and execution.
 */
public class ThreadExample {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Main thread started");

//       Thread thread = new Thread(new Runnable() {
//        public void run() {
//            System.out.println("We are now in thread " + Thread.currentThread().getName());
//            System.out.println("Current thread priority is " + Thread.currentThread().getPriority());
//
//        }
//       });
//   Thread thread = new Thread();
//        thread.setPriority(Thread.MAX_PRIORITY);
//        System.out.println("We are in thread: " + Thread.currentThread().getName() + "before starting the new thread");
//        thread.start();
//        System.out.println("We are in thread: " + Thread.currentThread().getName() + "after starting the new thread");
//        Thread.sleep(1000);

        //Using extending Thread class and creating a new thread
        Thread thread = new NewThread();

    }

    public static class NewThread extends Thread {
        @Override
        public void run() {
            System.out.println("We are now in thread " + this.currentThread().getName());
            System.out.println("Current thread priority is " + this.currentThread().getPriority());
        }
    }
}
