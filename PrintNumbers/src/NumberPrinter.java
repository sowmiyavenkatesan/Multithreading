public class NumberPrinter {
    private int currentNumber = 1;
    private final int maxThreshold;
    NumberPrinter(int maxThreshold)
    {
        this.maxThreshold = maxThreshold;
    }
    public synchronized void printNumbers(int remainder,int poolSize) {
        Thread t = Thread.currentThread();
        while(currentNumber <= maxThreshold)
        {
            while(currentNumber % poolSize != remainder && currentNumber <= maxThreshold)
            {
                try{
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            if(currentNumber <= maxThreshold) {
                System.out.println(t.getName() + " " + currentNumber);
                currentNumber += 1;
                notifyAll();
            }
        }
    }
}