import employees.Actor;
import employees.Director;
import employees.Gender;
import employees.People;
import production.Ballet;
import production.Opera;
import production.Show;

public class Theatre {
    public static void main(String[] args) {
        Actor firstActor = new Actor("Константин", "Хабенский", Gender.MALE, 172);
        Actor secondActor = new Actor("Елизавета", "Боярская", Gender.FEMALE, 170);
        Actor thirdActor = new Actor("Сергей", "Безруков", Gender.MALE, 173);
        Director firstDirector = new Director("Константин", "Богомолов", Gender.MALE, 50);
        Director secondDirector = new Director("Кирилл", "Серебренников", Gender.MALE, 30);
        People musicAuthor = new People("Пётр", "Чайковский", Gender.MALE);
        People choreographer = new People("Алла", "Сигалова", Gender.FEMALE);

        Opera opera = new Opera(
                "Травиата",
                150,
                firstDirector,
                musicAuthor,
                "Текст либретто оперы...",
                80
        );
        opera.addActor(firstActor);
        opera.addActor(thirdActor);

        Ballet ballet = new Ballet(
                "Лебединое озеро",
                165,
                secondDirector,
                musicAuthor,
                "Текст либретто балета...",
                choreographer
        );
        ballet.addActor(secondActor);

        Show show = new Show(
                "Вишневый сад",
                180,
                firstDirector
        );
        show.addActor(firstActor);
        show.addActor(secondActor);
        show.addActor(thirdActor);

        opera.printListOfActors();
        ballet.printListOfActors();
        show.printListOfActors();

        ballet.replaceActor(firstActor, "Боярская");
        ballet.printListOfActors();

        opera.replaceActor(secondActor, "Кологривый");

        opera.printLibrettoText();
        ballet.printLibrettoText();
    }
}
