import java.util.ArrayList;
import java.util.List;

public final class NumberPrinterExecutor {
    private final List<Thread> threadPool;
    private final int threadPoolSize;
    private final NumberPrinter numberPrinter;

    NumberPrinterExecutor(int threadPoolSize, NumberPrinter printer)
    {
        if(threadPoolSize <= 0) {
            throw new IllegalArgumentException("Invalid thread pool size");
        }
        if(printer == null) {
            throw new IllegalArgumentException("Printer instance can't be null");
        }
        this.threadPoolSize = threadPoolSize;
        this.threadPool = new ArrayList<>();
        this.numberPrinter = printer;
        this.createThreadPool();
    }

    private Thread createThread(int remainder, String threadName)
    {
        return new Thread(()-> {
            this.numberPrinter.printNumbers(remainder,threadPoolSize);
        },threadName);
    }

    private void createThreadPool()
    {
        for(int i=1; i<threadPoolSize+1 ; i++)
        {
            int remainder = i % threadPoolSize;
            Thread t = createThread(remainder,"Thread " + i);
            threadPool.add(t);
        }
    }

    public void execute()
    {
        threadPool.forEach(Thread::start);
    }
}
