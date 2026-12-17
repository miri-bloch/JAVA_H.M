package lesson9;

public class PersonalDetailsStraterjy extends Strategjy {

    String firstName;
    String lastName;

    public PersonalDetailsStraterjy(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    @Override
    public boolean isAccept(worker w) {
        return  this.firstName.equals(w.getFirstName())  && this.lastName.equals(w.getLastName());

    }
}
