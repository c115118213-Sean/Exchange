package mis.javafx;

public class Exchange {

    private double amount;
    private double rate;

    public Exchange() {
        System.out.println("新物件產生!沒有給金額匯率!");
    }

    //建構子Constructor 初始化  初值需要在此被設定!!!
    public Exchange(double a, double r) {
        amount = a;
        rate = r;
        System.out.println("新物件產生!有金額匯率!");
    }

    public void info() {
        System.out.println("金額:" + amount);
        System.out.println("匯率:" + rate);
        System.out.println("新台幣: " + toTWD());
    }

    public double toTWD() {
        return amount * rate;
    }

    public void setAmount(double a) {
        amount = a;
    }

    public void setRate(double r) {
        rate = r;
    }

}
