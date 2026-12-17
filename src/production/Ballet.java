package production;

import employees.Director;
import employees.People;


public class Ballet extends MusicalShow {
    private final People choreographer;

    public Ballet(String title, int duration, Director director, People musicAuthor, String librettoText, People choreographer) {
        super(title, duration, director, musicAuthor, librettoText);
        this.choreographer = choreographer;
    }

    public People getChoreographer() {
        return choreographer;
    }
}
