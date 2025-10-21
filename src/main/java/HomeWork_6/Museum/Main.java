package HomeWork_6.Museum;

public class Main {
    public static void main(String[] args) {
        Exhibit manuscript = new Manuscript();
        Exhibit sculpture = new Sculpture();

        Museum museum = new Museum();

        museum.setExhibit(manuscript);
        museum.setExhibit(sculpture);
    }
}
