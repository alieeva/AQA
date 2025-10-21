package HomeWork_2;

public class Book {
    String title;
    String author;

    Book(String someTitle, String someAuthor){
        this.title = someTitle;
        this.author = someAuthor;
    }

    String getTitle(){
        return title;
    }
    String gerAuthor(){
        return author;
    }

    void setAuthor(String newAuthor){
        this.author = newAuthor;
    }
    void setTitle(String newTitle){
        this.title = newTitle;
    }
    void printInfo(){
        System.out.println("Название: " + title + ", Автор: " + author);
    }


}
