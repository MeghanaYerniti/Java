import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class task extends Thread{
    private int number;
    public task(int number) {
        this.number = number;
    }
    public void run() {
        System.out.println("Task" + number + "started: ");
        for(int i=number *100;i<number * 100 + 99;i++){
            System.out.println(i + " ");
        }
        System.out.println("Task " + number + "done");
    }
}

public class ThreadExecutorServiceExample {
    public static void main(String[] args) {
        //ExecutorService executorService = Executors.newSingleThreadExecutor();
        //executorService.execute(new task1());
        //executorService.execute(new Thread(new task2())); // not recc => thread is created but not started

        ExecutorService executorService = Executors.newFixedThreadPool(2); // here 2 represents the no.of threads can execute parallel
        executorService.execute(new task(1));
        executorService.execute(new task(2));
        executorService.execute(new task(3));


        //task1, task2 in threadExample.java file
        // if we add some task in main then it will also execute in between the task1 n 2
        // if not taks in main the task1, 2 will be done one after other



        executorService.shutdown();
    }
}