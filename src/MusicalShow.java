import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

public class MusicalShow extends Show {
    public String musicAuthor;
    public String librettoText;

    public MusicalShow(String title, int duration, Director director, String musicAuthor, String librettoText) {
        super(title, duration, director);
        this.musicAuthor = musicAuthor;
        this.librettoText = librettoText;
    }

    // Распечатать текст либретто.
    public void printLibrettoText() {
        System.out.println(librettoText);
    }
}
