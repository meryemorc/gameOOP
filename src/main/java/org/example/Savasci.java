package org.example;

public class Savasci extends Karakter{

    private int zirh;


    public int getZirh(){
        return zirh;
    }

    public void setZirh(int zirh){
        this.zirh=zirh;
    }

    public Savasci(String isim, int can, int seviye, int saldiriGücü,int hasar){
        super(isim,can,seviye,saldiriGücü,hasar);
        this.zirh=100;
    }

    @Override
    public void saldir(){
        System.out.println("Saldırı baslatılıyor");
    }

    public void kalkanKullan() {
        System.out.println("Kalkan aktifleştirildi.");
        setZirh(getZirh()*2);
        System.out.println("Zırh 2 katı güçlendi!" + getZirh());
    }
    public void ofkeModu(){
        System.out.println("ÖFKE MODU AKTIF!.");
        setSaldiriGücü(getSaldiriGücü()*2);
        System.out.println(" Saldırı gücü 2 katına çıkartıldı" +getSaldiriGücü());
    }
}
