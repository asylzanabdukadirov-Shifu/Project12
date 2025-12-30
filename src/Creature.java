import java.sql.Timestamp;
import java.util.Objects;

public class Creature extends Song {

    String author;
    double duration;
    String genre;
    Timestamp releaseTime;

    public Creature(String author,  double duration, String genre, Timestamp releaseTime) {
        this.author = author;
        this.duration = duration;
        this.genre = genre;
        this.releaseTime = releaseTime;
    }

    public String getAuthor() {
        return author;
    }

    public double getDuration() {
        return duration;
    }

    public String getGenre() {
        return genre;
    }

    public Timestamp getReleaseTime() {
        return releaseTime;
    }

    @Override
    public String toString() {
        return "Creature{" +
                "author='" + author + '\'' +
                ", duration=" + duration +
                ", genre='" + genre + '\'' +
                ", releaseTime=" + releaseTime +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Creature)) return false;
        Creature creature = (Creature) o;
        return Double.compare(creature.duration, duration) == 0 &&
                Objects.equals(author, creature.author) &&
                Objects.equals(genre, creature.genre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(author, duration, genre);
    }
}
