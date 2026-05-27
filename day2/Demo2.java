import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Demo2{
    public static void main(String args[]) throws ExecutionException, InterruptedException
    {
        // sync and async code and do it properly

        // in sync there we will be executing the code line by line
        // so, it’s having blocking code.

        // in async code it will not wait for any execution 
        // multiple tasks are executing at the same time


        /*
        lets learn about the future and compatable future
        */

        ExecutorService executorService = Executors.newFixedThreadPool(5);

        Future<String> f1 = executorService.submit(getCallable("Task 1"));
        Future<String> f2 = executorService.submit(getCallable("Task 2"));
        Future<String> f3 = executorService.submit(getCallable("Task 3"));
    
        String s1 = f1.get();
        System.out.println(s1);

        String s2 = f2.get();
        System.out.println(s2);

        String s3 = f3.get();
        System.out.println(s3);
        executorService.shutdown();        
    }

    private static Callable<String> getCallable(String task)
    {
        return () -> "Task:::" +task + "=>  Thread:::" + Thread.currentThread().getName();
    }


    /*
    There are multiple drawbacks in the future
    we can not configure the future manually if any error persits then we can not return the cached
    response

    mutiple futures can not be chained together combined in a way where one future 
    result is dependent on previous future result
    
    No exception handling — there is no proper way to deal with exception situations with futures.

    that's why the completablefuture is there to get those error done properly

    ex: public class CompletableFuture<T> implements Future<T>, CompletionStage<T> {

    when the completablefuture we are using it behind the work the forkjoinpool and then commonpool
    then this is the thing happens in the backend (to execute the tasks in parallel)

    the runAsync command in the completable future
    

    */
}