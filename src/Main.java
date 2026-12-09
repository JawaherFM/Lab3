import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        List<Music> musicList = new ArrayList<>();
//        List<Movie> movieList = new ArrayList<>();


        Store store = new Store();

        User user1 = new User("jawaher", "jawaher@gmail.com");
        User user2 = new User("jana", "jana@gmail.com");

        store.addUser(user1);
        store.addUser(user2);


        Music music1 = new Music("minqalp","rashed","65432",9.9,"rr");
        Music music2 = new Music("speak","taylor","443269087",22.1,"ts");


        Movie movie1 = new Movie("movi taitel","name person","764312355",18.3,123);
        Movie movie2 = new Movie("movi taitel","name person","68520",41.22,150);



        Novel novel1 = new Novel("Novel1","auther","65654",35.0,3,"horror");

        AcademicBook academicBook1 = new AcademicBook("java programing","name","9876543",44.50,6,"Computer science");

        store.addMedia(novel1);
        store.addMedia(academicBook1);
        store.addMedia(movie1);
        store.addMedia(movie2);
        store.addMedia(music1);
        store.addMedia(music2);


        Review r1 = new Review("jawaher", 5, "Great plot!");
        Review r2 = new Review("jana", 4, "Loved it.");

        novel1.addReview(r1);
        novel1.addReview(r2);

        System.out.println(novel1.getTitle() + " Avg: " + novel1.getAverageRating()+ " BestSeller: " + novel1.isBestSeller() + " Type: " + novel1.getMediaType());

        System.out.println();

        store.displayUsers();

        System.out.println();

        store.displayMedias();


        System.out.println();


        user1.addToCart(novel1);
        user1.addToCart(academicBook1);
        user1.addToCart(music1);

        user1.removeFromCart(music1);
        user1.addToCart(movie1);

        user1.checkOut();



        user2.addToCart(academicBook1);
        user2.checkOut();



    }
}