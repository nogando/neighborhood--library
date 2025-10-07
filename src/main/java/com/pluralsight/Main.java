package com.pluralsight;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        Use an array to hold an inventory of at least 20 books of your choice
        Book[] book = new Book[20];
        Scanner scanner = new Scanner(System.in);

        book[0] = new Book("Available", 243567, "2fhcjk", false, "The Silent Patient");

        book[1] = new Book("Available", 576738, "54hk86", false, "Steel Ball Run");

        book[2] = new Book("Available", 785935, "hn2er4", false, "The Road");

        book[3] = new Book("Available", 332756, "jk99l0", false, "The Let Them Theory");

        book[4] = new Book("Available", 678321, "hjr457", false, "Maze Runner");

        book[5] = new Book("Available", 784356, "999hjk", false, "The KillShot");

        book[6] = new Book("Available",593455, "nh5j4k", false, "All The Bright Places");

        book[7] = new Book("Available",458932, "ln5k79", false, "Hail Everything");

        book[8] = new Book("Available", 894522, "gf7lk8", false, "The Silent Voice");

        book[9] = new Book("Available", 808004, "0hn94g", false, "Chicken Is Faulty");

        book[10] = new Book("Available", 666777, "67jo3b", false, "Star Platinum");

        book[11] = new Book("Available",678912,"yu55jk", false, "Golden Experience");

        book[12] = new Book("Available", 448822, "do7ubl", false, "Stone Ocean");

        book[13] = new Book("Available", 573179, "z6h704", false, "Attack on Titan");

        book[14] = new Book("Available", 676767, "hjbnd4", false, "The Flower of The Panther");

        book[15] = new Book("Available", 482436, "vp8ub8", false, "The Rubbing Effect");

        book[16] = new Book("Available", 909808, "4fh89k", false, "The Worldo");

        book[17] = new Book("Available", 989809, "hjke78", false, "JoJoLands");

        book[18] = new Book("Available", 555323, "l0v3i5", false, "My Love Ends");

        book[19] = new Book("Available", 289567, "2fh00k", false, "The Silent Patient 2");




            int exit=0;



            while(exit != 3) {
                displayHome();

                int userInput = scanner.nextInt();
                scanner.nextLine();


                if (userInput == 1) {

                    displayAvailableBooks(book);


                    System.out.println("C - to Check In a book");
                    System.out.println("X - to go back to the home screen");
                    System.out.println();

                    String availableInput = scanner.nextLine();


                    if (availableInput.equalsIgnoreCase("c")) {
                        //Todo create a method that will check in a book
                    } else if (availableInput.equalsIgnoreCase("x")) {
                        userInput = 0;
                    }
                } else if (userInput == 2) {
                    displayNotAvailableBooks(book);

                    System.out.println("C - to Check In a book");
                    System.out.println("X - to go back to the home screen");

                    String availableInput = scanner.nextLine();


                    if (availableInput.equalsIgnoreCase("c")) {
                        //Todo create a method that will check in a book
                    }
                    else if (availableInput.equalsIgnoreCase("x")) {
                        userInput = 0;


                    }
                } else if (userInput == 3) {
                    exit = 3;
                    System.out.println("GoodBye!");
                } else {
                    System.out.println("Invalid Entry: \nPick 1, 2, and 3...");
                }
                System.out.println();
                }




    }







    private static void displayAvailableBooks(Book[] books){

        System.out.println("Available Books:");

        int i = 0;
        int bookNumber = 1;

        while(i < 20){

            if(books[i].isCheckedOut()== false){
                System.out.printf("%d: %s - %s\n",bookNumber,books[i].getTitle(),books[i].getCheckedOutTo());
                i++;
                bookNumber++;

            }
        }

        System.out.println();

    }

    private static void displayNotAvailableBooks(Book[] books){


        System.out.println("Checked-Out Books:");

        int i = 0;
        int bookNumber = 1;


        while(i < 20){

            if(books[i].isCheckedOut()== true){
                System.out.printf("%d: %s - %s\n",bookNumber,books[i].getTitle(),books[i].getCheckedOutTo());
                i++;
                bookNumber++;

            }else i++;
        }
        System.out.println();
    }

    private  static void displayHome(){
        System.out.println("==== Home Screen ====");
        System.out.println("1 - Show Available Books");
        System.out.println("2 - Show Checked Out Books");
        System.out.println("3 - Exit - closes out of the application");
        System.out.println();
    }





}


