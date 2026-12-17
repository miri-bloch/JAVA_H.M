package lesson9;

import java.util.ArrayList;
import java.util.Collection;

public class WorkerManager {
    private static WorkerManager instance;
    private Collection<worker> workers = new ArrayList<>();


    private WorkerManager() {
        workers.add(new worker("1",true,Specialty.QA,4000,"levi","tami"));
        workers.add(new worker("2",true,Specialty.Analysis,4000,"levin","tamir"));

        workers.add(new worker("3",false,Specialty.Manager,9000,"rut","cohen"));

        workers.add(new worker("4",true,Specialty.QA,6000,"levi","tami"));

    }

    public static WorkerManager getInstance() {
        if (instance == null) {
            instance = new WorkerManager();
        }
        return instance;
    }

    public Collection<worker> getWorkers() {
        return workers;
    }
    public void addWorker(worker w) {
        workers.add(w);
    }
}
