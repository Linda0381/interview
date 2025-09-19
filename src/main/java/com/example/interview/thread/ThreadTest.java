package com.example.interview.thread;

import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.*;

public class ThreadTest {
    public static void main(String[] args) {
        test1();
    }

    public static void test1(){
        int corePoolSize = 5;
        int maxPoolSize = 10;
        long keepAliveTime = 30L;
        TimeUnit unit = TimeUnit.SECONDS;
        BlockingQueue<Runnable> workQueue = new LinkedBlockingQueue<>(1000);
        ThreadFactory threadFactory = Executors.defaultThreadFactory();
        RejectedExecutionHandler handler = new ThreadPoolExecutor.CallerRunsPolicy();
        ThreadPoolExecutor executor = new ThreadPoolExecutor(corePoolSize, maxPoolSize, keepAliveTime, unit, workQueue, threadFactory, handler);
        for (int i=0; i<20; i++){
            executor.execute(() -> {
                System.out.println(Thread.currentThread().getName()+"执行任务");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        executor.shutdown();
    }

    public void test2(){
        ExecutorService fixThreadPool = Executors.newFixedThreadPool(5);
        ExecutorService cacheThreadPool = Executors.newCachedThreadPool();
        ExecutorService singleThreadPool = Executors.newSingleThreadExecutor();

    }

    public void test3(){
        ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(3);
        scheduledExecutorService.scheduleAtFixedRate(() -> {
            System.out.println("定时任务执行");
        }, 0, 2, TimeUnit.SECONDS);

        ThreadFactory threadFactory = r -> {
            Thread thread = new Thread(r);
            thread.setName("custom-thtead-"+ UUID.randomUUID());
            return thread;
        };
    }
}


