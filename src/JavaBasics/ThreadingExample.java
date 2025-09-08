// we can create a thread in 2 ways => extends Thread & implements Runnable
// while writing code in thread we have to write in
// public void run()
// and have to call it using obj.start()
//Thread.sleep(1000) => make thread to sleep for 1sec
//Thread.yield() => It causes the currently executing thread to
// temporarily pause and allow other equal-priority threads a chance to run.
// But it is not mandatory

// thread functions :
//

//public class threadingExample {
//    public static void main(String[] args) throws InterruptedException {
//
//        task1 t1 = new task1();
//        //t.run();
//        t1.start();
//
//        t1.join(); // now thread3 will start only after task1 is done
//        // for using this we need to place throws InterruptedException as min method
//
//        //task3 t3 = new task3();
//        //  task3.start();
//        //t3.setPriority(1); // setting priority  min = 1, norm = 5, max = 10
//        // priority is just a request but not mandatory
//    }
//}




// main function in threadsExecutorService
class task1 extends Thread{
    public void run() {
        System.out.println("Task1 started: ");
        for(int i=0;i<100;i++){
            System.out.println("Task1 ");
        }
    }
}
class task2 implements Runnable{
    public void run() {
        System.out.println("Task2 implemented");
        for(int i=0;i<100;i++){
            System.out.println("Task2");
        }
    }
}