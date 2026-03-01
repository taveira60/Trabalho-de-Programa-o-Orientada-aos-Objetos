import java.util.List;

public class MusicaMultimedia extends Music{
    private String url;



    //basicos

    public MusicaMultimedia(String name, String interpreter, String label, String[] lyrics, String[] chords, String genre, int seg,boolean isExplicit, String url, int played){
        super(name, interpreter, label, List.of(lyrics), List.of(chords), genre, seg, played,isExplicit);
        this.url=url;
    }

    public MusicaMultimedia(MusicaMultimedia m){
        super(m);
        this.url=m.getUrl();
    }

    public String getUrl(){
        return this.url;
    }

    public String toString(){
        return super.toString()+"URL: "+this.url;
    }

    public boolean equals(Object o) {
        if(o==this) return true;
        if(o==null||o.getClass()!=this.getClass()) return false;
        MusicaMultimedia m= (MusicaMultimedia) o;
        return (super.equals(m) && this.url.equals(m.url));
    }
    public MusicaMultimedia clone(){
        return (new MusicaMultimedia(this));
    }

    public void setUrl(String url){
        this.url=url;
    }




}
