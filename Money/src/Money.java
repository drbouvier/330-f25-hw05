import java.lang.Math;
public class Money {
    protected int major;
    protected int minor;
    protected String units;
    protected final int MAJOR_TO_MINOR_RATIO = 100;

    /**
     * create a $0.00 Money object
     */
    public Money(){
        this(0,0);
    }
    /**
     * create a Money object of specified value in USD
     */
    public Money(int major, int minor){
        units = "USD";
        this.major = major;
        this.minor = minor;
    }

    /**
     * increase the minor value of this object by argument minor amount
     * (called cents, but might be different currency)
     */
    public void addCents(int cents){
        minor += cents;
        normalize();
    }

    /**
     * increase the minor value of this object by argument major amount
     * (called dollars, but might be different currency)
     */
    public void addDollars(int dollars){
        major += dollars;
    }

    /**
     * increase the value of this object by argument Money object
     */
    public void addMoney(Money money){
        minor += money.minor;
        major += money.major;
        normalize();
    }

    /**
     * change to different currency based on exchange rate and unit symbol
     */
    public Money convert(float rate, String units){
        Money newMoney = new Money(Math.round(rate*major), Math.round(rate*minor));
        newMoney.normalize();
        newMoney.units = units;
        return newMoney;
    }

    /**
     * PRIVATE method used to ensure the minor value is never above 100
     */
    private void normalize(){
        major += minor / MAJOR_TO_MINOR_RATIO;
        minor %= MAJOR_TO_MINOR_RATIO;
    }

    public int getMajor() {
        return major;
    }

    public int getMinor() {
        return minor;
    }

    public String getUnits() {
        return units;
    }
}

