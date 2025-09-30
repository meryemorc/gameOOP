package org.example;

public class Buyucu extends Karakter {

    private int mana;

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }

    public Buyucu(String isim, int can, int seviye, int SaldiriGücü,int hasar) {
        super(isim, can, seviye, SaldiriGücü,hasar);
        this.mana = 100;
    }

    @Override
    public void saldir() {
        System.out.println("Saldırı Başlatılıyor");
    }

    public void buyuYap(String buyuTipi) {
        if (buyuTipi.equals("Buzbüyüsü")) {
            if (getMana() > 30) {
                 setHasar(getSaldiriGücü());
                System.out.println("Buz büyüsü! Verilen hasar: " + getHasar());
                setMana(getMana() - 30);
                System.out.println("Düşman dondu!");
            } else {
                System.out.println("büyü yapmak için yeterli mana yok ");
            }
        } else if (buyuTipi.equals("Ateşbüyüsü")) {
            if (getMana() > 50) {
                setHasar(getSaldiriGücü()*2);
                System.out.println("Ateş büyüsü! Verilen hasar: " + getHasar());
                setMana(getMana() - 50);
                System.out.println("düşman yandı");
            } else {
                System.out.println("büyü yapmak için yeterli mana yok");
            }
        } else {
            System.out.println("Lütfen geçerli bir büyü tipi giriniz!");
        }
    }
}
