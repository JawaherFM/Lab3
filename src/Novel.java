public class Novel extends Book {

    private String genra;

    public Novel(){

    }
    public Novel(String title,String auteur,String ISBN,double price,int stock,String genra){
        super(title, auteur, ISBN, price, stock);
        this.genra = genra;
    }

    public void setGenra(String genra) {
        this.genra = genra;
    }

    public String getGenra() {
        return genra;
    }

    public String getMediaType(){
        if( getAverageRating() >= 4.5 ){
            return "Bestselling Novel";
        }else{
            return "Novel";
        }

    }

    public String toString() {
        return "Genre: " + genra;
    }

}
