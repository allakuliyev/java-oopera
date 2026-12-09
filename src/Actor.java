import java.util.Objects;

public class Actor extends Person {
    private double height;

    public Actor(String name, String surname, Gender gender, double height) {
        super(name, surname, gender);
        this.height = height;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false; // можно оформить и так
        Actor newActor = (Actor) obj;
        return Objects.equals(getName(), newActor.getName()) &&
                Objects.equals(getSurname(), newActor.getSurname()) &&
                (height == newActor.height);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), getSurname(), height);
    }

    @Override
    public String toString() {
        return  getName() + " " + getSurname()  + " (" + getHeight() + " см).";
    }
}
