package HomeWork_4;

public class Library {
    static private String bookTitle;
    static protected String author;
     static int year;
   static public String category;

    Library(String someBookTitle, String someAuthor, int someYear, String someCategory){
        this.bookTitle = someBookTitle;
        this.author = someAuthor;
        this.year = someYear;
        this.category = someCategory;
    }

    String getBookTitle(){
        return bookTitle;
    }
    String getAuthor(){
        return author;
    }
    int getYear(){
        return year;
    }
    String getCategory(){
        return category;
    }
    void setBookTitle(String newBookTitle){
        this.bookTitle = newBookTitle;
    }
    void setAuthor(String newAuthor){
        this.author = newAuthor;
    }
    void setYear(int newYear){
        this.year = newYear;
    }
    void setCategory(String newCategory){
        this.category = newCategory;
    }
}
