package org.example;

import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    Scanner scanner= new Scanner(System.in);
    Savasci s1=new Savasci("meryem", 22,7,77,77);
    s1.kalkanKullan();
    s1.ofkeModu();
    Buyucu b1= new Buyucu("ahsen",12,7,57,57);
    Buyucu b2= new Buyucu("duru",10,7,57,57);
    b1.buyuYap("Buzbüyüsü");
    b2.buyuYap("Ateşbüyüsü");
    Okcu o1 =new Okcu("inci",3,2,11,11);
    o1.ozelAtis();
    o1.okYenile();

        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
    }
}