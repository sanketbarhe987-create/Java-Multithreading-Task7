public class UserThread extends Thread {

    Printer printer;
    String user;
    String document;

    public UserThread(Printer printer, String user, String document) {
        this.printer = printer;
        this.user = user;
        this.document = document;
    }

    @Override
    public void run() {
        printer.printDocument(user, document);
    }
}