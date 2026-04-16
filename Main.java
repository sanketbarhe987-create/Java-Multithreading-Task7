public class Main {

    public static void main(String[] args) {

        Printer printer = new Printer();

        UserThread t1 = new UserThread(printer, "User1", "Java.pdf");
        UserThread t2 = new UserThread(printer, "User2", "OS.docx");
        UserThread t3 = new UserThread(printer, "User3", "Report.xlsx");
        UserThread t4 = new UserThread(printer, "User4", "Notes.txt");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}