public class Printer {

    // synchronized method ensures only one thread uses printer at a time
    public synchronized void printDocument(String user, String document) {

        System.out.println(user + " requested printing: " + document);

        try {
            System.out.println(user + " is printing: " + document);

            Thread.sleep(2000); // simulate printing time

            System.out.println(user + " finished printing: " + document);

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}