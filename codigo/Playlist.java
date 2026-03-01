import java.util.ArrayList;
import java.util.Collections;
import java.io.Serializable;
import java.util.List;
import java.util.stream.Collectors;

public class Playlist implements Serializable{
    private String name;
    private List<Music> musics;
    private String type;
    private int totalDuration;
    private boolean randomPlay;
    //private User owner;
    private String ownerName;
    //private int currentIndex;
    private boolean isPublic;


    public Playlist(String namePlaylist, List<Music> musics, String tipoPlaylist, boolean b, String ownerName, int duracao,boolean isPublic) {

    this.name = namePlaylist;
    this.musics = musics;
    this.type = tipoPlaylist;
    this.randomPlay = b;
    this.ownerName = ownerName;
    //this.currentIndex = i;
    this.totalDuration = duracao;
    this.isPublic = isPublic;
    }
    //extras





    public Music getCurrentMusic(int currentIndex){
        if(musics.isEmpty())return null;
        return musics.get(currentIndex);
    }



    /*public Music previousMusic() {
        if (owner!=null&&owner.isPremium()&&owner.getPlano().permiteRetrocederMusica()){
            if (currentIndex > 0) {
                currentIndex--;
                return musics.get(currentIndex);
            }
        }
        return null;
    }*/



    /*public boolean makePublic(){
        if(owner != null && !owner.isPremium()) {
            this.isPublic = isPublic;
            return true;
        }
        return false;
    }*/

    /*public Music toca(){
        if(musics.isEmpty())return null;
        Music currentMusic = musics.get(currentIndex);
        if(currentMusic != null && owner !=null){
            owner.repoduzirMusica(currentMusic);
        }
        return currentMusic;
    }*/


    //basicos
    public Playlist(String name,String type,String owner){
        this.name = name;
        this.musics=new ArrayList<>();
        this.type=type;
        this.totalDuration=0;
        this.randomPlay=false;
        this.ownerName =owner;
        //this.currentIndex=0;
        this.isPublic=false;
    }

    public Playlist(String name,String type,String owner,List<Music> musics,boolean isPublic)
    {
        this.name = name;
        this.musics= musics;
        this.type=type;
        this.randomPlay = true;
        this.updateDuration();
        this.randomPlay=false;
        this.ownerName=owner;
        this.isPublic = isPublic;
    }
    public Playlist(Playlist p){
        this.name=p.getName();
        this.musics=new ArrayList<>();
        for(Music m: p.getMusics()){
            this.musics.add(m.clone());
        }
        this.type=p.getType();
        this.totalDuration=p.getTotalDuration();
        this.randomPlay=p.isRandomPlay();
        this.ownerName=p.getOwner();
        //this.currentIndex=p.getCurrentIndex();
        this.isPublic=p.isPublic();
    }
    @Override
    public boolean equals(Object o) {
        if(o==this) return true;
        if(o==null||o.getClass()!=this.getClass()) return false;
        Playlist p= (Playlist) o;
        return (this.name.equals(p.name) && this.musics.equals(p.musics)&& this.type.equals(p.type)&&this.totalDuration==p.totalDuration
                &&this.randomPlay==p.randomPlay&&this.ownerName.equals(p.ownerName)
                && this.isPublic==p.isPublic);
    }

    public Playlist clone(){
        return (new Playlist(this.name,this.type,this.ownerName));
    }
    @Override
    public String toString() {
        String musicsnames = musics.stream().map(Music::getName).collect(Collectors.joining(", "));
        return "Playlist:\n" +
                "name:'" + name + '\'' +
                "\nmusics:" + musicsnames +
                "\ntype:'" + type + '\'' +
                "\ntotalDuration:" + totalDuration +
                "\nrandomPlay:" + randomPlay +
                "\nowner=" + ownerName +
                "\npublic="+isPublic;
    }

    public boolean isPublic(){
        return this.isPublic;
    }

    public void setPublic(boolean isPublic){
        this.isPublic=isPublic;
    }

    public String getName(){
        return this.name;
    }

    public String getType(){
        return this.type;
    }

    public int getTotalDuration(){
        return this.totalDuration;
    }




    public boolean isRandomPlay(){
        return this.randomPlay;
    }

    public String getOwner() {
        return this.ownerName;
    }

    public ArrayList<Music> getMusics(){
        return new ArrayList<>(musics);
    }

    public void setName(String name){
        this.name=name;
    }



    public void setMusics(ArrayList<Music> musics) {
        this.musics = musics;
    }

    public void setRandomPlay(boolean randomPlay) {
        this.randomPlay = randomPlay;
    }

    public void setTotalDuration(int totalDuration) {
        this.totalDuration = totalDuration;
    }



    public void setType(String type) {
        this.type = type;
    }

    public void setOwner(String owner) {
        this.ownerName = owner;
    }

    public void updateDuration()
    {
        this.totalDuration = this.musics.stream()
                .mapToInt(Music::getSeg).sum();
    }

   public void addMusic(Music music)
   {
       this.musics.add(music);
   }
}