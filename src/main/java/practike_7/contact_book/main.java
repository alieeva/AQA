package practike_7.contact_book;

public class main {
    public static void main(String[] args) {
        ContactBook contactBook = new ContactBook();
        contactBook.addContact("Никита",1234);
        contactBook.addContact("Коля", 3232);

        contactBook.printContacts();

        contactBook.updatePhone("Коля", 7688);
        contactBook.printContacts();


    }
}
