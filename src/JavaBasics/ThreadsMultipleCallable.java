import java.util.List;
import java.util.concurrent.*;

import static java.util.List.*;

public class ThreadsMultipleCallable
{
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        ExecutorService executorService = Executors.newFixedThreadPool(1);
        List<CallableTask> task = of(new CallableTask("Maya"), new CallableTask("Ram"), new CallableTask("Nani"));
        // .invokeAll() => execute all tasks and wait for all to complete and then provide ethe result
        List<Future<String>> res = executorService.invokeAll(task);
        System.out.println("Output of .invokeAll(): ");
        for(Future<String> r : res) {
            System.out.println(r.get());
        }

        // .invokeAny() => Executes the given tasks and returns the result of any one that successfully completes first.
        String res2 = executorService.invokeAny(task);
        System.out.println("Output of .invokeAny(): ");
        System.out.println(res2);


        executorService.shutdown();
    }
}
