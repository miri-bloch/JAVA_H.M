package lesson9;

public class JobStraterjy extends Strategjy {

    Specialty job;
    int salary;

    public JobStraterjy(Specialty job, int salary) {
        this.job = job;
        this.salary = salary;
    }

    @Override
    public boolean isAccept(worker w) {
        return  this.job.equals(w.getSpecialty())&& this.salary== w.getSalary();

    }


}
