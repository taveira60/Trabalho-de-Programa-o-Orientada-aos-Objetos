import java.io.FileWriter;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Album  implements Serializable {
    private String name;
    private String artist;
    private int year;
    private String genre;
    private int totalDuration;
    private List<Music> musics;

    //private static int albumCounter = 0;




    //basicos
    public Album(String name, String artist, int year, String genre, int totalDuration,Music music) {
        this.name = name;
        this.artist = artist;
        this.year = year;
        this.genre = genre;
        this.totalDuration = totalDuration;
        this.musics = new ArrayList<Music>();
        if (music != null) {
            this.musics.add(music);
        }
        //albumCounter++;
    }

    public Album(Album a) {
        this.name=a.name;
        this.artist=a.artist;
        this.year=a.year;
        this.genre=a.genre;
        this.totalDuration=a.totalDuration;
        this.musics= a.musics;
        //
        // albumCounter++;
    }

    public String getName() {
        return this.name;
    }

    public String getArtist() {
        return this.artist;
    }

    public int getYear() {
        return this.year;
    }

    public String getGenre() {
        return this.genre;
    }

    public int getTotalDuration() {
        return this.totalDuration;
    }

    public List<Music> getMusics() {
        return this.musics;
    }

    public void setName(String name) {
        this.name=name;
    }

    public void setArtist(String artist) {
        this.artist=artist;
    }

    public void setYear(int year) {
        this.year=year;
    }

    public void setGenre(String genre) {
        this.genre=genre;
    }

    public void setTotalDuration(int totalDuration) {
        this.totalDuration=totalDuration;
    }

    public void setMusics(ArrayList<Music> musics) {
        this.musics=new ArrayList<>(musics);
    }

    public void addMusic(Music m) {
        this.musics.add(m);
        this.totalDuration+=m.getSeg();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Album album = (Album) o;
        return  this.name==album.name && this.artist==album.artist && this.year==album.year && this.genre==album.genre && this.totalDuration==album.totalDuration && this.musics.equals(album.musics);
    }

    // Clone
    public Album clone() {
        return new Album(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Album{name='").append(name)
          .append("', artist='").append(artist)
          .append("', year=").append(year)
          .append(", genre='").append(genre)
          .append("', totalDuration=").append(totalDuration)
          .append(", musics=[");
        
        // Aqui, atualize as informações das músicas antes de exibi-las
        if (musics != null) {
            for (Music m : musics) {
                sb.append(m.toString()).append(", ");
            }
            if (!musics.isEmpty()) {
                sb.delete(sb.length() - 2, sb.length());
            }
        }
        
        sb.append("]}");
        return sb.toString();
    }
}