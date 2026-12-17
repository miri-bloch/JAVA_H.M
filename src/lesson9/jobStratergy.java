package lesson9;

public class jobStratergy extends StrategyWorkerManeger{
    Specialty job;
    int salary;

    public jobStratergy(int salary, Specialty job) {
        this.salary = salary;
        this.job = job;
    }


    @Override
    public boolean isAccept(worker w) {
        return this.job.equals(w.getSpecialty()) && this.salary==w.getSalary();
    }
}
