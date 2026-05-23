public class Main {
    public static void main(String[] args) {

        NumberPrinter printer = new NumberPrinter(100);
        NumberPrinterExecutor numberPrinterExecutor = new NumberPrinterExecutor(4,printer);
        numberPrinterExecutor.execute();
    }
}