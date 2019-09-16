
/**
 * Write a description of class Konto here.
 *
 * @Jeremiah Agboola
 * @16. September 2019
 */
public class Konto
{
    // instance variables - replace the example below with your own
    private int amount;
    private String inhaber;
    private int zins;

    /**
     * Constructor for objects of class Konto
     */
    public Konto(String inhaber)
    {
        // initialise instance variables
        this.inhaber = inhaber;
        amount = 0;
        zins = 2;
    }
    
    public Konto(String inhaber, int zins)
    {
        // initialise instance variables
        this.inhaber = inhaber;
        this.zins = zins;
        amount = 0;
    }

    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
    public int getZins()
    {
        // put your code here
        return zins;
    }
    
    public int setZins(int newZins){
        return zins = newZins;
    }
    
    public void setAmount(int money){
        amount = amount + money;
    }
    
    public int getJahreszins(){
        return amount*zins/100;
    }
    
    public void stateOfAccount(){
        System.out.println("Informationen zum Konto:");
        System.out.println("Kontoinhaber: "+inhaber);
        System.out.println("Kontostand: CHF "+amount);
        System.out.println("Zinssatz: "+zins+"%");
    }
}

