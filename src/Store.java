import java.util.ArrayList;

public class Store {

    private ArrayList<User> userList;
    private ArrayList<Media> mediaList;

    public Store(){
        userList = new ArrayList<User>();
        mediaList = new ArrayList<Media>();
    }

    public Store(ArrayList<User> user,ArrayList<Media> media){
        userList = user;
        mediaList = media;

    }

    public void addUser (User user){
        if( user != null ){
            userList.add(user);
        }else{
            System.out.println("Invalid");
        }

    }

    public ArrayList <User> displayUsers(){

        for (User u : userList) {
            System.out.println(u);
        }
        return userList;
    }

    public void addMedia(Media media){
        if( media != null ){
            mediaList.add(media);
        }else{
            System.out.println("Invalid");
        }

    }

    public ArrayList<Media> displayMedias(){

        for (Media m : mediaList) {
            System.out.println(m);
        }

        return mediaList;
    }

    public Book searchBook(String title){

        for(Media m:mediaList){
            if (m.getClass() == Book.class){
               if(m.getTitle().equals(title)){
                   Book tempBook =  (Book) m;
                    return tempBook;
               }
            }
        }
        return null;

    }


}
