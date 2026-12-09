import java.util.List;

public class Movie extends Media {

    private int duration;

    public Movie(){

    }

    public Movie(String title,String auteur,String ISBN,double price,int duration){
        super(title, auteur, ISBN, price);
        this.duration  = duration;

    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }

    public void watch(User user){
        user.addToCart(this);
    }

//    public List<Movie> recommenSimilarMovies(List<Movie> movieCatalog){
//        return ;
//    }


    public String getMediaType(){
        if( getDuration() >= 120 ){
            return "Long Movie";
        }else{
            return "Movie";
        }

    }


    public String toString() {
        return "Duration: " + duration;
    }




}
