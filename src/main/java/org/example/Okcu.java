package org.example;

public class Okcu extends Karakter{
    private int okSayisi;

    public int getOkSayisi(){
        return okSayisi;
    }
    public void setOkSayisi(int okSayisi){
        this.okSayisi=okSayisi;
    }

    public Okcu(String isim, int can, int seviye, int saldiriGücü,int hasar) {
        super(isim, can, seviye, saldiriGücü,hasar);
        this.okSayisi=20;
    }

    @Override
    public void saldir() {
        System.out.println("Ok Atışı Başlatılıyor");
    }

    public void ozelAtis(){
        if(getOkSayisi()>=3){
            System.out.println("3 ok atıldı ");
            setOkSayisi(getOkSayisi()-3);
            System.out.println("mevcut ok sayısı" + getOkSayisi());
            setHasar(getSaldiriGücü()*3);
            System.out.println("hasar gücü 3 katına cıktı: " + getHasar());
        }else{
            System.out.println("yeterli ok yok!");
        }
    }
    public void okYenile(){
        setOkSayisi(20);
        System.out.println("ok sayısı yenilendi :" + getOkSayisi());
    }
}
