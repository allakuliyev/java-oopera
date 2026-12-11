import java.util.ArrayList;

public class Theatre {

    public static void main(String[] args) {
        System.out.println("Поехали!");

        Actor actor1 = new Actor("Элеонора", "Севенард", Gender.FEMALE, 176);
        Actor actor2 = new Actor("Кристина", "Кретова", Gender.FEMALE, 170);
        Actor actor3 = new Actor("Анастасия", "Сташкевич", Gender.FEMALE, 175);
        Director director1 = new Director("Андрей", "Корнеев", Gender.MALE, 25);
        Director director2 = new Director("Максим", "Лебедев", Gender.MALE, 17);


        Show show = new Show("Тихий дом на Лесной",150, director1);
        show.addNewActor(actor1);
        show.addNewActor(actor2);

        String librettoText1 = "Великая певица, готовящаяся к прощальному концерту, узнаёт, что её голос уходит. " +
                "Накануне выступления она встречает юную ученицу, в которой видит себя " +
                "прежнюю, и должна решить, уйти ли с достоинством или бороться за " +
                "последнюю сцену.";
        Opera opera = new Opera("Последняя ария", 170, director2, " Екатерина Мельникова",
                                librettoText1, 4);
        opera.addNewActor(actor2);
        opera.addNewActor(actor3);

        String librettoText2 = "Девочка Аня попадает в зимний лес, где оживают снежинки, ледяные птицы и " +
                "старый Страж Холода. Чтобы вернуться домой к Новому году, ей нужно согреть замёрзшее сердце " +
                "Зимней королевы.";
        Ballet ballet = new Ballet("Зимняя сказка", 135, director2, "Сергей Беляков",
                                   librettoText2, "Антон Громов");
        ballet.addNewActor(actor1);
        ballet.addNewActor(actor3);

        System.out.println("Актеры спектакля");
        show.printCast();
        System.out.println();

        System.out.println("Актеры оперы");
        opera.printCast();
        System.out.println();

        System.out.println("Актеры балета");
        ballet.printCast();
        System.out.println();

        show.replaceActor(actor3, "Севенард");
        System.out.println("Произведена замена актера и ниже новый список актеров спектакля");
        System.out.println("Актеры спектакля");
        show.printCast();
        System.out.println();

        ballet.printLibrettoText();
        System.out.println();

        opera.printLibrettoText();
        System.out.println();

    }
}
