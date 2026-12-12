import java.util.ArrayList;

public class Show {

    private String title;
    private int duration;
    private Director director;
    private ArrayList<Actor> cast = new ArrayList<>();

    public Show(String title, int duration, Director director) {
        this.title = title;
        this.duration = duration;
        this.director = director;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public Director getDirector() {
        return director;
    }

    public void setDirector(Director director) {
        this.director = director;
    }

    public ArrayList<Actor> getCast() {
        return cast;
    }

    public void setCast(ArrayList<Actor> cast) {
        this.cast = cast;
    }

    // Распечатать информацию о режиссёре спектакля.
    public void printInfOfDirector() {
        System.out.println(director);
    }

    // Добавить нового актёра в спектакль (с проверкой на наличие перед добавлением).
    public void addNewActor(String name, String surname, Gender gender, int height) {
        Actor newActor = new Actor(name, surname, gender, height);
        if (cast.contains(newActor)) {
            System.out.println("Актер уже есть в списке!");
            return;
        }
        cast.add(newActor);
        System.out.println("Новый актер добавлен.");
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
                return;
            }
        }
        System.out.println("Актер с такой фамилией не найден.");

    }
    /* ДЛЯ Ревьюера:

       Ответ на ваше замечание "Кстати, если актеры будут однофамильцы то метод их будет путать, сравнение
       то  только по surname :)

       В пункте "Оживляем классы" ТЗ написано, что на вход принимаем объект актер и фамилия заменяемого актера, поэтому
       я написал такой метод. Если я ошибаюсь, то прошу написать обратную связь.

       Цитата из ТЗ:
       "Заменить одного актёра в спектакле на другого (на вход подаётся объект нового актёра и фамилия того, которого
       он заменяет). Если актёр с такой фамилией отсутствует, должно выводиться предупреждающее сообщение. Порядок
       актёров в списке значения не имеет.


     */

     //  Добавление нового актера в спектакль

}