package lesson9;

import javax.swing.*;
import java.io.*;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(MyFrame::new);

        Strategjy s = new PersonalDetailsStraterjy("ll", "mm");
        worker worker = new worker("25", true, Specialty.Analysis, 5000, "ll", "mm");

        boolean result = s.isAccept(worker);
        System.out.println(result);

        for (worker w : WorkerManager.getInstance().getWorkers()) {
            result = s.isAccept(w);
            System.out.println(w.getId() + ": " + result);
        }


        try (DataOutputStream d = new DataOutputStream(new BufferedOutputStream(new FileOutputStream("path.bin")))) {
            d.writeUTF(worker.getId());
            d.writeUTF(worker.getFirstName());
            d.writeUTF(worker.getLastName());
            d.writeInt(worker.getSalary());


        } catch (IOException e) {
            System.err.println("שגיאה בשמירת פרטי העובד: ");
        }

        try {
        DataInputStream dos = new DataInputStream(new BufferedInputStream(new FileInputStream("path.bin")));
        String id = dos.readUTF();
        String firstName = dos.readUTF();
        String lastName =  dos.readUTF();
        int salary = dos.readInt();

            System.out.println(id);
            System.out.println(firstName);
            System.out.println(lastName);
            System.out.println(salary);


        }
        catch (Exception e) {
        System.out.println("שגיאה בקריאה: " + e.getMessage());
     }
         }

}

