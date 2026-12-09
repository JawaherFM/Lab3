import java.util.ArrayList;

public class Book extends Media{

    private int stock;
    private ArrayList<Review> review;



    public Book(){
        review = new ArrayList<Review>();
    }

    public Book(String title,String auteur,String ISBN,double price,int stock){
        super(title, auteur, ISBN, price);
        this.stock = stock;
        this.review = new ArrayList<Review>();;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getStock() {
        return stock;
    }

    public void addReview(Review r){
        review.add(r);
    }

    public double getAverageRating(){

        double ave = 0;
        for(Review i:review){
           ave = ave + i.getRating();
        }
        ave = ave/ review.size();

        return ave;
    }

    public void purchase(User user){
        user.addToCart(this);

    }

    public boolean isBestSeller(){
        return getAverageRating() >= 4.5;
    }

    public void restock(int quantity){
        stock = stock+quantity;
        System.out.println("Restock Book successful");
    }

    public String getMediaType(){
        if( getAverageRating() >= 4.5 ){
            return "Bestselling Book";
        }else{
            return "Book";
        }

    }


    public String toString() {
        return " Stock: " + stock +", Avg Rating: "+getAverageRating();
    }
}
