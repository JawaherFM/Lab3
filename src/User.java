import java.util.ArrayList;

public class User {

    private String userName;
    private String email;
    private ArrayList<Media> purchaseMediaList;
    private ArrayList<Media> shoppingCart;

    public User(){
        purchaseMediaList = new ArrayList<Media>();
        shoppingCart = new ArrayList<Media>();
    }

    public User(String userName,String email){
        this.userName = userName;
        this.email = email;
        purchaseMediaList = new ArrayList<Media>();
        shoppingCart = new ArrayList<Media>();

    }


    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserName() {
        return userName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }


    public void addToCart(Media media){
        shoppingCart.add(media);
    }

    public void removeFromCart(Media media){
        shoppingCart.remove(media);
    }

    public void checkOut(){

        double totalPrice =0;
        for (Media m : shoppingCart){

            if( m.getClass() == Novel.class || m.getClass() == AcademicBook.class || m.getClass() == Book.class){
                if(((Book) m).getStock() > 0){
                    ((Book) m).setStock(((Book) m).getStock() - 1);
                    totalPrice = totalPrice + m.getPrice();
                    purchaseMediaList.add(m);
                }else{
                    System.out.println("");
                }
            }else {
                totalPrice = totalPrice + m.getPrice();
                purchaseMediaList.add(m);
            }



        }

        shoppingCart.clear();
        System.out.println("The total price is: "+totalPrice);

    }


}
