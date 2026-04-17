package com.pluralsight;

import com.pluralsight.models.Book;

public class Main {


    public static void main(){

        Book b = new Book(1, "asdf1234", "Matts Book", false, "");

        b.checkOut("Sayed");;

    }
}
