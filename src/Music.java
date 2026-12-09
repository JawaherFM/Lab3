import java.util.ArrayList;
import java.util.List;

public class Music extends Media {


    private String artist;

    public Music(){

    }

    public Music(String title,String auteur,String ISBN,double price,String artist){
        super(title, auteur, ISBN, price);
        this.artist = artist;

    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getArtist() {
        return artist;
    }

    public void listen(User user){
        System.out.println(user.getUserName() + " is listening to " + getTitle() + " by " + artist);
    }

//    public List<Music> generalPlayList(List<Music> musicCatalog){
//
//
//    }



    public String getMediaType(){
        if( getPrice() >= 10 ){
            return "Premium Music";
        }else{
            return "Music";
        }

    }


    public String toString() {
        return "Artist: " + artist;
    }

}
