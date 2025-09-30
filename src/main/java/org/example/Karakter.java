package org.example;

public abstract class Karakter {
    private String isim;
    private int can;
    private int seviye;
    private int saldiriGücü;
    private int hasar;

    public Karakter(String isim ,int can, int seviye, int saldiriGücü, int hasar){
        this.isim=isim;
        this.can=can;
        this.seviye=seviye;
        this.saldiriGücü=saldiriGücü;
        this.hasar = hasar;

    }
    public String getIsim(){
        return isim;
    }

    public int getCan() {
        return can;
    }

    public int getSeviye() {
        return seviye;
    }

    public int getSaldiriGücü() {
        return saldiriGücü;
    }
    public int getHasar(){
        return hasar;
    }
    public void setHasar(int hasar){
        this.hasar=hasar;
    }
    public void setIsim(String isim){
        this.isim=isim;
    }
    public void setCan(int can){
        this.can=can;
    }

    public void setSaldiriGücü(int saldiriGücü) {
        this.saldiriGücü = saldiriGücü;
    }

    public abstract void saldir();

    public void bilgiGoster(){
        System.out.println("Bilgiler:");
    }

}
