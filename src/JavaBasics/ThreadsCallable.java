import java.util.concurrent.*;

class CallableTask implements Callable<String> {

    private String name;
    public CallableTask(String name) {
        this.name = name;
    }
    public String call() throws Exception {
        return "Hello " + name;
    }
}
// using runnable we can't return values
// here we use callable, which also throws checked exception


public class ThreadsCallable {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(1);
        Future<String> w = executorService.submit(new CallableTask("Maya"));
        // inplace of submit we can use .invokeAll() where we can send collections

        System.out.println(w.get());
        executorService.shutdown();
    }
}