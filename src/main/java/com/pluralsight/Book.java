package com.pluralsight;

public class Book {
    //class variables
    private int id;
    private String isbn;
    private String title;
    private boolean isCheckedOut;
    private String checkedOutTo;


    //Method Constructor

    public Book(String checkedOutTo, int id, String isbn, boolean isCheckedOut, String title) {
        this.checkedOutTo = checkedOutTo;
        this.id = id;
        this.isbn = isbn;
        this.isCheckedOut = isCheckedOut;
        this.title = title;
    }


    //Getters and Setters


    public String getCheckedOutTo() {
        return checkedOutTo;
    }

    public void setCheckedOutTo(String checkedOutTo) {
        this.checkedOutTo = checkedOutTo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public boolean isCheckedOut() {
        return isCheckedOut;
    }

    public void setCheckedOut(boolean checkedOut) {
        isCheckedOut = checkedOut;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
