package production;

import employees.Director;
import employees.People;

public class MusicalShow extends Show {
    protected final People musicAuthor;
    protected final String librettoText;

    public MusicalShow(String title, int duration, Director director, People musicAuthor, String librettoText) {
        super(title, duration, director);
        this.musicAuthor = musicAuthor;
        this.librettoText = librettoText;
    }

    public People getMusicAuthor() {
        return musicAuthor;
    }

    public String getLibrettoText() {
        return librettoText;
    }

    public void printLibrettoText() {
        System.out.println(librettoText);
    }
}
