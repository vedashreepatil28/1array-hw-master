import java.sql.SQLOutput;

public class Library {

    public String owner = "Vedashree";
    public Book[] allBooks;

    public static void main(String[] args) {
        new Library();
        //TODO: Make an instance of the main class

    }

    public Library(){

        System.out.println("Welcome to "+ owner + "'s library!!!!!");
        allBooks = new Book[10];
        //TODO: Give the array allBooks a size of 10

        for (int c=0; c< allBooks.length; c++){
            int randomRating = (int) (Math.random()*11);
            allBooks[c] = new Book(randomRating);
        }

       for (int c=0; c< allBooks.length; c++){
            allBooks[c].print();
        }

       averageRating();

        //TODO: Fill the array allBooks with reviews with random ratings from 0 to 10 inclusive

        //TODO: print all the ratings in the array allBooks
        
        //TODO: Call the method averageRating

    }

    public void averageRating(){
        //TODO: calculate the average rating from the array allBooks and print it
        int total = 0;
        for (int c = 0; c < allBooks.length; c++){
            total = total + allBooks[c].rating;
        }
        double averageRating = (double) total / allBooks.length;
        System.out.println("Average Rating: " + averageRating);
    }
}
