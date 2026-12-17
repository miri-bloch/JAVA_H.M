package lesson9;

import javax.swing.*;
import java.util.Queue;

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

    }}

