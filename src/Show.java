import java.util.ArrayList;

public class Show {

    String title;
    int duration;
    Director director;
    ArrayList<Actor> cast;

    public Show(String title, int duration, Director director) {
        this.title = title;
        this.duration = duration;
        this.director = director;
    }

    // Распечатать информацию о режиссёре спектакля.
    public void printInfOfDirector() {
        System.out.println();
    }

    // Добавить нового актёра в спектакль (с проверкой на наличие перед добавлением).
    public void addNewActor(Actor newActor) {
        if (cast == null) {
            cast = new ArrayList<>();
        }
        if (cast.contains(newActor)) {
            System.out.println("Актер уже есть в списке!");
            return;
        }
        cast.add(newActor);
    }

    // Распечатать список всех актёров, участвующих в спектакле.
    public void printCast() {
        for (Actor actor : cast) {
            System.out.println(actor);
        }
    }

    // Заменить одного актёра в спектакле на другого.
    public void replaceActor(Actor newActor, String actorSurname) {
        for (int i = 0; i < cast.size(); i++) {
            if (cast.get(i).getSurname().equals(actorSurname)) {
                cast.set(i, newActor);
                break;
            }
        }
    }
}